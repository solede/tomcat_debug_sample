# 🎯 デバッグ時のソース-バイトコード関係

## 🔍 なぜwebapps配下でソースコードをデバッグできるのか？

```mermaid
graph TB
    subgraph "開発環境"
        SRC[📄 AppServlet.java<br/>ソースコード]
        IDE[💻 VS Code<br/>デバッガー]
    end
    
    subgraph "コンパイル過程"
        MVN[📦 Maven<br/>javac -g]
        DEBUG_INFO[📊 デバッグ情報<br/>LineNumberTable]
    end
    
    subgraph "実行環境 (webapps)"
        CLS[⚙️ AppServlet.class<br/>バイトコード]
        MAP[🗺️ ソースマッピング<br/>行番号対応表]
    end
    
    subgraph "JVM実行"
        JDWP[🔗 JDWP Agent<br/>デバッグ通信]
        EXEC[🚀 実行エンジン<br/>バイトコード実行]
    end
    
    SRC --> MVN
    MVN --> DEBUG_INFO
    DEBUG_INFO --> CLS
    CLS --> MAP
    MAP --> JDWP
    JDWP <--> IDE
    EXEC --> CLS
    
    style DEBUG_INFO fill:#ffeb3b
    style MAP fill:#e1f5fe
    style JDWP fill:#c8e6c9
```

## 📋 デバッグ情報の内容

| 情報種類 | 埋め込み先 | 役割 |
|---------|-----------|------|
| **SourceFile** | `.class` | ソースファイル名 |
| **LineNumberTable** | メソッド内 | 行番号↔バイトコード対応 |
| **LocalVariableTable** | メソッド内 | 変数名・型情報 |
| **LocalVariableTypeTable** | メソッド内 | ジェネリクス型情報 |

## 🔧 実際のマッピング例

```java
// AppServlet.java (ソース)
14: response.setContentType("text/html");
16: String debugParam = request.getParameter("debug");
17: if ("1".equals(debugParam)) {
```

```
// AppServlet.class (バイトコード + デバッグ情報)
LineNumberTable:
  line 14: 0    // バイトコード位置0が14行目に対応
  line 16: 8    // バイトコード位置8が16行目に対応  
  line 17: 17   // バイトコード位置17が17行目に対応
```

## 🎯 デバッグフロー詳細

### 1️⃣ ブレークポイント設定
```
VS Code: 「14行目にブレークポイント」
    ↓ (JDWP通信)
JVM: 「LineNumberTableで14行目→バイトコード位置0を特定」
    ↓
JVM: 「位置0にブレークポイント設定完了」
```

### 2️⃣ 実行と停止
```
HTTP Request → Tomcat → AppServlet.class
    ↓
JVM: 「バイトコード位置0に到達」
    ↓
JVM: 「ブレークポイントで実行停止」
    ↓ (JDWP通信)
VS Code: 「14行目で停止表示」
```

### 3️⃣ デバッグ操作
```
VS Code: 「変数値表示要求」
    ↓ (JDWP通信)  
JVM: 「LocalVariableTableから変数情報取得」
    ↓
JVM: 「現在の変数値を送信」
    ↓ (JDWP通信)
VS Code: 「Variables パネルに表示」
```

## 🔥 Hot Code Replace の仕組み

```mermaid
sequenceDiagram
    participant DEV as 👨‍💻 開発者
    participant IDE as 💻 VS Code  
    participant JVM as ⚙️ JVM
    participant APP as 🌐 Webアプリ
    
    DEV->>IDE: ソースコード変更
    IDE->>IDE: 自動コンパイル
    IDE->>JVM: 新しいクラス送信 (JDWP)
    JVM->>JVM: クラス置換実行
    JVM->>APP: 新しいコードで実行継続
    APP->>DEV: 即座に変更反映
```

## ✨ まとめ

**答え**: デバッグ時にwebapps配下で開発中コードが動く理由

1. **実際は** `.class` ファイル（バイトコード）が実行されている
2. **デバッグ情報** がバイトコードに埋め込まれている  
3. **JDWP** によりソース↔バイトコードが対応付けられる
4. **VS Code** がソースファイルでデバッグビューを提供
5. **Hot Code Replace** により実行中変更も可能

つまり、「ソースコードが直接動いている」のではなく、「ソースコードとバイトコードが緻密に連携している」のです！🎯