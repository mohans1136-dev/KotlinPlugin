# cordova-plugin-kotlin-check

Minimal Cordova plugin for verifying that Kotlin compiles and executes in an Android Cordova build, including OutSystems native mobile builds.

## What it does

The plugin exposes one JavaScript action:

```js
KotlinCheck.ping(success, error);
```

On Android, this calls `com.outsystems.kotlincheck.KotlinCheckPlugin`, implemented in Kotlin, and returns:

```json
{
  "ok": true,
  "message": "Kotlin is working",
  "language": "kotlin"
}
```

## OutSystems Extensibility Configuration

Use this plugin from a reachable Git repository URL.

For OutSystems 11 / legacy Cordova extensibility configuration:

```json
{
  "plugin": {
    "url": "https://github.com/YOUR_ORG/cordova-plugin-kotlin-check.git",
    "pluginName": "cordova-plugin-kotlin-check"
  },
  "preferences": {
    "android": [
      {
        "name": "GradlePluginKotlinEnabled",
        "value": "true"
      },
      {
        "name": "GradlePluginKotlinCodeStyle",
        "value": "official"
      }
    ]
  }
}
```

For newer OutSystems / MABS 12 style extensibility configuration:

```json
{
  "buildConfigurations": {
    "cordova": {
      "source": {
        "npm": "https://github.com/YOUR_ORG/cordova-plugin-kotlin-check.git"
      }
    }
  },
  "pluginConfigurations": {
    "cordova": {
      "preferences": {
        "android": {
          "GradlePluginKotlinEnabled": true,
          "GradlePluginKotlinCodeStyle": "official"
        }
      }
    }
  }
}
```

## OutSystems Client Action Wrapper

Create a client action that calls JavaScript similar to:

```js
KotlinCheck.ping(
  function (result) {
    $resolve(JSON.stringify(result));
  },
  function (error) {
    $reject(error);
  }
);
```

The important Android details are in `plugin.xml`:

- Kotlin is enabled with `GradlePluginKotlinEnabled`.
- The Kotlin compiler version is not pinned by this plugin; the OutSystems MABS/Cordova-Android build should choose it.
- Kotlin files are copied to `src/main/kotlin`.
- The Cordova service name is `KotlinCheck`.
- The Android class is registered as `com.outsystems.kotlincheck.KotlinCheckPlugin`.

Do not add `GradlePluginKotlinVersion` unless you know the exact Kotlin version required by your OutSystems MABS build and all Android dependencies. Pinning it too low can cause `compileDebugKotlin` failures when another dependency was compiled with a newer Kotlin metadata version.
