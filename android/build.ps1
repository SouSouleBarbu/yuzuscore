$ErrorActionPreference='Stop'
$tools=Join-Path $env:ANDROID_HOME 'build-tools/35.0.0'
$platform=Join-Path $env:ANDROID_HOME 'platforms/android-35/android.jar'
$out=Join-Path $PSScriptRoot 'build'
New-Item -ItemType Directory -Force "$out/assets","$out/classes" | Out-Null
Copy-Item "$PSScriptRoot/../index.html" "$out/assets/index.html"
& "$tools/aapt2.exe" compile --dir "$PSScriptRoot/res" -o "$out/resources.zip"
if($LASTEXITCODE){throw 'Ressources'}
& "$tools/aapt2.exe" link -I $platform --manifest "$PSScriptRoot/AndroidManifest.xml" -A "$out/assets" -o "$out/app.apk" "$out/resources.zip"
if($LASTEXITCODE){throw 'Assemblage'}
& javac -encoding UTF-8 --release 8 -classpath $platform -d "$out/classes" "$PSScriptRoot/MainActivity.java"
if($LASTEXITCODE){throw 'Java'}
& jar cf "$out/code.jar" -C "$out/classes" .
& "$tools/d8.bat" --release --min-api 26 --lib $platform --output "$out" "$out/code.jar"
if($LASTEXITCODE){throw 'DEX'}
& jar uf "$out/app.apk" -C $out classes.dex
if($LASTEXITCODE){throw 'APK'}
& "$tools/zipalign.exe" -f -P 16 4 "$out/app.apk" "$out/YuzuScore-unsigned.apk"
if($LASTEXITCODE){throw 'Alignement'}
& "$tools/aapt.exe" dump badging "$out/YuzuScore-unsigned.apk" | Select-Object -First 8

