# コード品質チェック / Code Quality Assessment

このプロジェクトには、ソースコードの品質を評価するための複数のツールが設定されています。

## 🔍 導入されているツール

### 1. Checkstyle
- **目的**: コーディングスタイルの一貫性チェック
- **ルールセット**: Google Java Style Guide
- **チェック内容**: インデント、行の長さ、Javadocコメント、import順序など

### 2. PMD
- **目的**: コード品質とベストプラクティスの分析
- **ルールセット**: Java Quickstart
- **チェック内容**: 潜在的なバグ、未使用コード、複雑度、最適化の機会など

### 3. SpotBugs
- **目的**: バグパターンの検出
- **設定**: 最大努力レベル、低閾値
- **チェック内容**: null参照、リソースリーク、セキュリティ脆弱性、パフォーマンスの問題など

## 🚀 使用方法

### コード品質チェックの実行

プロジェクトのルートディレクトリで以下のコマンドを実行します：

```bash
cd tomcat-sample-app
mvn clean verify
```

このコマンドは：
1. プロジェクトをクリーンビルド
2. テストを実行
3. すべてのコード品質チェックを実行

### HTML レポートの生成

より詳細なレポートをHTML形式で生成するには：

```bash
cd tomcat-sample-app
mvn clean site
```

生成されたレポートは以下の場所に保存されます：
- **メインレポート**: `target/site/index.html`
- **Checkstyleレポート**: `target/site/checkstyle.html`
- **PMDレポート**: `target/site/pmd.html`
- **SpotBugsレポート**: `target/site/spotbugs.html`
- **重複コード検出**: `target/site/cpd.html`

### 個別ツールの実行

特定のツールだけを実行したい場合：

```bash
# Checkstyleのみ
mvn checkstyle:check

# PMDのみ
mvn pmd:check

# SpotBugsのみ
mvn spotbugs:check

# SpotBugs GUI（詳細な分析結果を確認）
mvn spotbugs:gui
```

## 📊 現在の品質状態

最新の `mvn verify` 実行結果：

### Checkstyle
- **検出された問題**: 21件
- **主な問題**:
  - インデントの不整合（Google Style では2スペース推奨）
  - 行の長さが100文字を超過
  - Javadocコメントの欠如
  - import文の順序

### PMD
- **検出された問題**: 1件
- **主な問題**:
  - `AppServlet:27` - PrintWriter リソースが適切にクローズされていない（Priority 3）

### SpotBugs
- **検出された問題**: 1件（Low）
- **詳細**:
  - `AppServlet` が `Serializable` だが `serialVersionUID` が未定義

## 🔧 推奨される改善

### 優先度: 高
1. **SpotBugs警告の修正**: 
   - `AppServlet` に `serialVersionUID` を追加
2. **PMD警告の修正**:
   - PrintWriter リソースを try-with-resources で適切にクローズ

### 優先度: 中
1. **Javadocコメントの追加**: 
   - すべてのpublicクラスとメソッドに説明を追加
2. **コードフォーマットの統一**:
   - Google Java Style Guide に従ってインデントを2スペースに統一

### 優先度: 低
1. **行の長さ調整**:
   - 100文字を超える行を分割

## 📝 設定ファイル

コード品質チェックの設定は `pom.xml` に記述されています：

```xml
<build>
  <plugins>
    <!-- Checkstyle Plugin -->
    <plugin>
      <groupId>org.apache.maven.plugins</groupId>
      <artifactId>maven-checkstyle-plugin</artifactId>
      ...
    </plugin>
    
    <!-- PMD Plugin -->
    <plugin>
      <groupId>org.apache.maven.plugins</groupId>
      <artifactId>maven-pmd-plugin</artifactId>
      ...
    </plugin>
    
    <!-- SpotBugs Plugin -->
    <plugin>
      <groupId>com.github.spotbugs</groupId>
      <artifactId>spotbugs-maven-plugin</artifactId>
      ...
    </plugin>
  </plugins>
</build>
```

## 🎯 CI/CD統合

これらのツールは継続的インテグレーション（CI）パイプラインに統合できます：

```bash
# CI環境での実行例
mvn clean verify site
```

ビルドは品質チェックで問題が検出されても失敗しませんが、
レポートで問題を確認し、定期的に改善することを推奨します。

## 📚 参考リンク

- [Checkstyle Documentation](https://checkstyle.sourceforge.io/)
- [PMD Documentation](https://pmd.github.io/)
- [SpotBugs Documentation](https://spotbugs.github.io/)
- [Google Java Style Guide](https://google.github.io/styleguide/javaguide.html)

---
**最終更新**: 2025年12月29日
