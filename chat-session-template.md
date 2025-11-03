# 🚀 新しいチャットセッション用テンプレート

## 📋 基本情報共有テンプレート

### プロジェクト概要
```
このTomcat開発プロジェクト（d:\git\tomcat_sample）について質問があります。

【読み込んでほしいファイル】
- README.md（プロジェクト概要）
- debug-flow.md（F5実行フロー） 
- debug-architecture.md（技術詳細）
- .vscode/launch.json（デバッグ設定）
- .vscode/tasks.json（ビルド設定）

【現在の状況】
- VS Code + Community Server Connectorでデバッグ環境構築済み
- F5キーでワンクリックデバッグ可能
- JDWP接続でソースレベルデバッグ対応

【質問内容】
（具体的な質問をここに書く）
```

### 設定確認用テンプレート
```
launch.jsonとtasks.jsonの設定内容を確認して、
（具体的な確認したい内容）について教えてください。

※ .vscode/launch.jsonと.vscode/tasks.jsonを読み込んでください
```

### トラブルシューティング用テンプレート  
```
Tomcatデバッグでエラーが発生しています。
以下のファイルを確認して問題を特定してください：

- （エラーログファイル）
- .vscode/launch.json
- startup-debug.bat

【エラー内容】
（具体的なエラーメッセージ）
```

## 🔄 コンテキスト継承のコツ

### 段階的な情報提供
```
1️⃣ 「README.mdを読んでプロジェクト概要を把握してください」
2️⃣ 「次に.vscode/launch.jsonを確認してデバッグ設定を見てください」  
3️⃣ 「その設定で○○の問題が発生していますが...」
```

### ファイル参照の明示
```
❌ 「設定に問題があります」
✅ 「.vscode/launch.jsonの8-12行目の設定に問題があります」
```