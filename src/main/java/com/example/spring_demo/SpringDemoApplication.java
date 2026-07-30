package com.example.spring_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SpringDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringDemoApplication.class, args);
	}

	@GetMapping("/")
	public String index() {
		return """
			<!DOCTYPE html>
			<html lang="vi">
			<head>
				<meta charset="UTF-8">
				<meta name="viewport" content="width=device-width, initial-scale=1.0">
				<title>Enterprise Java Spring Boot Banking API (MySQL)</title>
				<style>
					body {
						font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
						background: linear-gradient(135deg, #0f172a 0%, #064e3b 100%);
						color: #f8fafc;
						min-height: 100vh;
						display: flex;
						align-items: center;
						justify-content: center;
						margin: 0;
					}
					.card {
						background: rgba(6, 78, 59, 0.75);
						backdrop-filter: blur(16px);
						border: 1px solid rgba(255, 255, 255, 0.12);
						border-radius: 20px;
						padding: 40px;
						max-width: 600px;
						text-align: center;
						box-shadow: 0 25px 50px -12px rgba(0, 0, 0, 0.5);
					}
					.badge {
						background: #10b981;
						color: #ffffff;
						font-weight: bold;
						padding: 6px 16px;
						border-radius: 20px;
						font-size: 14px;
						display: inline-block;
						margin-bottom: 20px;
					}
					h1 { font-size: 26px; margin-bottom: 12px; }
					p { color: #cbd5e1; font-size: 15px; line-height: 1.6; }
					.btn-group {
						display: flex;
						gap: 12px;
						justify-content: center;
						margin-top: 24px;
						flex-wrap: wrap;
					}
					.btn {
						padding: 10px 20px;
						border-radius: 10px;
						font-weight: 600;
						font-size: 14px;
						text-decoration: none;
						transition: transform 0.2s;
					}
					.btn-primary { background: #10b981; color: white; }
					.btn-secondary { background: rgba(255, 255, 255, 0.1); color: #f8fafc; border: 1px solid rgba(255, 255, 255, 0.2); }
					.btn:hover { transform: translateY(-2px); }
					.tech-stack {
						display: flex;
						gap: 8px;
						justify-content: center;
						margin-top: 20px;
						font-size: 13px;
						color: #94a3b8;
					}
					.tech-tag {
						background: rgba(255, 255, 255, 0.08);
						padding: 4px 10px;
						border-radius: 6px;
					}
				</style>
			</head>
			<body>
				<div class="card">
					<div class="badge">🍃 Java Spring Boot 3 Enterprise API</div>
					<h1>Spring Boot + MySQL API đang hoạt động! ⚡</h1>
					<p>Hệ thống Backend Ngân hàng số chuẩn Clean Architecture (Controller -> Service -> Repository -> JPA MySQL).</p>
					
					<div class="tech-stack">
						<span class="tech-tag">Java 17 LTS</span>
						<span class="tech-tag">Spring Data JPA</span>
						<span class="tech-tag">MySQL Server</span>
						<span class="tech-tag">Jackson JSON</span>
					</div>

					<div class="btn-group">
						<a href="/api/accounts" class="btn btn-primary">📋 Danh sách Tài khoản (/api/accounts)</a>
					</div>
				</div>
			</body>
			</html>
			""";
	}
}
