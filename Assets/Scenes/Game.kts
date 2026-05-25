{
	"scene": obj = {
		"env": obj = {
			"sunColor": vec3 = <1 1 1>;
			"sunRotation": vec3 = <75 0 0>;
			"skyColor": vec3 = <0.8 0.8 1>;
			"groundColor": vec3 = <0.7 0.5 0.6>;
			"sunIntensity": float = 1;
			"ambientIntensity": float = 0.4;
			"fogColor": vec3 = <1 1 1>;
			"fogRange": float = 0;
			"fogStart": float = 0;
		};
		"manager": int = 0;
	};
	"objects": array = [
		obj: {
			"position": vec3 = <0 -25 0>;
			"rotation": vec3 = <0 90 0>;
			"scale": vec3 = <15 15 15>;
			"name": str = "BackgroundTerrain";
			"typeId": int = 1192776375;
			"properties": obj = {
				"Model": str = "Assets/Models/BackgroundTerrain.kmdl";
				"Shadow": bool = 1;
				"Collision": bool = 1;
			};
		},
		obj: {
			"position": vec3 = <2.3 -30.300001 -6.4>;
			"rotation": vec3 = <0 0 0>;
			"scale": vec3 = <1 1 1>;
			"name": str = "Skybox";
			"typeId": int = 1192776375;
			"properties": obj = {
				"Model": str = "Assets/Models/Skybox.kmdl";
				"Shadow": bool = 1;
				"Collision": bool = 1;
			};
		},
		obj: {
			"position": vec3 = <0 0 -30>;
			"rotation": vec3 = <0 0 0>;
			"scale": vec3 = <1 1 1>;
			"name": str = "PipeSpawner";
			"typeId": int = 885561986;
			"properties": obj = {
				"delay": float = 3;
				"pipeMesh": str = "Assets/Models/Pipes.kmdl";
				"speed": float = 10;
			};
		},
		obj: {
			"position": vec3 = <0 0 0>;
			"rotation": vec3 = <0 0 0>;
			"scale": vec3 = <1 1 1>;
			"name": str = "Bird";
			"typeId": int = 1675313906;
			"properties": obj = {
				"gravity": float = 70;
				"jumpHeight": float = 0.4;
				"model": str = "Assets/Models/Bird.kmdl";
			};
		},
	];
}