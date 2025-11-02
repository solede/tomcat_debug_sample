# 🚀 F5キー実行時のフロー

以下は、VS CodeでF5キーを押したときの処理フローです：

## 📋 ステータス一覧
- ✅ 設定完了済み
- 🔄 実行中プロセス  
- ⚠️ 注意が必要
- 🎯 重要なポイント

```mermaid
graph TD
    A[F5キー押下] --> B[launch.json読み込み]
    B --> C[最初のconfiguration選択]
    C --> D[preLaunchTask: Build and Deploy to Tomcat]
    D --> E[Build WAR タスク実行]
    E --> F[Deploy to Tomcat タスク実行]
    F --> G[デバッガーアタッチ localhost:8000]
    G --> H[デバッグセッション開始]
    
    style A fill:#e1f5fe
    style H fill:#c8e6c9
```

## デバッグアーキテクチャ全体図

```mermaid
graph TB
    subgraph "開発者"
        DEV[開発者がF5押下]
        BP[ブレークポイント設定]
        STEP[ステップ実行]
    end
    
    subgraph "VS Code"
        LC[launch.json]
        TSK[tasks.json]
        DBG[Javaデバッガー]
    end
    
    subgraph "ビルドプロセス"
        MVN[Maven clean package]
        WAR[WAR生成]
        DEPLOY[webappsにデプロイ]
    end
    
    subgraph "Tomcat JVM"
        JDWP[JDWP Agent<br/>port:8000]
        APP[tomcat-sample-app]
        SERVLET[AppServlet.java]
    end
    
    subgraph "ブラウザ"
        HTTP[HTTP Request<br/>:8080]
    end
    
    DEV --> LC
    LC --> TSK
    TSK --> MVN
    MVN --> WAR
    WAR --> DEPLOY
    DEPLOY --> APP
    
    LC --> DBG
    DBG <--> JDWP
    JDWP --> SERVLET
    
    HTTP --> SERVLET
    BP --> SERVLET
    SERVLET --> STEP
    
    style JDWP fill:#ffeb3b
    style DBG fill:#2196f3
    style SERVLET fill:#4caf50
```

## 🎯 デバッグ設定の種類

```mermaid
graph LR
    A[📄 launch.json] --> B[🔌 attach mode]
    A --> C[🚀 launch mode]
    B --> D[🔗 既存プロセスに接続]
    C --> E[▶️ 新しいプロセス起動]
```

## 🛠️ 主要ファイルの役割

| ファイル | 絵文字 | 役割 | ステータス |
|---------|--------|------|-----------|
| `launch.json` | 🎯 | デバッガー設定 | ✅ 設定済み |
| `tasks.json` | ⚙️ | ビルド・デプロイ | ✅ 設定済み |
| `startup-debug.bat` | 🚀 | デバッグ起動 | ✅ 作成済み |
| `pom.xml` | 📦 | Maven設定 | ✅ 既存 |
| `AppServlet.java` | 📄 | アプリケーション | ✅ 既存 |

## ファイル関係図

```mermaid
graph TB
    subgraph "VS Code設定"
        L[launch.json]
        T[tasks.json]
        S[settings.json]
    end
    
    subgraph "Tomcat"
        TC[startup.bat]
        TD[startup-debug.bat]
        TW[webapps/]
    end
    
    subgraph "プロジェクト"
        P[pom.xml]
        J[AppServlet.java]
        W[WAR file]
    end
    
    L --> T
    T --> P
    P --> W
    W --> TW
    TD --> TC
```