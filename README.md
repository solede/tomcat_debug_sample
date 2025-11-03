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
- 🎨 [絵文字リスト](./emoji-list.md) - 技術文書用絵文字集
- 🛠️ [ビルド手順](./howToBuild.md) - 環境構築とビルド詳細手順
- 💬 [チャットテンプレート](./chat-session-template.md) - 新セッション用質問テンプレート

## 🎯 作成者メモ
このプロジェクトは以下の技術的な学びを含んでいます：
- JDWP (Java Debug Wire Protocol) の仕組み
- LineNumberTableによるソース-バイトコード対応
- VS Codeデバッガーの設定方法
- Mavenビルドとデプロイの自動化
- Git管理のベストプラクティス

---
**最終更新**: 2025年11月3日
**環境**: Windows + PowerShell