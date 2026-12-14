# kk · Java 学习代码库

从 Java 基础语法到多线程、网络编程的学习练习记录。代码按专题分包，每个包对应一个知识点，`test` 系列是跟随示例，`practice` 系列是课后练习。

当前共 **88 个源文件**、**16 个专题包**。

---

## 目录结构

按学习顺序排列：

| 包 | 主题 | 内容 |
|---|---|---|
| `异常` | 异常处理 | try-catch、throws、自定义异常（`AgeOutBoundsException`、`NameFormatException`） |
| `学习_方法引用01` | 方法引用 & Stream | 静态方法引用、实例方法引用、构造器引用、数组构造引用 |
| `file` | File 类 | 路径构造、创建删除、`listFiles()` 递归遍历、统计文件夹 |
| `io` | 字节流 & 字符流 | `FileInputStream` / `FileOutputStream`、`FileReader` / `FileWriter`、文件拷贝、IO 异常处理 |
| `io_02` | 缓冲流 | `BufferedInputStream` / `BufferedOutputStream`、`BufferedReader` / `BufferedWriter` |
| `io_03` | 转换流 | `InputStreamReader` / `OutputStreamWriter`，字节流与字符流之间的桥梁、编码问题 |
| `io_zip` | 压缩流 | `ZipInputStream` 解压、`ZipOutputStream` 压缩 |
| `io综合练习` | IO 综合案例 | 网络爬虫 + 正则表达式批量生成假数据 |
| `commons_io` | 第三方工具库 | `commons-io`、`hutool` 的基本使用 |
| `多线程` | 多线程基础 | 三种实现方式（`Thread` / `Runnable` / `Callable`）、线程常用方法 |
| `多线程02` | 同步与锁 | 线程安全问题的产生与解决、`synchronized` |
| `多线程03_生产者消费者` | 生产者消费者 | `wait` / `notify` 等待唤醒机制（`Desk` / `cook` / `foodie`） |
| `Thread_practice001` | 多线程练习 | 卖票、抽奖等经典并发场景 |
| `Thread_wait_notifiy` | 等待唤醒练习 | 厨师与食客的协作模型 |
| `线程池001` | 线程池 | `Executors` 工具类、`ThreadPoolExecutor` 七大参数与拒绝策略 |
| `网络编程` | 网络编程 | `InetAddress` 常用方法、UDP 数据报收发 |

---

## 配套笔记

代码里的知识点比较零散，系统整理过的笔记单独放在对应包下：

- [线程的常用接口](src/多线程/线程的常用接口.md) —— `getName` / `setName` / `sleep` / `join` / `setDaemon` 等
- [线程池多大合适](src/线程池001/线程池多大合适.md) —— CPU 密集型与 IO 密集型的线程数估算
- [InetAddress 常用方法](src/网络编程/InetAddress常用方法.md) —— IP 地址对象的获取与解析

---

## 环境与运行

| 项目 | 说明 |
|---|---|
| JDK | OpenJDK 27（部分示例用到了 JDK 25+ 的简化 `main` 写法，即省略 `public`；在 JDK 8 / 11 / 17 下需补回 `public`） |
| IDE | IntelliJ IDEA |
| 第三方依赖 | `lib/` 下的 `commons-io-2.22.0.jar`、`hutool-core-5.8.47.jar`、`hutool-http-5.8.47.jar` |

**运行方式**

- IDEA：直接点 `main` 方法左侧的绿色箭头
- 命令行：

```bash
javac -encoding UTF-8 -cp "lib/*" -d out src/io/test01.java
java -cp "out;lib/*" io.test01
```

> 用了 `commons_io` 包下示例的，必须带 `-cp "lib/*"`，否则会报 `NoClassDefFoundError`。

---

## 学习进度

- [x] Java 基础语法、面向对象
- [x] 集合、泛型、Lambda、Stream、方法引用
- [x] 异常处理、自定义异常
- [x] File 类与递归遍历
- [x] IO 流（字节流 / 字符流 / 缓冲流 / 转换流 / 压缩流）
- [x] 第三方工具库（commons-io、hutool）
- [x] 多线程（三种实现、同步锁、生产者消费者）
- [x] 线程池
- [x] 网络编程（InetAddress、UDP）
- [ ] TCP 编程（`Socket` / `ServerSocket`）
- [ ] MySQL 与 JDBC
- [ ] Maven 工程化
- [ ] Spring Boot

---

## 学习日志

| 日期 | 内容 |
|---|---|
| 26.09.25 | 仓库初始化 |
| 26.11.13 | `file`、`异常`、`学习_方法引用01` 三个专题完结 |
| 26.11.20 ~ 11.25 | IO 字节流读写、文件拷贝练习 |
| 26.11.27 ~ 11.28 | 缓冲流完结，开始学习转换流 |
| 26.11.29 ~ 11.30 | 压缩流、IO 综合练习 |
| 26.12.01 | 引入 commons-io 与 hutool |
| 26.12.02 | 多线程开始：`Thread` / `Runnable` / `Callable` 三种实现方式 |
| 26.12.08 | 同步与锁、生产者消费者模式 |
| 26.12.09 | 多线程练习题（卖票、抽奖）、等待唤醒练习 |
| 26.12.13 | 线程池：`Executors` 与自定义 `ThreadPoolExecutor` |
| 26.12.14 | 网络编程：`InetAddress`、UDP 数据报收发 |

---

## 说明

- 包名与类名保留了学习时的中文命名（如 `多线程02`、`test01`），便于按顺序回顾，未按工程规范重命名。
- 各专题下的 `test0X` 用于演示单个 API，`practice0X` 是独立完成的练习，含个人思路注释。
