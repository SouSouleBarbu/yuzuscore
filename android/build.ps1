$ErrorActionPreference='Stop'
$tools=Join-Path $env:ANDROID_HOME 'build-tools/35.0.0'
$platform=Join-Path $env:ANDROID_HOME 'platforms/android-35/android.jar'
$out=Join-Path $PSScriptRoot 'build'
$stage=Join-Path $out ([guid]::NewGuid().ToString('N'))
New-Item -ItemType Directory -Force "$stage/assets","$stage/classes" | Out-Null
Copy-Item "$PSScriptRoot/../index.html" "$stage/assets/index.html"
& "$tools/aapt2.exe" compile --dir "$PSScriptRoot/res" -o "$out/resources.zip"
if($LASTEXITCODE){throw 'Ressources'}
& "$tools/aapt2.exe" link -I $platform --manifest "$PSScriptRoot/AndroidManifest.xml" -A "$stage/assets" -o "$out/app.apk" "$out/resources.zip"
if($LASTEXITCODE){throw 'Assemblage'}
& javac -encoding UTF-8 --release 8 -classpath $platform -d "$stage/classes" "$PSScriptRoot/MainActivity.java"
if($LASTEXITCODE){throw 'Java'}
& jar cf "$out/code.jar" -C "$stage/classes" .
if($LASTEXITCODE){throw 'JAR'}
& "$tools/d8.bat" --release --min-api 26 --lib $platform --output "$out" "$out/code.jar"
if($LASTEXITCODE){throw 'DEX'}
& jar uf "$out/app.apk" -C $out classes.dex
if($LASTEXITCODE){throw 'APK'}
& "$tools/zipalign.exe" -f -P 16 4 "$out/app.apk" "$out/yuzuscore-unsigned.apk"
if($LASTEXITCODE){throw 'Alignement'}
& "$tools/aapt.exe" dump badging "$out/yuzuscore-unsigned.apk" | Select-Object -First 8

