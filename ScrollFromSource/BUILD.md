# 编译说明

## 环境要求

- JDK 21 或更高版本
- Gradle 8.13

## 编译步骤

### 使用 Gradle Wrapper（推荐）

```bash
# Windows
gradlew.bat clean buildPlugin --gradle-user-home=D:/gradle-cache

# Linux/Mac
./gradlew clean buildPlugin --gradle-user-home=/path/to/gradle-cache
```

### 使用系统 Gradle

```bash
# Windows
D:\gradle-cache\wrapper\dists\gradle-8.13-bin\*\gradle-8.13\bin\gradle.bat clean buildPlugin --gradle-user-home=D:/gradle-cache

# Linux/Mac
/path/to/gradle/bin/gradle clean buildPlugin --gradle-user-home=/path/to/gradle-cache
```

## 输出文件

编译成功后，插件包位于：
```
build/distributions/ScrollFromSource-1.1.4.zip
```

## 安装插件

1. 打开 IntelliJ IDEA / GoLand / 其他 JetBrains IDE
2. 进入 `Settings` -> `Plugins`
3. 点击齿轮图标 -> `Install Plugin from Disk...`
4. 选择 `ScrollFromSource-1.1.4.zip` 文件
5. 重启 IDE

## 兼容性

- IntelliJ IDEA 2024.3.x
- GoLand 2024.3.x
- 其他基于 IntelliJ 平台的 IDE（构建版本 243.0 - 253.*）