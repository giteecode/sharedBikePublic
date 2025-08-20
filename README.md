## 本项目完整源码是收费的  接毕业设计和论文

### 作者微信：grapro666 QQ：3642795578 (支持部署调试、支持代做毕设)

### 接javaweb、python、小程序、H5、APP、各种管理系统、单片机、嵌入式等开发

### 选题+开题报告+任务书+程序定制+安装调试+论文+答辩ppt

**博客地址：
[https://blog.csdn.net/2303_76227485/article/details/150071859](https://blog.csdn.net/2303_76227485/article/details/150071859)**

**视频演示：
[https://www.bilibili.com/video/BV1HotmzoEeh/](https://www.bilibili.com/video/BV1HotmzoEeh/)**

**毕业设计所有选题地址：
[https://github.com/giteecode/allProject](https://github.com/giteecode/allProject)**

## 基于Java+Springboot+html+vue的共享单车系统(源代码+数据库)234
## 一、系统介绍
本项目前后端不分离，分为用户、调度员、运营员、管理员四种角色。
### 1、用户：
- 注册、登录、单车定位、故障上报、违规申诉、申诉记录、骑行记录、骑行时长统计、单车记录、扫码用车、还车
### 2、调度员：
- 调度管理、故障管理、单车使用时长统计、单车区域数量统计
### 3、运营：
- 单车定位、单车管理、调度查询、单车使用时长统计、单车区域数量统计、骑行时长统计、用户管理、单车记录管理
### 4、管理员：
- 单车定位、停车区域可视化、申诉管理、故障管理、单车使用时长统计、单车区域数量统计、用户管理、单车记录管理、停车区域管理、违规管理
## 二、所用技术
后端技术栈：
- Springboot
- mybatisPlus
- Mysql
- Maven

前端技术栈：
- Vue.js
- html
- css
- elementui
- echarts

## 三、环境介绍
基础环境 :IDEA/eclipse, JDK1.8, Mysql5.7及以上, Maven3.6, navicat

所有项目以及源代码本人均调试运行无问题 可支持远程调试运行

## 四、页面截图
### 1、用户：
![contents](./picture/picture1.png)
![contents](./picture/picture2.png)
![contents](./picture/picture3.png)
![contents](./picture/picture4.png)
![contents](./picture/picture5.png)
![contents](./picture/picture6.png)
![contents](./picture/picture7.png)
![contents](./picture/picture8.png)
![contents](./picture/picture9.png)
![contents](./picture/picture10.png)
![contents](./picture/picture11.png)
![contents](./picture/picture12.png)
### 2、调度员：
![contents](./picture/picture13.png)
![contents](./picture/picture14.png)
![contents](./picture/picture15.png)
![contents](./picture/picture16.png)
![contents](./picture/picture17.png)
### 3、运营员：
![contents](./picture/picture18.png)
![contents](./picture/picture19.png)
![contents](./picture/picture20.png)
![contents](./picture/picture21.png)
![contents](./picture/picture22.png)
![contents](./picture/picture23.png)
### 4、管理员：
![contents](./picture/picture24.png)
![contents](./picture/picture25.png)
![contents](./picture/picture26.png)
![contents](./picture/picture27.png)
![contents](./picture/picture28.png)
![contents](./picture/picture29.png)
![contents](./picture/picture30.png)
![contents](./picture/picture31.png)
![contents](./picture/picture32.png)
![contents](./picture/picture33.png)
![contents](./picture/picture34.png)
![contents](./picture/picture35.png)

## 五、浏览地址
访问地址：http://localhost:8181/login.html

用户账号密码：user/123456

调度员账户密码：dd/123456

运营员账户密码：yy/123456

管理员账户密码：jg/123456

## 六、部署教程
1. 使用Navicat或者其它工具，在mysql中创建对应名称的数据库，并执行项目的sql文件

2. 使用IDEA/Eclipse导入shared_bike_springboot项目，若为maven项目请选择maven，等待依赖下载完成

3. 修改application.yml里面的数据库配置,src/main/java/com/southwind/SharedBikeSeparateApplication.java启动后端项目

## 七、创新点
1、调用百度地图API可视化单车位置和骑行路线
