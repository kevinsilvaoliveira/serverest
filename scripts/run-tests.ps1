param(
  [switch]$Headless
)

$ErrorActionPreference = 'Stop'

$jdkBin = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.16.8-hotspot\bin'
$mvnCmd = Join-Path (Resolve-Path '.').Path '.\.tools\maven\apache-maven-3.9.9\bin\mvn.cmd'

if (!(Test-Path $mvnCmd)) {
  Write-Host 'Baixando Maven local...' -ForegroundColor Cyan
  New-Item -ItemType Directory -Force -Path '.\.tools\maven' | Out-Null
  $zip = '.\.tools\maven\apache-maven-3.9.9-bin.zip'
  Invoke-WebRequest -Uri 'https://archive.apache.org/dist/maven/maven-3/3.9.9/binaries/apache-maven-3.9.9-bin.zip' -OutFile $zip
  Expand-Archive -Path $zip -DestinationPath '.\.tools\maven' -Force
}

$env:PATH = "$jdkBin;" + $env:PATH

$headlessFlag = if ($Headless) { 'true' } else { 'false' }

& $mvnCmd test -Dheadless=$headlessFlag -Dsurefire.printSummary=true