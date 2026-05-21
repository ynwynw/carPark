## 本项目完整源码是收费的  接毕业设计和论文

### 作者微信：grapro666 QQ：3642795578 (支持部署调试、支持代做毕设)

### 接javaweb、python、小程序、H5、APP、各种管理系统、单片机、嵌入式等开发

### 选题+开题报告+任务书+中期报告+程序定制+安装调试+论文+答辩ppt

**博客地址：
[https://blog.csdn.net/2303_76227485/article/details/160967696](https://blog.csdn.net/2303_76227485/article/details/160967696)**

**视频演示：
[https://www.bilibili.com/video/BV1APRWBgEMo/](https://www.bilibili.com/video/BV1APRWBgEMo/)**

**毕业设计所有选题地址：
[https://github.com/ynwynw/allProject](https://github.com/ynwynw/allProject)**

## 基于SpringBoot+Vue3停车场管理系统带支沙箱支付(源代码+数据库)
**项目编号：273**
## 一、系统介绍
本项目前后端分离，分为用户、停车场管理员、管理员3种角色。
### 1、用户：
查看停车场实时状态、车辆入场出场、缴费、区域查询、车位查询、车辆管理、余额充值(支付宝沙箱可选)、通知查看、个人信息、密码修改
### 2、停车场管理员：
- 首页：查看停车场实时状态
- 数据统计：查看停车场实时数据
- 区域管理、车位管理、车辆查询、停车记录(提醒)、缴费管理，
### 3、管理员：
- 首页：查看停车场实时状态
- 数据统计：查看停车场实时数据
- 地图概览：查看停车场地点
- 管理员管理、用户管理、停车场管理、区域管理、车位管理、车辆管理、停车记录(提醒)、缴费管理、公告管理、数据分析、地图服务、邮箱通知，
### 4、亮点：
- 加入支付宝沙箱支付，支持二维码一键扫码完成支付，页面美观！
- 加入车牌图片识别，更符合实际场景！
- 后台首页大屏使用echarts图表统计，更直观的看出系统的运行数据。
- 邮箱通知服务发送邮箱提醒！，缴费不再忘记！
- 实现停车场的智能化管理，提升管理效率，优化用户体验，有效缓解停车难问题，具有较高的实用性和市场价值。

## 二、所用技术
后端技术栈：
- Springboot3
- Mybatis
- Jwt
- Mysql
- Maven 
- SMTP邮箱服务
- 高德API
- 百度车牌识别API
- 支付宝沙箱
前端技术栈：
- Vue3
- Vue-router
- axios
- Element-Plus
- echarts

## 三、环境介绍
基础环境 :IDEA/eclipse, JDK17或以上, Mysql5.7及以上, Maven3.6, node22, navicat, QQ邮箱SMTP服务授权秘钥，高德API秘钥, 百度车牌识别api, ngrok账号, ngrok软件，支付宝沙箱账号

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
![contents](./picture/picture13.png)
![contents](./picture/picture14.png)
![contents](./picture/picture15.png)
![contents](./picture/picture16.png)
![contents](./picture/picture17.png)
![contents](./picture/picture18.png)
### 2、停车场管理员：
![contents](./picture/picture19.png)
![contents](./picture/picture20.png)
![contents](./picture/picture21.png)
![contents](./picture/picture22.png)
![contents](./picture/picture23.png)
![contents](./picture/picture24.png)
![contents](./picture/picture25.png)
![contents](./picture/picture26.png)
### 3、管理员：
![contents](./picture/picture27.png)
![contents](./picture/picture28.png)
![contents](./picture/picture29.png)
![contents](./picture/picture30.png)
![contents](./picture/picture31.png)
![contents](./picture/picture32.png)
![contents](./picture/picture33.png)
![contents](./picture/picture34.png)
![contents](./picture/picture35.png)
![contents](./picture/picture36.png)
![contents](./picture/picture37.png)
![contents](./picture/picture38.png)
![contents](./picture/picture39.png)
![contents](./picture/picture40.png)
![contents](./picture/picture41.png)
![contents](./picture/picture42.png)
![contents](./picture/picture43.png)

## 五、浏览地址
前台地址：http://localhost:5173

- 用户账号密码：aaa/123456

- 停车场管理员账号密码：zhangqiang/123456

- 管理员账号密码：admin/123456

## 六、部署教程
1. 使用Navicat或者其它工具，在mysql中创建对应名称的数据库，并执行项目的sql文件

2. 使用IDEA/Eclipse导入car_springboot项目，若为maven项目请选择maven，等待依赖下载完成

3. 先启动ngrok, 在命令行执行ngrok http http://localhost:8080, 获取ngrok地址内网穿透的地址，支付宝沙箱配置的异步通知地址需要用到

4. 修改application.yml里面的数据库配置、邮件服务器配置、支付宝沙箱配置和百度AI配置src/main/java/com/example/SpringbootApplication.java启动后端项目 

5. vscode或idea打开vue项目

6. 在编译器中打开terminal，执行npm install 依赖下载完成后执行 npm run dev,执行成功后会显示访问地址
