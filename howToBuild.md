# howToBuild.md

このファイルはこのリポジトリ（tomcat-sample-app）のローカル環境構築・ビルド・デバッグ手順をまとめたものです。

## 前提 (Prerequisites)
- Windows（PowerShell / pwsh を使用する例を記載）
- JDK 11 以上（この環境では OpenJDK 17 を使用）
  - 動作確認: `java -version`
- Maven（ローカルにインストールするか、下の手順でワークスペースにダウンロードして使います）
- （オプション）Tomcat 9.x をローカルで動かす場合は Tomcat バイナリ
- **VS Code** と必要な拡張機能（下記の「必須VS Code拡張機能」セクション参照）

---

## 必須 VS Code 拡張機能

### 🎯 必須拡張機能
以下の拡張機能をインストールしてください：

```bash
# Extension Pack for Java（Java開発に必要な拡張機能パック）
code --install-extension vscjava.vscode-java-pack

# Community Server Connector（Tomcatサーバー管理）
code --install-extension redhat.vscode-community-server-connector

# Debugger for Java（Javaデバッグ機能）
code --install-extension vscjava.vscode-java-debug

# Maven for Java（Maven統合）
code --install-extension vscjava.vscode-maven
```

### 📦 Extension Pack for Java に含まれる拡張機能
- **Language Support for Java(TM) by Red Hat** - Java言語サポート
- **Debugger for Java** - Javaデバッグ機能
- **Test Runner for Java** - JUnitテスト実行
- **Maven for Java** - Maven統合
- **Project Manager for Java** - Javaプロジェクト管理
- **Visual Studio IntelliCode** - AI支援コード補完

### 🔧 推奨拡張機能（オプション）
```bash
# Thunder Client（HTTP APIテスト用）
code --install-extension rangav.vscode-thunder-client

# XML（pom.xml編集支援）
code --install-extension redhat.vscode-xml

# YAML（設定ファイル編集支援）  
code --install-extension redhat.vscode-yaml

# GitLens（Git履歴可視化）
code --install-extension eamodio.gitlens

# Bracket Pair Colorizer 2（括弧の色分け）
code --install-extension coenraads.bracket-pair-colorizer-2
```

### ⚙️ 拡張機能の設定
VS Code設定（`settings.json`）に以下を追加することを推奨：

```json
{
    "java.home": "C:/Program Files/Eclipse Adoptium/jdk-17.0.x-hotspot",
    "java.configuration.detectJdksAtStart": true,
    "java.debug.settings.hotCodeReplace": "auto",
    "java.debug.settings.enableRunDebugCodeLens": true,
    "maven.executable.path": "${workspaceFolder}/apache-maven/apache-maven-3.9.4/bin/mvn.cmd",
    "redhat.telemetry.enabled": false
}
```

### 🚀 Community Server Connector セットアップ
1. **サーバー追加**: Ctrl+Shift+P → "Servers: Add Server"
2. **Tomcatを選択**: "Apache Tomcat" を選択
3. **パス指定**: `${workspaceFolder}/tomcat/apache-tomcat-9.0.78` を指定
4. **ポート設定**: HTTP: 8080, Debug: 8000

---

## 推奨ディレクトリ構成（このリポジトリのルート）
- `D:\git\tomcat_sample`  (リポジトリルート)
  - `tomcat-sample-app/` (Maven プロジェクト)
  - `apache-maven/` (任意: 手動で置いた Maven バイナリ)
  - `tomcat/` (任意: 展開した Tomcat)

---

## 1) Java の確認
PowerShell で:

```powershell
java -version
```

JDK が見つからない場合は Oracle / OpenJDK / Corretto などをインストールしてください。

---

## 2) Maven の準備
以下のいずれかの方法を選んでください。

A) システムに Maven をインストールする（PATH に `mvn` が入る）
- winget (Windows 標準): `winget install -e --id Apache.Maven`
- Chocolatey: `choco install maven -y`
- scoop: `scoop install maven`

B) プロジェクトにローカルな Maven バイナリを配置する（このリポジトリと同階層に置く例）
- ダウンロード（例）:

```powershell
Invoke-WebRequest -Uri 'https://archive.apache.org/dist/maven/maven-3/3.9.4/binaries/apache-maven-3.9.4-bin.zip' -OutFile 'D:\git\tomcat_sample\apache-maven-3.9.4-bin.zip'
Expand-Archive -Path 'D:\git\tomcat_sample\apache-maven-3.9.4-bin.zip' -DestinationPath 'D:\git\tomcat_sample\apache-maven' -Force
# 実行例 (フルパスで mvn.cmd を呼ぶ)
& 'D:\git\tomcat_sample\apache-maven\apache-maven-3.9.4\bin\mvn.cmd' -v
```

C) Maven Wrapper を作成（チームで一貫した Maven バージョンを使いたい場合）
- 一度システムの Maven が必要:

```powershell
cd D:\git\tomcat_sample\tomcat-sample-app
mvn -N io.takari:maven:wrapper
# 生成されたら (Windows):
.\mvnw.cmd -v
```

---

## 3) プロジェクトのビルド
PowerShell でプロジェクトルートから（または `-f` で pom を指定）:

```powershell
# システム mvn を使う場合
mvn -f D:\git\tomcat_sample\tomcat-sample-app\pom.xml -U clean package

# またはローカルに展開した mvn を直接指定する場合
& 'D:\git\tomcat_sample\apache-maven\apache-maven-3.9.4\bin\mvn.cmd' -f D:\git\tomcat_sample\tomcat-sample-app\pom.xml -U clean package
```

成功すれば `tomcat-sample-app/target/tomcat-sample-app-1.0-SNAPSHOT.war` が生成されます。

