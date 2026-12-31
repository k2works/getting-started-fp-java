{ packages ? import <nixpkgs> {} }:
let
  baseShell = import ../../shells/shell.nix { inherit packages; };
in
packages.mkShell {
  inherit (baseShell) pure;
  buildInputs = baseShell.buildInputs ++ (with packages; [
    jdk25
    maven
    gradle_9
  ]);
  shellHook = ''
    ${baseShell.shellHook}
    export JAVA_HOME="${packages.jdk25.home}"
    echo "Java development environment activated"
    echo "  - JDK: $(javac -version 2>&1)"
    echo "  - Maven: $(mvn -version | head -n 1)"
    echo "  - Gradle: $(gradle -version | grep Gradle)"
  '';
}
