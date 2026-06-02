$ErrorActionPreference = "Stop"

$logPath = "C:\Users\PC\Desktop\barber-system frontend v2\set-java25-admin.log"
Set-Content -Path $logPath -Value ("Basladi: " + (Get-Date)) -Encoding UTF8

$jdk = "C:\Users\PC\.jdks\openjdk-25.0.1"
$jdkBin = Join-Path $jdk "bin"
$mavenHome = "C:\Users\PC\AppData\Local\Programs\Apache\Maven\apache-maven-3.9.11"
$mavenBin = Join-Path $mavenHome "bin"

if (-not (Test-Path (Join-Path $jdkBin "java.exe"))) {
    throw "Java 25 bulunamadi: $jdkBin"
}

if (-not (Test-Path (Join-Path $mavenBin "mvn.cmd"))) {
    throw "Maven bulunamadi: $mavenBin"
}

$machinePath = [Environment]::GetEnvironmentVariable("Path", "Machine")
$machineParts = $machinePath -split ";" | Where-Object { $_ -and ($_ -ne $jdkBin) }
$newMachinePath = $jdkBin + ";" + ($machineParts -join ";")

[Environment]::SetEnvironmentVariable("JAVA_HOME", $jdk, "Machine")
[Environment]::SetEnvironmentVariable("Path", $newMachinePath, "Machine")

$userPath = [Environment]::GetEnvironmentVariable("Path", "User")
$userParts = $userPath -split ";" | Where-Object { $_ -and ($_ -ne $mavenBin) }
$newUserPath = ($userParts + $mavenBin) -join ";"

[Environment]::SetEnvironmentVariable("MAVEN_HOME", $mavenHome, "User")
[Environment]::SetEnvironmentVariable("Path", $newUserPath, "User")

Add-Content -Path $logPath -Value "Basarili: ortam degiskenleri yazildi."
Write-Host "JAVA_HOME ve PATH Java 25 icin ayarlandi."
Write-Host "Yeni terminal acip su komutlari kontrol edin:"
Write-Host "java -version"
Write-Host "mvn -v"
