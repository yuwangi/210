# 登录系统 (Login System)

## 🛠 技术栈
- **Frontend**: Vue 3 + Vite + WindiCSS
- **Backend**: Spring Boot 3 + Spring Security + JPA + JWT
- **Database**: MySQL 8.0

## 🚀 启动指南 (How to Run)
1. 确保 Docker Desktop 已启动。
2. 在根目录执行：
   ```bash
   docker compose up --build
   ```
3. 等待容器启动完成...

## 🔗 服务地址 (Services)
- **前端页面**: http://localhost:3000
- **后端接口**: http://localhost:8080/api/auth
- **数据库**: localhost:3307 (user: root / pass: root)

## 🧪 测试账号
- **Admin**: `admin` / `123456`

## 📦 项目结构
- `backend/`: Java Spring Boot 后端源码
- `frontend/`: Vue 3 前端源码
- `docker-compose.yml`: 容器编排文件