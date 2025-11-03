# 🚀 Tomcat Sample - デバッグ環境構築プロジェクト

## 📋 プロジェクト概要
VS Code + Community Server Connectorを使ったTomcat Java Servletのデバッグ開発環境

## ⚙️ 環境構成
- **Java**: Amazon Corretto JDK 17
- **Tomcat**: Apache Tomcat 9.0.78
- **ビルドツール**: Maven 3.9.4
- **IDE**: VS Code + Extensions

## 🎯 主な機能
- ✅ F5キーでワンクリックデバッグ起動
- 🔄 自動ビルド・デプロイ
- 🐛 ソースレベルデバッグ
- 🔥 Hot Code Replace対応

## 🚀 クイックスタート

### 1. Tomcat起動
```bash
# デバッグモードで起動
./tomcat/apache-tomcat-9.0.78/bin/startup-debug.bat
```

### 2. VS Codeでデバッグ
1. **F5** キーを押す
2. "Debug Tomcat App" を選択
3. 自動でビルド→デプロイ→アタッチ

### 3. アプリケーションアクセス
- **通常**: http://localhost:8080/tomcat-sample-app/app
- **デバッグ**: http://localhost:8080/tomcat-sample-app/app?debug=1

## 📁 重要ファイル

| ファイル | 説明 |
|---------|------|
| `.vscode/launch.json` | 🎯 デバッグ接続設定 |
| `.vscode/tasks.json` | ⚙️ ビルド・デプロイタスク |
| `startup-debug.bat` | 🚀 Tomcatデバッグ起動 |
| `debug-*.md` | 📚 技術ドキュメント |

## 🔧 トラブルシューティング

### ポート確認
```bash
netstat -an | findstr :8000  # デバッグポート
netstat -an | findstr :8080  # Webポート
```

### ログ確認
```
tomcat/apache-tomcat-9.0.78/logs/catalina.*.log
```

## 📚 詳細ドキュメント
- 🔍 [デバッグフロー](./debug-flow.md) - F5実行時のフロー図解
- 🏗️ [デバッグアーキテクチャ](./debug-architecture.md) - JDWP・ソース-バイトコード対応の技術詳細
- 📂 [クラスファイル配置](./class-file-locations.md) - ビルド成果物の場所と流れ
- 🛠️ [ビルド手順](./howToBuild.md) - 環境構築とビルド詳細手順

## 🎯 作成者メモ
このプロジェクトは以下の技術的な学びを含んでいます：
- JDWP (Java Debug Wire Protocol) の仕組み
- LineNumberTableによるソース-バイトコード対応
- VS Codeデバッガーの設定方法
- Mavenビルドとデプロイの自動化
- Git管理のベストプラクティス

## 🔄 新しいチャットセッションの開始方法

### 📋 推奨する最初のメッセージ
```
「d:\git\tomcat_sample\README.mdを読んでプロジェクト概要を把握してください」
```

### 🎯 段階的なファイル指定例
```
1️⃣ README.md（全体概要の把握）
2️⃣ .vscode/launch.json（デバッグ設定の詳細確認）
3️⃣ debug-architecture.md（技術的な仕組み詳細）
4️⃣ エラーログファイル（問題発生時のトラブルシューティング）
```

### 💡 効果的な質問テンプレート

#### プロジェクト概要確認
```
README.mdを読んで、このTomcatデバッグプロジェクトについて教えてください。
```

#### 設定確認・変更
```
.vscode/launch.jsonと.vscode/tasks.jsonを確認して、
F5デバッグ実行の設定について説明してください。
```

#### トラブルシューティング
```
Tomcatデバッグで（具体的なエラー）が発生しています。
以下のファイルを確認して問題を特定してください：
- .vscode/launch.json
- startup-debug.bat
- （エラーログファイル）
```

### ⚠️ **重要なポイント**
- **ファイル名を明示的に指定**することが必須
- **段階的に情報提供**すると理解しやすい
- **具体的な問題・質問内容**を含める

---
**最終更新**: 2025年11月3日
**環境**: Windows + PowerShell