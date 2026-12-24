package com.sousoulebarbu.yuzuscore;

import android.app.Activity;
import android.Manifest;
import android.content.Intent;
import android.content.ActivityNotFoundException;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.*;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import java.io.IOException;

public class MainActivity extends Activity {
    private static final String PAGE = "https://appassets.androidplatform.net/index.html";
    private WebView web;
    private ValueCallback<Uri[]> photo;
    private PermissionRequest camera;
    private static final int PICK = 21, CAMERA = 22;
    private static final String ORIGIN = "https://appassets.androidplatform.net";

    private final class LocalChrome extends WebChromeClient {
        @Override public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> callback,
                                                    FileChooserParams params) {
            if (!PAGE.equals(view.getUrl()) || photo != null) return false;
            photo = callback;
            Intent picker = new Intent(Intent.ACTION_OPEN_DOCUMENT)
                .addCategory(Intent.CATEGORY_OPENABLE).setType("image/*");
            try { startActivityForResult(picker, PICK); }
            catch (ActivityNotFoundException ex) { photo=null; callback.onReceiveValue(null); }
            return true;
        }
        @Override public void onPermissionRequest(PermissionRequest request) {
            String origin=request.getOrigin().toString();
            if (!PAGE.equals(web.getUrl()) || !(ORIGIN.equals(origin) || (ORIGIN+"/").equals(origin))
                    || camera!=null || request.getResources().length!=1 ||
                    !PermissionRequest.RESOURCE_VIDEO_CAPTURE.equals(request.getResources()[0])) {
                request.deny();
                return;
            }
            if (checkSelfPermission(Manifest.permission.CAMERA)==PackageManager.PERMISSION_GRANTED) {
                request.grant(new String[]{PermissionRequest.RESOURCE_VIDEO_CAPTURE});
            } else {
                camera=request;
                requestPermissions(new String[]{Manifest.permission.CAMERA},CAMERA);
            }
        }
        @Override public void onPermissionRequestCanceled(PermissionRequest request) {
            if (camera==request) camera=null;
        }
    }

    @Override public void onRequestPermissionsResult(int code,String[] permissions,int[] grants) {
        super.onRequestPermissionsResult(code,permissions,grants);
        if (code!=CAMERA || camera==null) return;
        PermissionRequest pending=camera;
        camera=null;
        if (PAGE.equals(web.getUrl()) && grants.length==1 && grants[0]==PackageManager.PERMISSION_GRANTED)
            pending.grant(new String[]{PermissionRequest.RESOURCE_VIDEO_CAPTURE});
        else pending.deny();
    }

    @Override protected void onActivityResult(int code,int result,Intent data) {
        super.onActivityResult(code,result,data);
        if (code!=PICK || photo==null) return;
        ValueCallback<Uri[]> pending=photo;
        photo=null;
        Uri uri=result==RESULT_OK && data!=null ? data.getData() : null;
        boolean valid=false;
        if (uri!=null && "content".equals(uri.getScheme()) && PAGE.equals(web.getUrl())) {
            try {
                String type=getContentResolver().getType(uri);
                valid=type!=null && type.startsWith("image/");
            } catch (RuntimeException ignored) { }
        }
        pending.onReceiveValue(valid ? new Uri[]{uri} : null);
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        web = new WebView(this);
        web.setBackgroundColor(0xfffaf7ef);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.getSettings().setAllowFileAccess(false);
        web.getSettings().setAllowContentAccess(false);
        web.setWebChromeClient(new LocalChrome());
        web.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest req) {
                return true;
            }
            @Override public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest req) {
                if (PAGE.equals(req.getUrl().toString())) {
                    try {
                        return new WebResourceResponse("text/html", "UTF-8", getAssets().open("index.html"));
                    } catch (IOException e) { throw new IllegalStateException(e); }
                }
                return new WebResourceResponse("text/plain", "UTF-8", null);
            }
        });
        // Keep the entire browser viewport inside the safe area, including sticky elements.
        FrameLayout frame = new FrameLayout(this);
        frame.setBackgroundColor(0xfffaf7ef);
        frame.addView(web, FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT);
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
            getWindow().setStatusBarColor(0);
            getWindow().setNavigationBarColor(0);
            frame.setOnApplyWindowInsetsListener((view, insets) -> {
                WindowInsetsController controller = view.getWindowInsetsController();
                int light = WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                        | WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS;
                if (controller != null) controller.setSystemBarsAppearance(light, light);
                android.graphics.Insets bars = insets.getInsets(WindowInsets.Type.systemBars()
                        | WindowInsets.Type.displayCutout() | WindowInsets.Type.ime());
                view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
                return WindowInsets.CONSUMED;
            });
        }
        setContentView(frame);
        frame.requestApplyInsets();
        web.loadUrl(PAGE);
    }

    @Override public void onBackPressed() {
        web.evaluateJavascript("(function(){const d=document.querySelector('dialog[open]');if(d){d.close();return true}const b=document.querySelector('.back');if(b)b.click();return !!b})()",
            value -> { if (!"true".equals(value)) finish(); });
    }
}

