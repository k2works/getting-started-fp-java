{ packages ? import <nixpkgs> {} }:
let
  baseShell = import ../../shells/shell.nix { inherit packages; };
in
packages.mkShell {
  inherit (baseShell) pure;
  buildInputs = baseShell.buildInputs ++ (with packages; [
    jdk25
    gradle_9
    kotlin
  ]);
  shellHook = ''
    ${baseShell.shellHook}
    export JAVA_HOME="${packages.jdk25.home}"
    echo "Kotlin development environment activated"
    echo "  - JDK: $(javac -version 2>&1)"
    echo "  - Kotlin: $(kotlinc -version 2>&1 | tail -n 1)"
    echo "  - Gradle: $(gradle -version | grep Gradle)"
  '';
}
