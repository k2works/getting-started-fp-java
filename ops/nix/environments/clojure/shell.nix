{ packages ? import <nixpkgs> {} }:
let
  baseShell = import ../../shells/shell.nix { inherit packages; };
in
packages.mkShell {
  inherit (baseShell) pure;
  buildInputs = baseShell.buildInputs ++ (with packages; [
    jdk25
    (clojure.override { jdk = jdk25; })
    leiningen
    babashka
    clojure-lsp
  ]);
  shellHook = ''
    ${baseShell.shellHook}
    export JAVA_HOME="${packages.jdk25.home}"
    echo "Clojure development environment activated"
    echo "  - Clojure: $(clojure --version)"
    echo "  - Leiningen: $(lein --version | head -n 1)"
    echo "  - Babashka: $(bb --version)"
    echo "  - Clojure LSP: $(clojure-lsp --version)"
  '';
}
