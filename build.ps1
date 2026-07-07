$ErrorActionPreference = "Stop"

$projectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$src = Join-Path $projectRoot "src"
$build = Join-Path $projectRoot "build"
$classes = Join-Path $build "classes"
$dist = Join-Path $projectRoot "dist"
$manifest = Join-Path $build "MANIFEST.MF"

function Resolve-JavaTool {
    param([Parameter(Mandatory = $true)][string]$Name)

    $command = Get-Command $Name -ErrorAction SilentlyContinue
    if ($command) {
        return $command.Source
    }

    $roots = @()
    if ($env:JAVA_HOME) {
        $roots += $env:JAVA_HOME
    }
    $roots += "C:\Program Files\Eclipse Adoptium"
    $roots += "C:\Program Files\Java"

    foreach ($root in $roots) {
        if (-not (Test-Path -LiteralPath $root)) {
            continue
        }

        $candidateRoots = @($root)
        $candidateRoots += Get-ChildItem -LiteralPath $root -Directory -ErrorAction SilentlyContinue |
            ForEach-Object { $_.FullName }

        foreach ($candidateRoot in $candidateRoots) {
            $tool = Join-Path $candidateRoot "bin\$Name.exe"
            if (Test-Path -LiteralPath $tool) {
                return $tool
            }
        }
    }

    throw "$Name nao encontrado. Instale um JDK 17+ ou defina JAVA_HOME."
}

$javac = Resolve-JavaTool "javac"
$jar = Resolve-JavaTool "jar"

Remove-Item -LiteralPath $build -Recurse -Force -ErrorAction SilentlyContinue
Remove-Item -LiteralPath $dist -Recurse -Force -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force -Path $classes | Out-Null
New-Item -ItemType Directory -Force -Path $dist | Out-Null

$sources = Get-ChildItem -Path $src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
if ($sources.Count -eq 0) {
    throw "Nenhum arquivo Java encontrado em $src"
}

& $javac -encoding UTF-8 -d $classes $sources

Set-Content -LiteralPath $manifest -Encoding ASCII -Value "Main-Class: br.ufrn.laes.biblioteca.App`n"
& $jar cfm (Join-Path $dist "biblioteca-jml.jar") $manifest -C $classes .

Write-Host "JAR gerado em dist\biblioteca-jml.jar"
