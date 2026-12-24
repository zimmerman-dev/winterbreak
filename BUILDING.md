# Building and Running winterbreak

This project compiles directly with `javac` and runs with `java`. No Maven or Gradle setup is required.

## 1. First-Time Smoke Test

Right after running `setup.sh`, a temporary `Main.java` file is ready inside `src/dev/jzimmerman/winterbreak/`.

1. Compile and run it to confirm everything works:

```sh
./compile.sh
./run.sh Main
```

2. Delete both the temporary source file and its compiled bytecode before adding your real classes:

```sh
rm -f src/dev/jzimmerman/winterbreak/Main.java
rm -f classes/dev/jzimmerman/winterbreak/Main.class
```

Removing the `.class` file matters because `./run.sh` executes bytecode from `classes/`, not the `.java` file.

## 2. Compiling

Compile all `.java` files in `src/dev/jzimmerman/winterbreak/`:

```sh
./compile.sh
```

Any `.jar` files you drop into `lib/` are picked up automatically on the classpath (`classes:lib/*`).

## 3. Running a Class

Pass the class name by itself—leave off both the `dev.jzimmerman.winterbreak.` package prefix and the `.java` extension:

```sh
./run.sh ClassName
```

If your `main` method accepts command-line arguments, add them after the class name:

```sh
./run.sh ClassName arg1 arg2
```

## 4. Where Compiled Files Go

Compiled `.class` files are placed under `classes/dev/jzimmerman/winterbreak/`, mirroring `src/dev/jzimmerman/winterbreak/`.

Git ignores `classes/`, so build output stays out of your commits.

## 5. Generating Javadoc

Build HTML API documentation for `dev.jzimmerman.winterbreak` into `docs/`:

```sh
javadoc -d docs -classpath "classes:lib/*" -sourcepath src dev.jzimmerman.winterbreak
```

Git ignores `docs/` as well, so generated HTML files stay local unless you choose to publish them.
