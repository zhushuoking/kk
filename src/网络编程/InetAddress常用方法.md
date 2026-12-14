# InetAddress 的常用方法

InetAddress 类表示 IP 地址，没有公共构造方法，只能通过静态方法获取对象。

## 常用静态方法（获取对象）：

**static InetAddress getLocalHost()** 获取本机的 InetAddress 对象  
**static InetAddress getByName(String host)** 获取指定主机的 InetAddress 对象（参数可以是机器名、IP 地址或域名）  
**static InetAddress[] getAllByName(String host)** 获取指定主机的所有 InetAddress 对象（一个域名可能对应多个 IP）  
**static InetAddress getLoopbackAddress()** 获取回环地址对象（127.0.0.1）  

```java
InetAddress address = InetAddress.getByName("www.baidu.com");
System.out.println(address); // www.baidu.com/110.242.68.66
```

## 常用实例方法（获取信息）：

**String getHostName()** 获取主机名  
**String getHostAddress()** 获取 IP 地址的字符串形式  
**byte[] getAddress()** 返回原始 IP 地址的字节数组  
**boolean isReachable(int timeout)** 测试指定时间内该地址是否可达  
**boolean isLoopbackAddress()** 判断该地址是否为回环地址  

```java
InetAddress local = InetAddress.getLocalHost();
System.out.println(local.getHostName());    // 本机的机器名
System.out.println(local.getHostAddress()); // 本机的 IP 地址

InetAddress address = InetAddress.getByName("www.baidu.com");
System.out.println(address.getHostName());    // www.baidu.com
System.out.println(address.getHostAddress()); // 110.242.68.66
System.out.println(address.isReachable(3000)); // 3 秒内是否可达
```

## 注意事项：

- 方法会抛出 `UnknownHostException` 异常，调用时需要 try-catch 或在方法上声明
- `getByName()` 传入域名时需要解析 DNS，域名不存在时会抛出 `UnknownHostException`
- 一个域名可能对应多个 IP 时，用 `getAllByName()` 可以获取全部
- `isReachable()` 底层依赖系统的 ping，部分环境下可能被防火墙拦截，返回 false 不代表主机一定不可达
