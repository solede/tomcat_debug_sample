# 🚀 F5キー実行時のフロー

以下は、VS CodeでF5キーを押したときの処理フローです：

## 📋 ステータス一覧
- ✅ 設定完了済み
- 🔄 実行中プロセス  
- ⚠️ 注意が必要
- 🎯 重要なポイント

## 🔧 事前準備手順（必須）

### 1. Community Server Connectorでのセットアップ
```mermaid
graph TD
    A[Community Server Connector拡張] --> B[Tomcatサーバー追加]
    B --> C[デバッグモードで起動設定]
    C --> D[ポート8000でJDWP有効化]
    D --> E[Tomcatデバッグ起動]
    E --> F[サーバーステータス確認]
    
    style A fill:#ff9800
    style E fill:#4caf50
```

### 2. Tomcatデバッグ起動手順
1. **サーバーリストでTomcatを右クリック**
2. **"Start in Debug Mode"を選択**
3. **JDWP port:8000で起動確認**
4. **シンクロナイズ実行** - WARファイルをwebappsにデプロイ

## メインフロー（F5実行時）

```mermaid
graph TD
    A[F5キー押下] --> B[launch.json読み込み]
    B --> C[最初のconfiguration選択]
    C --> D{Tomcatデバッグ起動済み？}
    D -->|No| E[⚠️ エラー: Connection refused]
    D -->|Yes| F[preLaunchTask: Build and Deploy to Tomcat]
    F --> G[Build WAR タスク実行]
    G --> H[Deploy to Tomcat タスク実行]
    H --> I[デバッガーアタッチ localhost:8000]
    I --> J[デバッグセッション開始]
    
    style A fill:#e1f5fe
    style J fill:#c8e6c9
    style E fill:#f44336
```

## デバッグアーキテクチャ全体図

```mermaid
graph TB
    subgraph "開発者"
        DEV[開発者がF5押下]
        BP[ブレークポイント設定]
        STEP[ステップ実行]
    end
    
    subgraph "VS Code + Extensions"
        LC[launch.json]
        TSK[tasks.json]
        DBG[Javaデバッガー]
        CSC[Community Server Connector]
    end
    
    subgraph "ビルドプロセス"
        MVN[Maven clean package]
        WAR[WAR生成]
        DEPLOY[webappsにデプロイ]
        SYNC[シンクロナイズ]
    end
    
    subgraph "Tomcat JVM"
        JDWP[JDWP Agent<br/>port:8000]
        APP[tomcat-sample-app]
        SERVLET[AppServlet.java]
        TCS[Tomcat Server]
    end
    
    subgraph "ブラウザ"
        HTTP[HTTP Request<br/>:8080]
    end
    
    DEV --> LC
    CSC --> TCS
    TCS --> JDWP
    LC --> TSK
    TSK --> MVN
    MVN --> WAR
    WAR --> DEPLOY
    DEPLOY --> SYNC
    SYNC --> APP
    
    LC --> DBG
    DBG <--> JDWP
    JDWP --> SERVLET
    
    HTTP --> SERVLET
    BP --> SERVLET
    SERVLET --> STEP
    
    style JDWP fill:#ffeb3b
    style DBG fill:#2196f3
    style SERVLET fill:#4caf50
    style CSC fill:#ff9800
```

## 🎯 デバッグ設定の種類

```mermaid
graph LR
    A[📄 launch.json] --> B[🔌 attach mode]
    A --> C[🚀 launch mode]
    B --> D[🔗 既存プロセスに接続]
    C --> E[▶️ 新しいプロセス起動]
    
    subgraph "Community Server Connector"
        F[Debug Mode Start]
        G[Synchronize]
    end
    
    B --> F
    F --> G
```

## 🛠️ 主要ファイルの役割

| ファイル | 絵文字 | 役割 | ステータス |
|---------|--------|------|-----------|
| `launch.json` | 🎯 | デバッガー設定 | ✅ 設定済み |
| `tasks.json` | ⚙️ | ビルド・デプロイ | ✅ 設定済み |
| `startup-debug.bat` | 🚀 | デバッグ起動 | ⚠️ CSC使用時は不要 |
| `pom.xml` | 📦 | Maven設定 | ✅ 既存 |
| `AppServlet.java` | 📄 | アプリケーション | ✅ 既存 |
| Community Server Connector | 🔌 | サーバー管理 | ✅ 拡張機能 |

## 📝 実行手順チェックリスト

### 初回セットアップ
- [ ] Community Server Connector拡張インストール
- [ ] Tomcatサーバーを追加設定
- [ ] デバッグポート8000設定確認

### 毎回のデバッグ実行
1. [ ] **Community Server ConnectorでTomcatをDebug Modeで起動**
2. [ ] サーバーステータスが"Running (Debug)"を確認
3. [ ] F5キーでデバッグ開始
4. [ ] デバッガーアタッチ成功確認

## ファイル関係図

```mermaid
graph TB
    subgraph "VS Code設定"
        L[launch.json]
        T[tasks.json]
        S[settings.json]
        CSC[Community Server Connector]
    end
    
    subgraph "Tomcat"
        TC[startup.bat]
        TD[startup-debug.bat]
        TW[webapps/]
        TS[Tomcat Server Config]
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
    CSC --> TS
    TS --> TW
```

## ⚠️ トラブルシューティング

| 問題 | 原因 | 解決方法 |
|-----|------|---------|
| Connection refused | Tomcatがデバッグモードで起動していない | Community Server ConnectorでDebug Mode起動 |
| デバッガーアタッチ失敗 | ポート8000が使用中 | 他のプロセスを終了、またはポート変更 |
| WARデプロイ失敗 | 権限不足 | webappsフォルダーの書き込み権限確認 |
| ブレークポイント無視 | ソースマップ不一致 | プロジェクトのクリーンビルド実行 |