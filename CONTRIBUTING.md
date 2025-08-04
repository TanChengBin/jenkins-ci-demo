# 贡献指南

感谢您对 Jenkins CI Demo Backend 项目的关注！我们欢迎任何形式的贡献。

## 🤝 如何贡献

### 报告问题

如果您发现了 bug 或有功能建议，请：

1. 检查 [Issues](https://github.com/TanChengBin/jenkins-ci-demo/issues) 确保问题尚未被报告
2. 创建新的 Issue，详细描述问题或建议
3. 提供尽可能多的信息，包括：
   - 操作系统和版本
   - Java 版本
   - 错误信息和堆栈跟踪
   - 重现步骤

### 提交代码

1. **Fork 仓库**
   ```bash
   # 点击 GitHub 页面上的 Fork 按钮
   ```

2. **克隆您的 Fork**
   ```bash
   git clone https://github.com/YOUR_USERNAME/jenkins-ci-demo.git
   cd jenkins-ci-demo
   ```

3. **创建特性分支**
   ```bash
   git checkout -b feature/your-feature-name
   ```

4. **进行更改**
   - 遵循现有的代码风格
   - 添加必要的测试
   - 确保所有测试通过

5. **提交更改**
   ```bash
   git add .
   git commit -m "feat: add your feature description"
   ```

6. **推送到您的 Fork**
   ```bash
   git push origin feature/your-feature-name
   ```

7. **创建 Pull Request**
   - 在 GitHub 上创建 Pull Request
   - 详细描述您的更改
   - 链接相关的 Issues

## 📝 代码规范

### Java 代码风格

- 使用 4 个空格缩进
- 类名使用 PascalCase
- 方法名和变量名使用 camelCase
- 常量使用 UPPER_SNAKE_CASE
- 添加适当的 Javadoc 注释

### 提交信息规范

使用 [Conventional Commits](https://www.conventionalcommits.org/) 规范：

- `feat:` 新功能
- `fix:` 修复 bug
- `docs:` 文档更新
- `style:` 代码格式化
- `refactor:` 代码重构
- `test:` 添加测试
- `chore:` 构建过程或辅助工具的变动

示例：
```
feat: add user authentication endpoint
fix: resolve null pointer exception in info controller
docs: update API documentation
```

## 🧪 测试

在提交 Pull Request 之前，请确保：

1. **运行所有测试**
   ```bash
   mvn test
   ```

2. **检查代码编译**
   ```bash
   mvn clean compile
   ```

3. **验证应用启动**
   ```bash
   mvn spring-boot:run
   ```

## 📋 Pull Request 检查清单

在提交 Pull Request 之前，请确认：

- [ ] 代码遵循项目的编码规范
- [ ] 添加了必要的测试
- [ ] 所有测试都通过
- [ ] 更新了相关文档
- [ ] 提交信息遵循规范
- [ ] 没有引入不必要的依赖

## 🎯 开发环境设置

1. **环境要求**
   - Java 8+
   - Maven 3.6+
   - Git

2. **IDE 推荐**
   - IntelliJ IDEA
   - Eclipse
   - VS Code with Java Extension Pack

3. **本地开发**
   ```bash
   # 克隆项目
   git clone https://github.com/TanChengBin/jenkins-ci-demo.git
   cd jenkins-ci-demo
   
   # 编译项目
   mvn clean compile
   
   # 运行应用
   mvn spring-boot:run
   ```

## 📞 联系方式

如果您有任何问题或需要帮助，请：

- 创建 [Issue](https://github.com/TanChengBin/jenkins-ci-demo/issues)
- 在 Pull Request 中留言
- 查看现有的 [Discussions](https://github.com/TanChengBin/jenkins-ci-demo/discussions)

## 🙏 致谢

感谢所有为这个项目做出贡献的开发者！

---

再次感谢您的贡献！🎉