---

## 4) (オプション) Tomcat にデプロイしてデバッグ起動
このリポジトリで行った手順の例を示します。

1. Tomcat をダウンロードして展開（例: Tomcat 9.0.78）

```powershell
Invoke-WebRequest -Uri 'https://archive.apache.org/dist/tomcat/tomcat-9/v9.0.78/bin/apache-tomcat-9.0.78-windows-x64.zip' -OutFile 'D:\git\tomcat_sample\apache-tomcat-9.0.78.zip'
Expand-Archive -Path 'D:\git\tomcat_sample\apache-tomcat-9.0.78.zip' -DestinationPath 'D:\git\tomcat_sample\tomcat' -Force
```

2. ビルド済 WAR を Tomcat の `webapps` にコピー

```powershell
Copy-Item -Path 'D:\git\tomcat_sample\tomcat-sample-app\target\tomcat-sample-app-1.0-SNAPSHOT.war' -Destination 'D:\git\tomcat_sample\tomcat\apache-tomcat-9.0.78\webapps\' -Force
```

3. Tomcat をデバッグモードで起動（ポート 8000）

```powershell
# 方法1: startup-debug.batを使用（推奨）
& 'D:\git\tomcat_sample\tomcat\apache-tomcat-9.0.78\bin\startup-debug.bat'

# 方法2: 手動でCATALINA_OPTSを設定
$env:CATALINA_HOME='D:\git\tomcat_sample\tomcat\apache-tomcat-9.0.78'
$env:CATALINA_OPTS='-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=8000'
& "$env:CATALINA_HOME\bin\startup.bat"
```

4. デバッグポートが LISTEN になっているか確認

```powershell
netstat -ano | Select-String ":8000"
```

5. Tomcat を停止する場合

```powershell
& "$env:CATALINA_HOME\bin\catalina.bat" stop
```

---

## 5) VS Code からデバッグ接続

### 🔧 事前準備（重要）
1. **Community Server Connector でTomcatをデバッグ起動**
   - サーバーリストでTomcatを右クリック
   - "Start in Debug Mode" を選択
   - JDWP port:8000 で起動を確認
   - **シンクロナイズ実行** でWARファイルをデプロイ

### 🚀 デバッグ実行
- このリポジトリの `.vscode/launch.json` に `Debug Tomcat App` が設定されています。
- **F5キー**を押すか、VS Code の「実行とデバッグ」から `Debug Tomcat App` を選択
- 自動でビルド→デプロイ→デバッガーアタッチ（ポート8000）が実行されます
- ブレークポイントを `tomcat-sample-app/src/main/java/com/example/AppServlet.java` に設定してブラウザからアクセスするとデバッグできます。

例: アプリ URL
- **通常**: http://localhost:8080/tomcat-sample-app/app
- **デバッグ用**: http://localhost:8080/tomcat-sample-app/app?debug=1

※デプロイ先は `tomcat-sample-app.war` として `webapps/` に配置されます

---

## 6) よくあるトラブルと対処

### ⚠️ 環境構築関連
- **mvn が見つからない**: PATH に mvn を追加するか、上記のフルパスで `mvn.cmd` を実行してください。
- **`java` が見つからない**: JDK をインストールし、`java -version` を確認。
- **`CATALINA_HOME` のエラー**: Tomcat を起動する前に `CATALINA_HOME` と `CATALINA_BASE` を正しくセットしてください（上記手順を参照）。

### 🔌 VS Code / 拡張機能関連
- **Java拡張機能が動作しない**: 
  - VS Code再起動後、Ctrl+Shift+P → "Java: Reload Projects"
  - `settings.json` で `java.home` パスを確認
- **Community Server Connector でサーバーが見つからない**:
  - Tomcatフォルダのパスを再確認
  - VS Code再起動後に再設定
- **デバッグが接続できない**:
  - Community Server Connector でTomcatがDebugモードで起動済みか確認
  - `netstat -ano | Select-String ":8000"` でJDWPポートを確認

### 🚀 デバッグ関連  
- **Connection refused エラー**: Tomcatがデバッグモードで起動していない。Community Server ConnectorでDebug Mode起動を確認。
- **デバッグポートの競合**: 既に 8000 を別プロセスが使っている場合は `startup-debug.bat` でポートを変更し、`launch.json` の port を同じ値に合わせてください。
- **ブレークポイントが無視される**: プロジェクトのクリーンビルドを実行（ソースマップ不一致）
- **テストで NPE が出る**: テスト内で `response.getWriter()` をモックしていないと NPE になります（このリポジトリでは既に修正済み）。

---

## 7) 追加メモ / 推奨

### 🔧 開発効率化
- **Maven Wrapper**: チームで同じ Maven バージョンを使う場合は Maven Wrapper を導入することをおすすめします。
- **VS Code タスク**: Tomcat の起動・停止を VS Code のタスクに登録するとより便利です。
- **ホットリロード**: `java.debug.settings.hotCodeReplace` を "auto" に設定でコード変更の即座反映

### 📚 参考リンク
- **VS Code Java開発**: https://code.visualstudio.com/docs/languages/java
- **Community Server Connector**: https://github.com/redhat-developer/vscode-rsp-ui
- **Maven設定**: https://code.visualstudio.com/docs/java/java-build

### 🎯 推奨開発フロー
1. Community Server Connector でTomcatをDebug Mode起動
2. VS Code でブレークポイント設定
3. F5キーでデバッグ開始（自動ビルド・デプロイ）
4. ブラウザでアプリにアクセス
5. コード修正 → ホットリロードまたは再ビルド

---

以上。手順に従って実行できない箇所があれば、そのエラー出力を貼ってください。こちらで続けて対応します。
