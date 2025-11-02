# 🔍 デバッグ情報付きクラスファイルの出力場所と流れ

## 📁 クラスファイルの出力場所マップ

```mermaid
graph TD
    subgraph "ソース"
        SRC[📄 src/main/java/com/example/<br/>AppServlet.java]
    end
    
    subgraph "ビルド出力"
        TARGET[📦 target/classes/com/example/<br/>AppServlet.class<br/>🎯 デバッグ情報付き]
    end
    
    subgraph "WAR生成"
        WAR[📦 target/tomcat-sample-app-1.0-SNAPSHOT.war<br/>WEB-INF/classes/com/example/<br/>AppServlet.class]
    end
    
    subgraph "デプロイ先"
        WEBAPP[🌐 webapps/tomcat-sample-app/<br/>WEB-INF/classes/com/example/<br/>AppServlet.class<br/>🚀 実行時使用]
    end
    
    SRC --> |mvn compile| TARGET
    TARGET --> |mvn package| WAR
    WAR --> |デプロイ| WEBAPP
    
    style TARGET fill:#e1f5fe
    style WEBAPP fill:#c8e6c9
```

## 🎯 各場所の詳細

### 1️⃣ **ビルド時出力**: target/classes/
- **パス**: `tomcat-sample-app/target/classes/com/example/AppServlet.class`
- **生成**: `mvn compile` または `mvn package`
- **特徴**: デバッグ情報含む、開発時の中間生成物
- **用途**: IDEでの参照、WARファイル生成の元

### 2️⃣ **WAR内包**: target/*.war
- **パス**: `target/tomcat-sample-app-1.0-SNAPSHOT.war`内の`WEB-INF/classes/`
- **生成**: `mvn package`
- **特徴**: デプロイ用アーカイブ
- **内容確認**: 
  ```bash
  jar -tf target/tomcat-sample-app-1.0-SNAPSHOT.war | grep AppServlet
  ```

### 3️⃣ **実行時場所**: webapps配下
- **パス**: `webapps/tomcat-sample-app/WEB-INF/classes/com/example/AppServlet.class`
- **生成**: WARファイルのデプロイ時に展開
- **特徴**: Tomcatが実際に読み込むクラス
- **用途**: 🚀 **実際にデバッグされるのはここ**

## 🔍 実際の確認方法

### ファイルサイズ比較
```bash
# ビルド出力
ls -la target/classes/com/example/AppServlet.class

# デプロイ先  
ls -la webapps/tomcat-sample-app/WEB-INF/classes/com/example/AppServlet.class
```

### デバッグ情報確認
```bash
# どちらも同じデバッグ情報を持つ
javap -l -p target/classes/com/example/AppServlet.class
javap -l -p webapps/tomcat-sample-app/WEB-INF/classes/com/example/AppServlet.class
```

## ⚡ ファイル更新のタイミング

### 開発サイクル
```mermaid
sequenceDiagram
    participant DEV as 👨‍💻 開発者
    participant SRC as 📄 ソース
    participant TARGET as 📦 target/classes
    participant WAR as 📦 WARファイル
    participant WEBAPP as 🌐 webapps
    
    DEV->>SRC: コード変更
    DEV->>TARGET: mvn compile
    Note over TARGET: AppServlet.class更新<br/>デバッグ情報付き
    DEV->>WAR: mvn package  
    Note over WAR: WAR再生成
    DEV->>WEBAPP: デプロイ(Copy-Item)
    Note over WEBAPP: 実行用クラス更新
```

## 🎯 VS Codeデバッガーが参照する場所

```mermaid
graph LR
    subgraph "VS Code"
        SRC[📄 AppServlet.java<br/>ソースファイル]
        DBG[🔍 Javaデバッガー]
    end
    
    subgraph "実行環境"
        WEBAPP[🌐 webapps/..../AppServlet.class<br/>🎯 実際の実行クラス]
    end
    
    subgraph "JDWP通信"
        MAPPING[🗺️ ソースマッピング<br/>LineNumberTable使用]
    end
    
    SRC --> DBG
    DBG <--> |JDWP| MAPPING
    MAPPING <--> WEBAPP
    
    style WEBAPP fill:#ffeb3b
    style MAPPING fill:#e1f5fe
```

### 重要なポイント 🎯
1. **VS Codeで表示**: `src/main/java/AppServlet.java`
2. **実際に実行**: `webapps/.../WEB-INF/classes/.../AppServlet.class` 
3. **デバッガーが橋渡し**: JDWPプロトコル + LineNumberTable

## 🔧 デバッグ情報の確認コマンド

### Maven出力確認
```bash
# コンパイル出力を詳細表示
mvn compile -X | grep javac

# デバッグオプション確認  
mvn help:effective-pom | grep compiler
```

### クラスファイル解析
```bash
# ファイル情報
file target/classes/com/example/AppServlet.class

# デバッグ情報詳細
javap -verbose target/classes/com/example/AppServlet.class

# 行番号テーブルのみ
javap -l target/classes/com/example/AppServlet.class
```

## ✨ まとめ

**デバッグ情報付きクラスファイルの場所**:

1. **📦 target/classes/** - ビルド時の出力先（中間生成物）
2. **📦 target/*.war** - パッケージ化されたアーカイブ内
3. **🌐 webapps/...** - Tomcatの実行時デプロイ先 ← **デバッグ時に使用**

**すべて同じデバッグ情報**を持っており、VS CodeのデバッガーはJDWP経由で**webapps配下の実行中クラス**と**ソースファイル**を対応付けています！🎯