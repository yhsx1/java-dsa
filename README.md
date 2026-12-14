# Java 与数据结构算法实战

使用 Java 21 学习常见数据结构、经典算法与 Java 核心技术，为 Java 后端及 OpsAgent 综合项目建立基础。

两个月左右争取完成常见数据结构与算法第一轮学习、Java 核心知识补充及 LeetCode Hot 100 全部 100 道实际 AC，80 道为弹性保底目标。

算法学习与 OpsAgent 综合项目双线并行，按知识依赖和实际任务完成状态推进，独立掌握优先于题量。

## 1. 学习导航

- [学习总路线](docs/roadmap.md)
- [学习总进度](docs/progress.md)
- [Hot 100 完整题单及复习记录](docs/leetcode.md)

## 2. 开发环境

- 操作系统：Windows
- Java：JDK 21
- IDE：IntelliJ IDEA
- 版本管理：Git、GitHub
- 命令行：PowerShell

## 3. 工程结构

### 3.1 当前已归档目录

```text
java-dsa/
├── docs/
│   ├── roadmap.md
│   ├── progress.md
│   └── leetcode.md
├── src/
│   └── com/
│       └── learning/
│           ├── Main.java
│           └── algorithm/
│               └── complexity/
│                   ├── ComplexityDemo.java
│                   ├── ComplexityAnalysis.java
│                   ├── ComplexityCases.java
│                   ├── SpaceComplexityDemo.java
│                   └── AlertStatistics.java
├── .gitignore
└── README.md
```

后续软件包及源码文件根据实际学习任务逐步建立，不提前创建空目录。

### 3.2 软件包组织规范

采用功能分类与知识专题子包相结合的组织方式。

源码统一位于 `src/com/learning/` 下。

| 软件包 | 用途 | 子包示例 |
|---|---|---|
| algorithm | 算法原理与经典算法实现 | complexity、sorting、binarysearch、dp |
| datastructure | 数据结构手写实现 | array、linkedlist、hashtable、tree |
| leetcode | LeetCode 题目实现 | array、matrix、hash、twopointers |
| javacore | Java 核心知识实验 | oop、generics、collections、concurrency |

软件包使用具有实际含义的全小写英文名称，不使用学习日期或专题编号命名。

例如：

- `com.learning.algorithm.complexity`
- `com.learning.datastructure.array`
- `com.learning.leetcode.matrix`
- `com.learning.javacore.collections`

专题编号及任务完成状态统一由学习管理文档维护。

### 3.3 源码命名规范

数据结构、算法及 Java 核心知识实验使用具有明确含义的类名，遵循 Java 大驼峰命名规范。

例如：

- `ArrayOperations.java`
- `DynamicIntArray.java`
- `QuickSort.java`
- `BinarySearch.java`
- `ArrayListDemo.java`

LeetCode 源码采用 `L题号_英文题名.java` 的形式，题号不足四位时在前面补零。

例如：

- `L0001_TwoSum.java`
- `L0048_RotateImage.java`
- `L0189_RotateArray.java`

同一道题原则上在同一个类中维护不同解法，不重复建立源码文件。

本地源码使用具有唯一性的类名，提交 LeetCode 平台时按照平台要求调整类名及方法签名。

### 3.4 工程管理规范

- 当前工程保持轻量 Java 工程结构。
- 按实际学习需求建立软件包及源码文件。
- 暂不引入 Maven、Gradle 等构建工具。
- 使用各实验类的 `main` 方法开展独立实践及测试。
- 编译产物统一存放在 `out/` 等构建输出目录。
- IDE 本地配置及编译产物不纳入 Git 版本管理。
- 按有效学习成果进行 Git 提交，不要求每日提交。
- 不重复维护源码、测试及学习记录。

## 4. 源码导航

### A01：时间复杂度与空间复杂度

| 单元 | 实验源码 | 主要内容 |
|---|---|---|
| A01-S01 | [ComplexityDemo.java](src/com/learning/algorithm/complexity/ComplexityDemo.java) | 基本操作计数与渐进复杂度 |
| A01-S02 | [ComplexityAnalysis.java](src/com/learning/algorithm/complexity/ComplexityAnalysis.java) | 顺序、三角形、对数及线性对数复杂度 |
| A01-S03 | [ComplexityCases.java](src/com/learning/algorithm/complexity/ComplexityCases.java) | 最好、最坏、平均及均摊复杂度 |
| A01-S04 | [SpaceComplexityDemo.java](src/com/learning/algorithm/complexity/SpaceComplexityDemo.java) | 辅助空间、原地反转及递归调用栈 |
| A01-S05 | [AlertStatistics.java](src/com/learning/algorithm/complexity/AlertStatistics.java) | 告警区间查询、累计数据及时间空间权衡 |

具体任务完成状态与验收结果统一记录在 [progress.md](docs/progress.md)。

## 5. 编译与运行

可以通过 IntelliJ IDEA 直接运行各实验类的 `main` 方法，也可以使用 PowerShell 编译运行。

以 A01 综合实验为例：

```powershell
Set-Location E:\Java\java-dsa

javac -encoding UTF-8 -d out src/com/learning/algorithm/complexity/AlertStatistics.java

java -cp out com.learning.algorithm.complexity.AlertStatistics
```

其他实验类可替换对应的源文件路径及全限定类名。

编译输出目录不纳入 Git 版本管理。

## 6. 相关工程

- 历史 Java 学习仓库：https://github.com/yhsx1/java-90-days
- 当前 Java 与数据结构算法仓库：https://github.com/yhsx1/java-dsa
- OpsAgent 综合项目仓库：https://github.com/yhsx1/enterprise-operations-platform

历史学习成果继续保留，不重新执行原 90 天学习计划。

算法学习与 OpsAgent 综合项目独立并行推进，具体路线及完成情况以共享进度文档为准。