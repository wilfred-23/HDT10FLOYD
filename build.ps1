param(
    [string]$Action = "compile"
)

function Compile-Code {

    mkdir out -ErrorAction SilentlyContinue

    javac -d out src/main/java/com/template/*.java

    Write-Host "Compilacion finalizada."
}

function Run-App {

    Compile-Code

    java -cp out com.template.Main
}

switch ($Action) {

    "compile" {
        Compile-Code
    }

    "run" {
        Run-App
    }
}