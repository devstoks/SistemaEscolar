<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Sistema de Alunos</title>
    
    <!-- Google Fonts -->
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com">
    <link href="https://fonts.googleapis.com/css2?family=Inter:opsz,wght@14..32,300;14..32,400;14..32,500;14..32,600;14..32,700;14..32,800&display=swap" rel="stylesheet">
    
    <!-- Font Awesome para ícones -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
    
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Inter', sans-serif;
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 20px;
            background: #0a0f1e;
            position: relative;
            overflow: hidden;
        }
        
        /* Fundo com gradiente animado */
        body::before {
            content: '';
            position: fixed;
            inset: 0;
            background: 
                radial-gradient(ellipse at 20% 50%, rgba(37, 99, 235, .08) 0%, transparent 60%),
                radial-gradient(ellipse at 80% 50%, rgba(96, 165, 250, .06) 0%, transparent 60%),
                radial-gradient(ellipse at 50% 100%, rgba(59, 130, 246, .04) 0%, transparent 50%);
            z-index: 0;
        }
        
        /* Grid de fundo sutil */
        body::after {
            content: '';
            position: fixed;
            inset: 0;
            background-image: 
                linear-gradient(rgba(255, 255, 255, .02) 1px, transparent 1px),
                linear-gradient(90deg, rgba(255, 255, 255, .02) 1px, transparent 1px);
            background-size: 60px 60px;
            z-index: 0;
        }
        
        .login-container {
            width: 100%;
            max-width: 440px;
            position: relative;
            z-index: 1;
            animation: slideUp .6s cubic-bezier(0.16, 1, 0.3, 1);
        }
        
        @keyframes slideUp {
            from {
                opacity: 0;
                transform: translateY(30px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }
        
        .login-card {
            background: rgba(17, 24, 39, .8);
            backdrop-filter: blur(24px);
            -webkit-backdrop-filter: blur(24px);
            border: 1px solid rgba(51, 65, 85, .25);
            border-radius: 28px;
            padding: 48px 40px;
            box-shadow: 
                0 25px 60px rgba(0, 0, 0, .5),
                inset 0 1px 0 rgba(255, 255, 255, .04);
            transition: border-color .3s ease;
        }
        
        .login-card:hover {
            border-color: rgba(59, 130, 246, .2);
        }
        
        /* Badge decorativo */
        .badge {
            display: inline-block;
            padding: 6px 16px;
            background: rgba(59, 130, 246, .12);
            border: 1px solid rgba(59, 130, 246, .15);
            border-radius: 100px;
            color: #60a5fa;
            font-size: 12px;
            font-weight: 600;
            letter-spacing: .5px;
            text-transform: uppercase;
            margin-bottom: 20px;
        }
        
        .login-header {
            margin-bottom: 36px;
        }
        
        .login-header h1 {
            font-size: 30px;
            font-weight: 800;
            color: #f1f5f9;
            letter-spacing: -0.5px;
            line-height: 1.2;
            margin-bottom: 8px;
        }
        
        .login-header h1 span {
            background: linear-gradient(135deg, #60a5fa, #93bbfc);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
        }
        
        .login-header p {
            color: #94a3b8;
            font-size: 15px;
            font-weight: 400;
        }
        
        .form-group {
            margin-bottom: 20px;
        }
        
        .form-group label {
            display: block;
            color: #e2e8f0;
            font-weight: 500;
            font-size: 13px;
            margin-bottom: 6px;
            letter-spacing: .3px;
        }
        
        .input-wrapper {
            position: relative;
            display: flex;
            align-items: center;
        }
        
        .input-wrapper .input-icon {
            position: absolute;
            left: 16px;
            color: #64748b;
            font-size: 16px;
            pointer-events: none;
            transition: color .25s ease;
        }
        
        .input-wrapper input {
            width: 100%;
            padding: 14px 18px 14px 48px;
            background: rgba(17, 24, 39, .6);
            border: 1px solid #334155;
            border-radius: 14px;
            color: #e8edf5;
            font-size: 15px;
            font-family: 'Inter', sans-serif;
            transition: all .25s ease;
            outline: none;
        }
        
        .input-wrapper input::placeholder {
            color: #64748b;
            font-weight: 400;
        }
        
        .input-wrapper input:focus {
            border-color: #3b82f6;
            background: rgba(17, 24, 39, .8);
            box-shadow: 0 0 0 4px rgba(59, 130, 246, .08);
        }
        
        .input-wrapper input:focus ~ .input-icon,
        .input-wrapper input:focus + .input-icon {
            color: #60a5fa;
        }
        
        .input-wrapper input:hover {
            border-color: #475569;
        }
        
        /* Input com erro */
        .input-wrapper.error input {
            border-color: #ef4444;
            box-shadow: 0 0 0 4px rgba(239, 68, 68, .08);
        }
        
        .input-wrapper.error .input-icon {
            color: #ef4444;
        }
        
        .form-options {
            display: flex;
            align-items: center;
            justify-content: space-between;
            margin: 24px 0 28px;
        }
        
        .checkbox-wrapper {
            display: flex;
            align-items: center;
            gap: 10px;
            cursor: pointer;
            color: #94a3b8;
            font-size: 14px;
            font-weight: 400;
        }
        
        .checkbox-wrapper input[type="checkbox"] {
            display: none;
        }
        
        .custom-checkbox {
            width: 20px;
            height: 20px;
            min-width: 20px;
            border: 2px solid #334155;
            border-radius: 6px;
            background: rgba(17, 24, 39, .4);
            display: flex;
            align-items: center;
            justify-content: center;
            transition: all .25s ease;
            position: relative;
        }
        
        .checkbox-wrapper input:checked + .custom-checkbox {
            background: #2563eb;
            border-color: #2563eb;
        }
        
        .checkbox-wrapper input:checked + .custom-checkbox::after {
            content: '';
            position: absolute;
            width: 6px;
            height: 10px;
            border: 2px solid white;
            border-top: none;
            border-left: none;
            transform: rotate(45deg) translate(-1px, -1px);
        }
        
        .checkbox-wrapper:hover .custom-checkbox {
            border-color: #60a5fa;
        }
        
        .form-options a {
            color: #60a5fa;
            text-decoration: none;
            font-size: 14px;
            font-weight: 500;
            transition: all .25s ease;
        }
        
        .form-options a:hover {
            color: #93bbfc;
        }
        
        .btn-login {
            width: 100%;
            padding: 16px;
            background: linear-gradient(135deg, #2563eb, #1d4ed8);
            border: none;
            border-radius: 14px;
            color: white;
            font-weight: 600;
            font-size: 16px;
            font-family: 'Inter', sans-serif;
            cursor: pointer;
            transition: all .3s cubic-bezier(0.16, 1, 0.3, 1);
            position: relative;
            overflow: hidden;
        }
        
        .btn-login::before {
            content: '';
            position: absolute;
            inset: 0;
            background: linear-gradient(135deg, rgba(255, 255, 255, .1), transparent);
            opacity: 0;
            transition: opacity .3s ease;
        }
        
        .btn-login:hover {
            transform: translateY(-2px);
            box-shadow: 0 12px 30px rgba(37, 99, 235, .35);
        }
        
        .btn-login:hover::before {
            opacity: 1;
        }
        
        .btn-login:active {
            transform: scale(.97);
        }
        
        .btn-login:disabled {
            opacity: .6;
            cursor: not-allowed;
            transform: none;
        }
        
        .btn-login .spinner {
            display: none;
            width: 20px;
            height: 20px;
            border: 2px solid rgba(255, 255, 255, .2);
            border-top-color: white;
            border-radius: 50%;
            animation: spin .8s linear infinite;
            margin: 0 auto;
        }
        
        .btn-login.loading .btn-text {
            display: none;
        }
        
        .btn-login.loading .spinner {
            display: block;
        }
        
        @keyframes spin {
            to { transform: rotate(360deg); }
        }
        
        .login-divider {
            display: flex;
            align-items: center;
            gap: 16px;
            margin: 28px 0;
        }
        
        .login-divider::before,
        .login-divider::after {
            content: '';
            flex: 1;
            height: 1px;
            background: linear-gradient(90deg, transparent, #334155, transparent);
        }
        
        .login-divider span {
            color: #64748b;
            font-size: 13px;
            font-weight: 500;
            white-space: nowrap;
            letter-spacing: .5px;
        }
        
        .login-footer {
            text-align: center;
        }
        
        .login-footer p {
            color: #94a3b8;
            font-size: 14px;
        }
        
        .login-footer a {
            color: #60a5fa;
            text-decoration: none;
            font-weight: 600;
            transition: all .25s ease;
        }
        
        .login-footer a:hover {
            color: #93bbfc;
        }
        
        .error-message {
            background: rgba(239, 68, 68, .08);
            border: 1px solid rgba(239, 68, 68, .15);
            border-radius: 12px;
            padding: 12px 16px;
            color: #f87171;
            font-size: 14px;
            display: none;
            margin-bottom: 20px;
            display: none;
            align-items: center;
            gap: 10px;
        }
        
        .error-message.show {
            display: flex;
            animation: shake .4s ease;
        }
        
        .error-message i {
            font-size: 16px;
            color: #ef4444;
        }
        
        @keyframes shake {
            0%, 100% { transform: translateX(0); }
            25% { transform: translateX(-6px); }
            75% { transform: translateX(6px); }
        }
        
        /* ===== RESPONSIVO ===== */
        @media (max-width: 480px) {
            .login-card {
                padding: 32px 24px;
                border-radius: 20px;
            }
            
            .login-header h1 {
                font-size: 26px;
            }
            
            .form-options {
                flex-direction: column;
                gap: 16px;
                align-items: flex-start;
            }
            
            .input-wrapper input {
                padding: 12px 16px 12px 44px;
                font-size: 14px;
            }
        }
        
        @media (max-width: 380px) {
            .login-card {
                padding: 24px 16px;
            }
        }
    </style>
</head>
<body>
    <div class="login-container">
        <div class="login-card">
            <!-- Badge decorativo -->
            <div class="badge">
                <i class="fas fa-shield-alt" style="margin-right: 6px;"></i>
                Acesso Seguro
            </div>
            
            <div class="login-header">
                <h1>Bem-vindo ao<br><span>Portal do Aluno</span></h1>
                <p>Faça login para acessar sua conta</p>
            </div>
            
            <!-- Mensagem de erro -->
            <div class="error-message" id="errorMessage">
                <i class="fas fa-exclamation-circle"></i>
                <span id="errorText">Email ou senha inválidos. Tente novamente.</span>
            </div>
            
            <form id="loginForm" action="LoginServlet" method="post" novalidate>
                <div class="form-group">
                    <label for="email">E-mail</label>
                    <div class="input-wrapper" id="emailWrapper">
                        <i class="fas fa-envelope input-icon"></i>
                        <input 
                            type="email" 
                            id="email" 
                            name="email" 
                            placeholder="seu@email.com"
                            required
                            autocomplete="email"
                        >
                    </div>
                </div>
                
                <div class="form-group">
                    <label for="senha">Senha</label>
                    <div class="input-wrapper" id="senhaWrapper">
                        <i class="fas fa-lock input-icon"></i>
                        <input 
                            type="password" 
                            id="senha" 
                            name="senha" 
                            placeholder="••••••••"
                            required
                            autocomplete="current-password"
                        >
                    </div>
                </div>
                
                <div class="form-options">
                    <label class="checkbox-wrapper">
                        <input type="checkbox" name="lembrar" value="true" id="remember">
                        <span class="custom-checkbox"></span>
                        Lembrar-me
                    </label>
                    <a href="recuperar-senha.jsp">
                        <i class="fas fa-key" style="margin-right: 4px; font-size: 12px;"></i>
                        Esqueceu a senha?
                    </a>
                </div>
                
                <button type="submit" class="btn-login" id="btnLogin">
                    <span class="btn-text">Entrar</span>
                    <span class="spinner"></span>
                </button>
            </form>
            
            <div class="login-divider">
                <span>ou</span>
            </div>
            
            <div class="login-footer">
                <p>
                    Não tem uma conta? 
                    <a href="cadastro.jsp">
                        <i class="fas fa-user-plus" style="margin-right: 4px; font-size: 12px;"></i>
                        Cadastre-se
                    </a>
                </p>
            </div>
        </div>
    </div>
    
    <script>
        (function() {
            'use strict';
            
            const form = document.getElementById('loginForm');
            const email = document.getElementById('email');
            const senha = document.getElementById('senha');
            const emailWrapper = document.getElementById('emailWrapper');
            const senhaWrapper = document.getElementById('senhaWrapper');
            const errorMsg = document.getElementById('errorMessage');
            const errorText = document.getElementById('errorText');
            const btnLogin = document.getElementById('btnLogin');
            
            // Função para mostrar erro
            function showError(message) {
                errorText.textContent = message;
                errorMsg.classList.add('show');
                emailWrapper.classList.remove('error');
                senhaWrapper.classList.remove('error');
            }
            
            // Função para esconder erro
            function hideError() {
                errorMsg.classList.remove('show');
                emailWrapper.classList.remove('error');
                senhaWrapper.classList.remove('error');
            }
            
            // Validação em tempo real
            function validateField(input, wrapper) {
                if (input.value.trim() === '') {
                    wrapper.classList.add('error');
                    return false;
                } else {
                    wrapper.classList.remove('error');
                    return true;
                }
            }
            
            email.addEventListener('blur', function() {
                validateField(this, emailWrapper);
                if (this.value.trim() && !this.value.includes('@')) {
                    emailWrapper.classList.add('error');
                }
            });
            
            senha.addEventListener('blur', function() {
                validateField(this, senhaWrapper);
            });
            
            email.addEventListener('input', function() {
                hideError();
                if (this.value.trim() && !this.value.includes('@')) {
                    emailWrapper.classList.add('error');
                } else {
                    emailWrapper.classList.remove('error');
                }
            });
            
            senha.addEventListener('input', function() {
                hideError();
                validateField(this, senhaWrapper);
            });
            
            // Submit do formulário
            form.addEventListener('submit', function(e) {
                hideError();
                
                const emailVal = email.value.trim();
                const senhaVal = senha.value.trim();
                let hasError = false;
                
                // Validação de campos vazios
                if (!emailVal) {
                    showError('Preencha o campo de e-mail.');
                    emailWrapper.classList.add('error');
                    hasError = true;
                } else if (!emailVal.includes('@') || !emailVal.includes('.')) {
                    showError('Digite um e-mail válido.');
                    emailWrapper.classList.add('error');
                    hasError = true;
                }
                
                if (!senhaVal) {
                    if (!hasError) showError('Preencha o campo de senha.');
                    senhaWrapper.classList.add('error');
                    hasError = true;
                }
                
                if (hasError) {
                    e.preventDefault();
                    return;
                }
                
                // Mostrar loading
                btnLogin.classList.add('loading');
                btnLogin.disabled = true;
            });
            
            // Verificar erro vindo do backend
            const urlParams = new URLSearchParams(window.location.search);
            if (urlParams.get('error') === 'true') {
                showError('Email ou senha inválidos. Tente novamente.');
            }
            
            // Resetar estado do botão se houver erro no load
            window.addEventListener('load', function() {
                btnLogin.classList.remove('loading');
                btnLogin.disabled = false;
            });
            
        })();
    </script>
</body>
</html>