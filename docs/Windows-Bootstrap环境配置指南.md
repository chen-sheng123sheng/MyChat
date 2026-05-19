# Windows Boost环境配置指南

## 前置条件

在安装Boost之前，需要准备好以下工具：

### 1. Git（已安装 ✓）

```powershell
git --version
# 输出: git version 2.x.x.windows.1
```

### 2. CMake（需要安装）

CMake是跨平台构建工具，用于配置Boost编译。

下载地址：https://cmake.org/download/
- 选择 Windows x64 Installer
- 下载 `cmake-3.28.x-windows-x86_64.msi`

安装时勾选：**Add CMake to system PATH for all users**

### 3. Microsoft Visual Studio（需要安装）

C++编译器，Boost需要MSVC来编译。

下载地址：https://visualstudio.microsoft.com/downloads/

**安装步骤**：
1. 下载 Visual Studio Community 2022（免费）
2. 运行安装程序
3. 选择 **"使用C++的桌面开发"** 工作负载
4. 确保选中以下组件：
   - MSVC v143 - VS 2022 C++ x64/x86 生成工具
   - Windows 11 SDK（或Windows 10 SDK）
   - CMake工具

![Visual Studio安装选项](https://learn.microsoft.com/zh-cn/cpp/build/media/cmake-vs-2022-install.png)

### 4. vcpkg（推荐，用于管理Boost）

vcpkg是微软的C++包管理器，可以自动下载和编译Boost。

---

## 安装步骤

### 步骤1：安装Visual Studio 2022

1. 访问 https://visualstudio.microsoft.com/downloads/
2. 下载 **Visual Studio Community 2022**（免费）
3. 运行安装程序
4. 选择 **"使用C++的桌面开发"** 工作负载
5. 点击安装，等待完成（需要15-30分钟）

### 步骤2：安装CMake

1. 访问 https://cmake.org/download/
2. 下载最新版本的 Windows x64 Installer（.msi）
3. 运行安装程序
4. **重要**：勾选 **"Add CMake to system PATH for all users"**
5. 完成安装

### 步骤3：安装vcpkg

打开 **PowerShell**（以管理员身份），执行以下命令：

```powershell
# 1. 克隆vcpkg仓库
cd D:\StudyDemo\IMStudy
git clone https://github.com/Microsoft/vcpkg.git

# 2. 进入vcpkg目录
cd vcpkg

# 3. 运行引导脚本（编译vcpkg）
.\bootstrap-vcpkg.bat

# 4. 将vcpkg集成到全局（可选，方便使用）
.\vcpkg integrate install
```

**注意**：步骤3可能需要5-10分钟，请耐心等待。

### 步骤4：安装Boost及相关库

```powershell
# 进入vcpkg目录
cd D:\StudyDemo\IMStudy\vcpkg

# 安装Boost核心库（推荐版本）
.\vcpkg install boost-asio:x64-windows boost-beast:x64-windows boost-system:x64-windows boost-thread:x64-windows

# 安装其他常用库
.\vcpkg install nlohmann-json:x64-windows

# 一次性安装所有需要的库
.\vcpkg install boost-asio:x64-windows boost-beast:x64-windows boost-system:x64-windows boost-thread:x64-windows nlohmann-json:x64-windows openssl:x64-windows
```

**注意**：Boost编译需要15-30分钟，首次安装请耐心等待。

### 步骤5：验证安装

```powershell
# 1. 检查Boost版本
cd D:\StudyDemo\IMStudy\vcpkg
.\vcpkg list | findstr boost

# 2. 测试CMake
cmake --version

# 3. 测试MSVC编译器
cl.exe
```

---

## 创建第一个Boost项目

### 项目结构

```
MyChat/
└── Server/
    ├── CMakeLists.txt
    ├── src/
    │   └── main.cpp
    └── build/
```

### 创建CMakeLists.txt

在 `MyChat/Server/` 目录下创建 `CMakeLists.txt`：

```cmake
cmake_minimum_required(VERSION 3.15)
project(MyChatServer VERSION 1.0.0 LANGUAGES CXX)

# 设置C++标准
set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# vcpkg工具链文件
set(CMAKE_TOOLCHAIN_FILE "D:/StudyDemo/IMStudy/vcpkg/scripts/buildsystems/vcpkg.cmake")

# 查找Boost组件
find_package(Boost REQUIRED COMPONENTS system thread)

# 查找OpenSSL
find_package(OpenSSL REQUIRED)

# 查找nlohmann_json
find_package(nlohmann_json REQUIRED)

# 创建可执行文件
add_executable(mychat_server
    src/main.cpp
)

# 链接库
target_link_libraries(mychat_server PRIVATE
    Boost::system
    Boost::thread
    OpenSSL::SSL
    OpenSSL::Crypto
    nlohmann_json::nlohmann_json
)
```

### 创建测试代码

创建 `MyChat/Server/src/main.cpp`：

```cpp
#include <iostream>
#include <boost/asio.hpp>
#include <boost/beast.hpp>
#include <nlohmann/json.hpp>

using namespace std;
using namespace boost::asio;
using namespace boost::beast;

// JSON别名
using json = nlohmann::json;

int main() {
    cout << "========================================" << endl;
    cout << "  MyChat Server - Boost环境测试成功!" << endl;
    cout << "========================================" << endl;

    // 测试Boost.Asio
    try {
        io_context io;
        cout << "[✓] Boost.Asio 测试通过" << endl;

        // 创建一个简单的计时器
        steady_timer timer(io);
        timer.expires_after(chrono::milliseconds(100));
        timer.wait();
        cout << "[✓] 异步计时器 测试通过" << endl;
    } catch (const exception& e) {
        cerr << "[✗] Boost.Asio 错误: " << e.what() << endl;
        return 1;
    }

    // 测试JSON
    try {
        json test = {
            {"message", "Hello Boost!"},
            {"status", 200}
        };
        cout << "[✓] nlohmann_json 测试通过" << endl;
        cout << "    JSON输出: " << test.dump() << endl;
    } catch (const exception& e) {
        cerr << "[✗] JSON 错误: " << e.what() << endl;
        return 1;
    }

    cout << endl;
    cout << "========================================" << endl;
    cout << "  所有组件测试通过! 环境配置成功!" << endl;
    cout << "========================================" << endl;

    return 0;
}
```

### 编译项目

```powershell
# 1. 进入Server目录
cd D:\StudyDemo\IMStudy\MyChat\Server

# 2. 创建build目录
mkdir build
cd build

# 3. 运行CMake配置
cmake .. -G "Visual Studio 17 2022" -A x64

# 4. 编译
cmake --build . --config Release

# 5. 运行测试
.\Release\mychat_server.exe
```

**注意**：
- 首次编译需要下载和编译vcpkg中的库，可能需要10-20分钟
- 后续编译会快很多

---

## 常见问题

### Q1: vcpkg安装失败怎么办？

**解决方案**：
```powershell
# 清理缓存并重新安装
cd D:\StudyDemo\IMStudy\vcpkg
.\vcpkg remove --outdated
.\vcpkg upgrade
```

### Q2: CMake找不到Visual Studio？

**解决方案**：
```powershell
# 以管理员身份打开 "x64 Native Tools Command Prompt for VS 2022"
# 然后运行CMake命令
```

### Q3: 编译Boost太慢？

**解决方案**：
- 首次编译需要15-30分钟，属于正常情况
- 后续编译会使用缓存，速度会快很多
- 可以只安装必需的Boost组件：
  ```powershell
  .\vcpkg install boost-asio:x64-windows
  ```

### Q4: 如何更新Boost版本？

```powershell
cd D:\StudyDemo\IMStudy\vcpkg
git pull  # 更新vcpkg
.\vcpkg upgrade
```

### Q5: vcpkg占用太多磁盘空间？

```powershell
# 删除旧的boost编译缓存
cd D:\StudyDemo\IMStudy\vcpkg
.\vcpkg clean buildtrees
.\vcpkg clean downloads
```

---

## 下一步

环境配置完成后，你将能够：

1. ✅ 编译C++项目
2. ✅ 使用Boost.Asio编写高性能网络应用
3. ✅ 使用Boost.Beast开发HTTP服务
4. ✅ 连接到MySQL和Redis数据库
5. ✅ 实现IM服务器的核心功能

---

## 快速参考

### 常用vcpkg命令

```powershell
# 安装库
.\vcpkg install <library>:x64-windows

# 列出已安装的库
.\vcpkg list

# 搜索库
.\vcpkg search <keyword>

# 移除库
.\vcpkg remove <library>

# 更新vcpkg
git pull
.\vcpkg upgrade
```

### Visual Studio快速启动

1. 打开Visual Studio 2022
2. 选择 **"打开本地文件夹"**
3. 选择 `D:\StudyDemo\IMStudy\MyChat\Server\build`
4. CMake会自动配置项目

### 推荐的Visual Studio扩展

- **CMake Tools**：更好的CMake支持
- **C++ Extensions**：语法高亮和智能提示
