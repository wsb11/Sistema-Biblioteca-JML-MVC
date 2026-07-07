param(
    [string]$OpenJmlPath = "openjml"
)

$ErrorActionPreference = "Stop"

$projectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$src = Join-Path $projectRoot "src"

$openjml = Get-Command $OpenJmlPath -ErrorAction SilentlyContinue
if (-not $openjml) {
    throw "OpenJML nao encontrado. Baixe em https://www.openjml.org/downloads/ e informe -OpenJmlPath se necessario."
}

$sources = @(
    "br\ufrn\laes\biblioteca\model\Livro.java",
    "br\ufrn\laes\biblioteca\model\Emprestimo.java",
    "br\ufrn\laes\biblioteca\model\CatalogoBiblioteca.java",
    "br\ufrn\laes\biblioteca\controller\BibliotecaController.java"
) | ForEach-Object { Join-Path $src $_ }

& $openjml.Source --esc $sources
