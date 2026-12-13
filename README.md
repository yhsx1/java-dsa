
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
│               ├── ComplexityDemo.java
│               ├── ComplexityAnalysis.java
│               ├── ComplexityCases.java
│               ├── SpaceComplexityDemo.java
│               └── AlertStatistics.java
├── .gitignore
└── README.md
```

源码按需在 `src/com/learning/` 下建立以下软件包：

| 软件包 | 用途 |
|---|---|
| algorithm | 算法原理与算法实现 |
| datastructure | 数据结构手写实现 |
| leetcode | LeetCode 题目实现 |
| javacore | Java 核心知识实验 |

编译产物统一存放在 `out/` 等构建输出目录，不纳入 Git 版本管理。

## 4. 源码导航

### A01：时间复杂度与空间复杂度

| 单元 | 实验源码 | 主要内容 |
|---|---|---|
| A01-S01 | [ComplexityDemo.java](src/com/learning/algorithm/ComplexityDemo.java) | 基本操作计数与渐进复杂度 |
| A01-S02 | [ComplexityAnalysis.java](src/com/learning/algorithm/ComplexityAnalysis.java) | 顺序、三角形、对数及线性对数复杂度 |
| A01-S03 | [ComplexityCases.java](src/com/learning/algorithm/ComplexityCases.java) | 最好、最坏、平均及均摊复杂度 |
| A01-S04 | [SpaceComplexityDemo.java](src/com/learning/algorithm/SpaceComplexityDemo.java) | 辅助空间、原地反转及递归调用栈 |
| A01-S05 | [AlertStatistics.java](src/com/learning/algorithm/AlertStatistics.java) | 告警区间查询、累计数据及时间空间权衡 |

具体任务完成状态与验收结果统一记录在 [progress.md](docs/progress.md)。

## 5. 编译与运行

可以通过 IntelliJ IDEA 直接运行各实验类的 `main` 方法，也可以使用 PowerShell 编译运行。

以 A01 综合实验为例：

```powershell
cd E:\Java\java-dsa

javac -encoding UTF-8 -d out src/com/learning/algorithm/AlertStatistics.java

java -cp out com.learning.algorithm.AlertStatistics
```

其他实验类可替换对应的源文件路径及全限定类名。

## 6. 相关工程

- 历史 Java 学习仓库：https://github.com/yhsx1/java-90-days
- 当前 Java 与数据结构算法仓库：https://github.com/yhsx1/java-dsa
- OpsAgent 综合项目仓库：https://github.com/yhsx1/enterprise-operations-platform

历史学习成果继续保留，不重新执行原 90 天学习计划。

算法学习与 OpsAgent 综合项目独立并行推进，具体路线及完成情况以共享进度文档为准。