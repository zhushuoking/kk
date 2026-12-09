# kk

-----

一份 Java 的学习代码碎片

## 项目简介

记录 Java 基础知识点的学习过程，代码按学习进度整理成包，每个包对应一个专题。
test 系列是课堂示例，practice 系列是课后练习。

## 目录结构

| 包 | 内容 | 备注 |
|---|---|---|
| `file` | File 类的基本操作 | 遍历、创建、删除等 |
| `io` | IO 流基础 | 字节流读写、文件拷贝、异常处理、字符输出流 |
| `io_02` | 缓冲流 | 字节缓冲流拷贝文件等 |
| `io_03` | 转换流 | 字节流和字符流转换的桥梁（刚开始学） |
| `io_zip` | 压缩/解压流 | ZipInputStream 解压压缩包、压缩文件 |
| `io_practice` | IO 综合案例 | 网络爬虫 + 正则表达式生成假数据等 |
| `commons_io` | 第三方工具库 | commons-io 和 hutool 的基本使用 |
| `exception` | 异常处理 | 自定义异常 AgeOutBoundsException、NameFormatException 等 |
| `thread` | 多线程基础 | 三种实现方式（Thread / Runnable / Callable）、常用接口，笔记见 [线程的常用接口.md](src/thread/线程的常用接口.md) |
| `thread02` | 同步和锁 | 线程安全问题的产生与解决 |
| `thread03_producer_consumer` | 生产者消费者模式 | 等待唤醒机制（Desk / cook / foodie） |
| `method_reference_01` | 方法引用 | 方法引用的各种形式与练习 |

## 环境

- JDK：OpenJDK 27（JDK 8 及以上即可运行大部分示例）
- IDE：IntelliJ IDEA
- 第三方依赖：`lib/` 目录下 commons-io-2.22.0、hutool-core / hutool-http 5.8.47
- 运行方式：直接运行包含 main 方法的类，用到工具库的示例需把 `lib` 加入 classpath

## 学习日志

- **26.11.13** 学习 io
- **26.11.20 ~ 11.25** 字节流读写、文件拷贝练习
- **26.11.27 ~ 11.28** io_02 缓冲流完结，开始学习转换流
- **26.12.02** 多线程开始：三种实现方式（继承 Thread / 实现 Runnable / 实现 Callable）
- **26.12.08** 同步和锁、生产者消费者模式
