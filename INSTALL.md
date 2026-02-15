# Install JDK 25 and Maven on macOS

## Option A: Using Homebrew (recommended)

### 1. Install Homebrew (if you don’t have it)

In Terminal, run:

```bash
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
```

Follow the prompts. After install, it may ask you to add Homebrew to your PATH (e.g. for Apple Silicon):

```bash
echo 'eval "$(/opt/homebrew/bin/brew shellenv)"' >> ~/.zprofile
eval "$(/opt/homebrew/bin/brew shellenv)"
```

### 2. Install JDK 25

**Simple option (OpenJDK from Homebrew):**

```bash
brew install openjdk@25
```

Or install the latest OpenJDK (currently 25): `brew install openjdk`.

**Alternative:** Eclipse Temurin (also OpenJDK, different build): `brew install --cask temurin@25`.  
**Oracle’s build:** `brew install --cask oracle-jdk@25`.

**Note:** The `openjdk` formula is “keg-only”, so it won’t override the system Java by default. To make `java`/`javac` use it, either add Homebrew’s OpenJDK to your PATH, or symlink it:

```bash
sudo ln -sfn $(brew --prefix)/opt/openjdk@25/libexec/openjdk.jdk /Library/Java/JavaVirtualMachines/openjdk.jdk
```

### 3. Install Maven

```bash
brew install maven
```

### 4. Confirm installation

```bash
java -version    # should show version 25
javac -version  # should show version 25
mvn -v          # should show Maven and Java 25
```

If `java` still points to an older JDK or the macOS stub, use the symlink above (for `openjdk`) or ensure your PATH picks up the Homebrew JDK first.

---

## Option B: Without Homebrew

### JDK 25

1. Open [https://adoptium.net/temurin/releases/](https://adoptium.net/temurin/releases/).
2. Choose **Version: 25**, **OS: macOS**, and your architecture (aarch64 for Apple Silicon, x64 for Intel).
3. Download the **.pkg** and run it.
4. The JDK will be installed under `/Library/Java/JavaVirtualMachines/`.

### Maven

1. Download the binary zip from [https://maven.apache.org/download.cgi](https://maven.apache.org/download.cgi).
2. Unzip (e.g. to `~/tools/apache-maven-3.9.x`).
3. Add to `~/.zshrc` or `~/.bash_profile`:

   ```bash
   export PATH="$HOME/tools/apache-maven-3.9.x/bin:$PATH"
   ```

4. Restart the terminal and run `mvn -v`.

---

## After installation

From the project directory:

```bash
cd /Users/gad/Documents/gd_playground/Learning_Java
mvn compile
mvn exec:java
```
