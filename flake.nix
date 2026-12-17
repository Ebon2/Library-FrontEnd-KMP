{
  description = "Jetpack frontend implementation project";

  inputs = {
    nixpkgs.url = "github:NixOS/nixpkgs/nixos-26.05";
    flake-utils.url = "github:numtide/flake-utils";
  };

  outputs = { self, nixpkgs, flake-utils }:
    flake-utils.lib.eachDefaultSystem (system:
      let
        pkgs = import nixpkgs {
          inherit system;
          config = {
            allowUnfree = true;
            android_sdk.accept_license = true;
          };
        };

        # Configuración correcta del SDK usando composeAndroidPackages
        androidComposition = pkgs.androidenv.composeAndroidPackages {
          buildToolsVersions = [ "34.0.0" "35.0.0" ];
          platformVersions = [ "34" "35" ];
          abiVersions = [ "x86_64" ];
          includeSystemImages = false;
          includeEmulator = false;
        };
      in {
        devShells.default = pkgs.mkShell {
          packages = with pkgs; [
            bash
            jdk21
            gradle
            rpm
            git
            docker
            docker-compose
            postgresql
            androidComposition.androidsdk # Acceso directo al SDK
          ];

          shellHook = ''
            export ANDROID_HOME="${androidComposition.androidsdk}/libexec/android-sdk"
            export ANDROID_SDK_ROOT="$ANDROID_HOME"

            # Escribe o sobrescribe el archivo local.properties para Gradle
            echo "sdk.dir=$ANDROID_HOME" > local.properties
          '';
        };
      }
    );
}