# 🏥 智慧医疗管理系统 (Medical Management System)

基于 **Spring Boot 3 + JPA + H2** 的全栈医疗管理系统，包含预约挂号、处方管理、后台配药、药品库存管理等核心功能。

---

## 📋 技术栈

| 层级 | 技术 |
|------|------|
| 后端 | Spring Boot 3.2.5, Spring Data JPA, Spring Web |
| 数据库 | H2 (内存数据库，开发演示用) |
| 前端 | 原生 HTML5 + CSS3 + JavaScript (Fetch API) |
| 构建工具 | Maven |
| JDK | Java 21 |

---

## 🚀 快速启动

### 1. 编译运行

```bash
# 进入项目目录
cd medical-system

# 编译并运行
mvn spring-boot:run
```

### 2. 访问系统

- **主页面**: http://localhost:8080
- **H2 控制台**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:medicaldb`
  - 用户名: `sa`
  - 密码: (留空)

---

## 👤 演示账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 患者 | `patient01` | `123456` |
| 医生 | `doctor01` | `123456` |
| 药师 | `pharmacist01` | `123456` |
| 管理员 | `admin` | `123456` |

---

## 📁 项目结构

```
medical-system/
├── pom.xml                          # Maven 配置
├── src/
│   └── main/
│       ├── java/com/medical/
│       │   ├── MedicalSystemApplication.java    # 启动类
│       │   ├── config/
│       │   │   ├── WebConfig.java               # CORS 配置
│       │   │   └── DataInitializer.java         # 初始化数据
│       │   ├── entity/                          # 实体类
│       │   │   ├── User.java
│       │   │   ├── UserRole.java
│       │   │   ├── Medicine.java
│       │   │   ├── Appointment.java
│       │   │   ├── AppointmentStatus.java
│       │   │   ├── Prescription.java
│       │   │   ├── PrescriptionStatus.java
│       │   │   ├── PrescriptionItem.java
│       │   │   └── Schedule.java
│       │   ├── repository/                      # 数据访问层
│       │   │   ├── UserRepository.java
│       │   │   ├── MedicineRepository.java
│       │   │   ├── AppointmentRepository.java
│       │   │   ├── PrescriptionRepository.java
│       │   │   ├── PrescriptionItemRepository.java
│       │   │   └── ScheduleRepository.java
│       │   ├── service/                         # 业务逻辑层
│       │   │   ├── UserService.java
│       │   │   ├── MedicineService.java
│       │   │   ├── AppointmentService.java
│       │   │   ├── PrescriptionService.java
│       │   │   └── ScheduleService.java
│       │   └── controller/                      # REST API 控制器
│       │       ├── AuthController.java
│       │       ├── UserController.java
│       │       ├── MedicineController.java
│       │       ├── AppointmentController.java
│       │       ├── PrescriptionController.java
│       │       ├── ScheduleController.java
│       │       └── DashboardController.java
│       └── resources/
│           ├── application.yml                  # 应用配置
│           └── static/
│               └── index.html                   # 前端页面
```

---

## 🔌 REST API 接口

### 认证
| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/auth/login` | 用户登录 |

### 用户管理
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/users` | 获取所有用户 |
| GET | `/api/users/{id}` | 根据ID获取用户 |
| GET | `/api/users/role/{role}` | 按角色获取用户 |
| GET | `/api/users/doctors` | 获取所有医生 |
| GET | `/api/users/patients` | 获取所有患者 |
| POST | `/api/users` | 创建用户 |
| PUT | `/api/users/{id}` | 更新用户 |
| DELETE | `/api/users/{id}` | 删除用户 |

### 预约管理
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/appointments` | 获取所有预约 |
| GET | `/api/appointments/{id}` | 根据ID获取预约 |
| GET | `/api/appointments/patient/{patientId}` | 患者的预约 |
| GET | `/api/appointments/doctor/{doctorId}` | 医生的预约 |
| POST | `/api/appointments` | 创建预约 |
| PUT | `/api/appointments/{id}/confirm` | 确认预约 |
| PUT | `/api/appointments/{id}/complete` | 完成预约 |
| PUT | `/api/appointments/{id}/cancel` | 取消预约 |
| DELETE | `/api/appointments/{id}` | 删除预约 |

### 处方管理
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/prescriptions` | 获取所有处方 |
| GET | `/api/prescriptions/{id}` | 根据ID获取处方 |
| GET | `/api/prescriptions/patient/{patientId}` | 患者的处方 |
| GET | `/api/prescriptions/status/{status}` | 按状态获取处方 |
| POST | `/api/prescriptions` | 创建处方 |
| PUT | `/api/prescriptions/{id}/dispense` | 配药 |
| DELETE | `/api/prescriptions/{id}` | 删除处方 |

### 药品管理
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/medicines` | 获取所有药品 |
| GET | `/api/medicines/{id}` | 根据ID获取药品 |
| GET | `/api/medicines/low-stock` | 库存预警 |
| POST | `/api/medicines` | 创建药品 |
| PUT | `/api/medicines/{id}` | 更新药品 |
| PUT | `/api/medicines/{id}/restock` | 药品入库 |
| DELETE | `/api/medicines/{id}` | 删除药品 |

### 排班管理
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/schedules` | 获取所有排班 |
| GET | `/api/schedules/doctor/{doctorId}` | 医生排班 |
| POST | `/api/schedules` | 创建排班 |
| PUT | `/api/schedules/{id}` | 更新排班 |
| DELETE | `/api/schedules/{id}` | 删除排班 |

### 仪表盘
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/dashboard/stats` | 统计数据 |
| GET | `/api/dashboard/today` | 今日概览 |

---

## ✨ 功能特性

- **4种角色**: 患者、医生、药师、管理员
- **预约挂号**: 按科室筛选医生，选择日期和时间段
- **预约管理**: 确认/完成/取消预约，状态流转
- **处方管理**: 医生开具处方，药师配药，自动扣减库存
- **药品库存**: 库存预警、入库管理、分类查询
- **排班管理**: 医生排班设置
- **数据初始化**: 启动时自动加载演示数据

---

## 📝 注意事项

1. 本项目使用 **H2 内存数据库**，重启后数据会丢失，仅用于演示
2. 生产环境建议替换为 MySQL/PostgreSQL 等持久化数据库
3. 密码以明文存储，生产环境需使用加密方案（如 BCrypt）
4. 当前未实现 JWT/Session 认证，登录状态保存在前端
