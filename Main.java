<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sistema Geográfico - Atividade 1</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Outfit:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body {
            font-family: 'Outfit', sans-serif;
            background: linear-gradient(145deg, #0f0f1a 0%, #1a1a2e 50%, #16213e 100%);
            min-height: 100vh;
            color: #e8e8e8;
            padding: 40px 20px;
            line-height: 1.6;
        }
        .container { max-width: 920px; margin: 0 auto; }
        .header {
            text-align: center;
            margin-bottom: 40px;
        }
        .header h1 {
            font-size: 2.25rem;
            font-weight: 700;
            background: linear-gradient(135deg, #ff6b6b 0%, #ee5a5a 50%, #c44569 100%);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            background-clip: text;
        }
        .header .subtitle { color: #8892a6; font-size: 1rem; margin-top: 8px; }

        .section-label {
            font-size: 0.8rem;
            text-transform: uppercase;
            letter-spacing: 0.12em;
            color: #6b7a99;
            margin-bottom: 20px;
            font-weight: 600;
        }

        .carrossel-wrap {
            position: relative;
            margin-bottom: 32px;
            overflow: hidden;
            width: 100%;
        }
        .carrossel-track {
            display: flex;
            gap: 28px;
            overflow-x: auto;
            overflow-y: hidden;
            scroll-behavior: auto;
            padding: 20px 0;
            scrollbar-width: none;
            -ms-overflow-style: none;
            flex-wrap: nowrap;
            max-width: 100%;
        }
        .carrossel-track::-webkit-scrollbar { display: none; }

        .continentes-grid {
            display: flex;
            gap: 28px;
            flex-wrap: nowrap;
            min-width: min-content;
            flex-shrink: 0;
        }
        .continente-trigger {
            cursor: pointer;
            flex: 0 0 180px;
            display: flex;
            flex-direction: column;
            align-items: center;
            transition: opacity 0.2s ease, transform 0.2s ease;
        }
        .continente-trigger:hover {
            opacity: 0.95;
            transform: scale(1.02);
        }
        .continente-trigger.ativo .nome {
            color: #ff6b6b;
        }
        .continente-trigger .img-wrap {
            width: 160px;
            height: 120px;
            display: flex;
            align-items: center;
            justify-content: center;
            flex-shrink: 0;
        }
        .continente-trigger .img-wrap img {
            width: 100%;
            height: 100%;
            object-fit: contain;
        }
        .continente-trigger .nome {
            margin-top: 10px;
            font-size: 1rem;
            font-weight: 600;
            color: rgba(255,255,255,0.95);
            text-align: center;
        }

        .continente-conteudo {
            max-height: 0;
            overflow: hidden;
            transition: max-height 0.5s ease-out;
        }
        .continente-conteudo.aberto {
            max-height: 5000px;
            transition: max-height 0.6s ease-in;
        }
        .continente-conteudo .inner { padding-top: 8px; }

        .card {
            background: rgba(22, 33, 62, 0.7);
            backdrop-filter: blur(12px);
            border-radius: 16px;
            padding: 24px 28px;
            margin-bottom: 24px;
            border: 1px solid rgba(255, 255, 255, 0.06);
            box-shadow: 0 4px 24px rgba(0, 0, 0, 0.25);
        }
        .card.continente {
            border-left: 4px solid #ff6b6b;
            background: linear-gradient(135deg, rgba(22, 33, 62, 0.9) 0%, rgba(15, 52, 96, 0.4) 100%);
        }
        .card.pais { border-left: 4px solid #4ecdc4; margin-left: 24px; }
        .card.estado {
            border-left: 4px solid #a29bfe;
            margin-left: 48px;
            margin-top: 20px;
        }
        .card h2 { margin: 0 0 14px 0; font-size: 1.25rem; font-weight: 600; color: #fff; }
        .card > p { color: #a0aec0; font-size: 0.95rem; }
        .card ul { margin: 12px 0 0 0; padding-left: 22px; }
        .card li { margin: 8px 0; color: #cbd5e0; }
        .badge {
            display: inline-block;
            background: linear-gradient(135deg, #ff6b6b, #c44569);
            color: #fff;
            padding: 4px 12px;
            border-radius: 20px;
            font-size: 0.8rem;
            font-weight: 500;
            margin-right: 10px;
        }
        .resumo {
            background: rgba(15, 52, 96, 0.5);
            border: 1px solid rgba(78, 205, 196, 0.15);
            padding: 20px 24px;
            border-radius: 12px;
            margin-top: 20px;
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 16px;
        }
        .resumo p {
            margin: 0;
            padding: 12px 16px;
            background: rgba(0, 0, 0, 0.2);
            border-radius: 10px;
            font-size: 0.95rem;
        }
        .resumo strong { color: #4ecdc4; font-weight: 500; }
        .verificacao { display: flex; gap: 14px; flex-wrap: wrap; margin-top: 18px; }
        .verificacao span {
            background: rgba(22, 33, 62, 0.8);
            padding: 10px 18px;
            border-radius: 10px;
            font-size: 0.9rem;
            border: 1px solid rgba(255, 255, 255, 0.06);
        }
        .verificacao .sim { color: #55efc4; font-weight: 500; }
        .verificacao .nao { color: #ff7675; font-weight: 500; }
        .map-card { border-left-color: #a29bfe; }
        .map-card ul { list-style: none; padding-left: 0; }
        .map-card li {
            padding: 10px 0;
            border-bottom: 1px solid rgba(255, 255, 255, 0.06);
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .map-card li:last-child { border-bottom: none; }
        .cidade-materia {
            font-size: 0.85rem;
            color: #a0aec0;
            margin-top: 4px;
        }
        .cidade-materia span { margin-right: 12px; }
        .cidade-materia .icon-materia {
            width: 36px;
            height: 36px;
            vertical-align: middle;
            margin-right: 6px;
        }
    </style>
</head>
<body>
    <div class="container">
        <header class="header">
            <h1>Sistema Geográfico</h1>
            <p class="subtitle">Clique em um continente para ver as informações</p>
        </header>

        <p class="section-label">Escolha um continente</p>
        <div class="carrossel-wrap">
            <div class="carrossel-track">
                <div class="continentes-grid">
            <div class="continente-trigger" data-continente="america-sul" role="button" tabindex="0">
                <div class="img-wrap">
                    <img src="imagens/americasul.png" alt="América do Sul">
                </div>
                <div class="nome">América do Sul</div>
            </div>
            <div class="continente-trigger" data-continente="europa" role="button" tabindex="0">
                <div class="img-wrap">
                    <img src="imagens/europapais.png" alt="Europa">
                </div>
                <div class="nome">Europa</div>
            </div>
            <div class="continente-trigger" data-continente="africa" role="button" tabindex="0">
                <div class="img-wrap">
                    <img src="imagens/africapng.png" alt="África">
                </div>
                <div class="nome">África</div>
            </div>
            <div class="continente-trigger" data-continente="asia" role="button" tabindex="0">
                <div class="img-wrap">
                    <img src="imagens/asia.png" alt="Ásia">
                </div>
                <div class="nome">Ásia</div>
            </div>
            <div class="continente-trigger" data-continente="antartico" role="button" tabindex="0">
                <div class="img-wrap">
                    <img src="imagens/antartico.png" alt="Antártico">
                </div>
                <div class="nome">Antártico</div>
            </div>
            <div class="continente-trigger" data-continente="america-sul" role="button" tabindex="0">
                <div class="img-wrap">
                    <img src="imagens/americasul.png" alt="América do Sul">
                </div>
                <div class="nome">América do Sul</div>
            </div>
            <div class="continente-trigger" data-continente="europa" role="button" tabindex="0">
                <div class="img-wrap">
                    <img src="imagens/europapais.png" alt="Europa">
                </div>
                <div class="nome">Europa</div>
            </div>
            <div class="continente-trigger" data-continente="africa" role="button" tabindex="0">
                <div class="img-wrap">
                    <img src="imagens/africa.png" alt="África">
                </div>
                <div class="nome">África</div>
            </div>
            <div class="continente-trigger" data-continente="asia" role="button" tabindex="0">
                <div class="img-wrap">
                    <img src="imagens/asia.png" alt="Ásia">
                </div>
                <div class="nome">Ásia</div>
            </div>
            <div class="continente-trigger" data-continente="antartico" role="button" tabindex="0">
                <div class="img-wrap">
                    <img src="imagens/antartico.png" alt="Antártico">
                </div>
                <div class="nome">Antártico</div>
            </div>
                </div>
            </div>
        </div>

        <div id="content-america-sul" class="continente-conteudo">
            <div class="inner">
                <div class="card continente">
                    <h2>Continente: América do Sul</h2>
                    <p><span class="badge">ID: 1</span></p>
                    <div class="resumo">
                        <p><strong>Área total</strong><br>11.290.817,77 km²</p>
                        <p><strong>Densidade demográfica</strong><br>22,96 hab/km²</p>
                        <p><strong>Países</strong><br>Brasil, Argentina</p>
                    </div>
                    <p style="margin-top: 20px; color: #a0aec0;"><strong style="color: #fff;">Verificar se país faz parte do continente</strong></p>
                    <div class="verificacao">
                        <span>Brasil → <span class="sim">sim</span></span>
                        <span>Chile (não adicionado) → <span class="nao">não</span></span>
                    </div>
                </div>
                <div class="card pais">
                    <h2>🇧🇷 Brasil</h2>
                    <p><span class="badge">ID: 1</span> Capital: Brasília · Área: 8.510.417,77 km² · População: 213.421.037</p>
                    <div class="card estado">
                        <h2>Estado: São Paulo</h2>
                        <p><span class="badge">ID: 1</span> Capital do estado: São Paulo (cidade)</p>
                        <p style="margin-top: 12px;"><strong>Cidades</strong></p>
                        <ul>
                            <li data-cidade><strong>São Paulo</strong> — População: 11.904.961 · Área: 1.521,20 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="val-carrinho">—</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="val-boneca">—</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="val-malcriadas">—</span></span></li>
                            <li data-cidade><strong>Campinas</strong> — População: 1.185.977 · Área: 794,57 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="val-carrinho">—</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="val-boneca">—</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="val-malcriadas">—</span></span></li>
                            <li data-cidade><strong>Santos</strong> — População: 429.567 · Área: 281,03 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="val-carrinho">—</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="val-boneca">—</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="val-malcriadas">—</span></span></li>
                        </ul>
                    </div>
                </div>
                <div class="card pais">
                    <h2>🇦🇷 Argentina</h2>
                    <p><span class="badge">ID: 2</span> Capital: Buenos Aires · Área: 2.780.400 km² · População: 45.538.000</p>
                    <div class="card estado">
                        <h2>Estado: Buenos Aires</h2>
                        <p><span class="badge">ID: 2</span> Capital do estado: Buenos Aires</p>
                        <p style="margin-top: 12px;"><strong>Cidades</strong></p>
                        <ul>
                            <li data-cidade><strong>Buenos Aires</strong> — População: 3.120.612 · Área: 203,30 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="val-carrinho">—</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="val-boneca">—</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="val-malcriadas">—</span></span></li>
                            <li data-cidade><strong>Córdoba</strong> — População: 1.452.704 · Área: 576,00 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="val-carrinho">—</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="val-boneca">—</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="val-malcriadas">—</span></span></li>
                        </ul>
                    </div>
                </div>
                <div class="card map-card">
                    <h2>Map (verificarPaisNoContinente - Brasil)</h2>
                    <ul>
                        <li><span>Nome continente</span><span>América do Sul</span></li>
                        <li><span>ID</span><span>1</span></li>
                        <li><span>Lista de países</span><span>Brasil, Argentina</span></li>
                        <li><span>Faz parte?</span><span class="sim">sim</span></li>
                    </ul>
                </div>
            </div>
        </div>

        <div id="content-europa" class="continente-conteudo">
            <div class="inner">
                <div class="card continente">
                    <h2>Continente: Europa</h2>
                    <p><span class="badge">ID: 2</span></p>
                    <div class="resumo">
                        <p><strong>Área total</strong><br>1.001.389 km²</p>
                        <p><strong>Densidade demográfica</strong><br>150,89 hab/km²</p>
                        <p><strong>Países</strong><br>França, Alemanha</p>
                    </div>
                    <p style="margin-top: 20px; color: #a0aec0;"><strong style="color: #fff;">Verificar se país faz parte do continente</strong></p>
                    <div class="verificacao">
                        <span>França → <span class="sim">sim</span></span>
                    </div>
                </div>
                <div class="card pais">
                    <h2>🇫🇷 França</h2>
                    <p><span class="badge">ID: 4</span> Capital: Paris · Área: 643.801 km² · População: 67.749.632</p>
                    <div class="card estado">
                        <h2>Île-de-France</h2>
                        <p><strong>Cidades</strong></p>
                        <ul>
                            <li data-cidade><strong>Paris</strong> — Pop.: 2.161.732 · Área: 105,40 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                            <li data-cidade><strong>Lyon</strong> — Pop.: 516.092 · Área: 47,87 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                        </ul>
                    </div>
                </div>
                <div class="card pais">
                    <h2>🇩🇪 Alemanha</h2>
                    <p><span class="badge">ID: 5</span> Capital: Berlim · Área: 357.588 km² · População: 83.262.861</p>
                    <div class="card estado">
                        <h2>Berlim/Baviera</h2>
                        <p><strong>Cidades</strong></p>
                        <ul>
                            <li data-cidade><strong>Berlim</strong> — Pop.: 3.755.251 · Área: 891,70 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                            <li data-cidade><strong>Munique</strong> — Pop.: 1.512.491 · Área: 310,70 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>

        <div id="content-africa" class="continente-conteudo">
            <div class="inner">
                <div class="card continente">
                    <h2>Continente: África</h2>
                    <p><span class="badge">ID: 3</span></p>
                    <div class="resumo">
                        <p><strong>Área total</strong><br>c. 2.221.540 km²</p>
                        <p><strong>Densidade demográfica</strong><br>c. 45 hab/km²</p>
                        <p><strong>Países</strong><br>África do Sul, Egito</p>
                    </div>
                </div>
                <div class="card pais">
                    <h2>🇿🇦 África do Sul</h2>
                    <p><span class="badge">ID: 6</span> Capital: Pretória · Área: 1.219.090 km² · População: 60.414.495</p>
                    <div class="card estado">
                        <h2>Gauteng</h2>
                        <p><strong>Cidades</strong></p>
                        <ul>
                            <li data-cidade><strong>Joanesburgo</strong> — Pop.: 5.635.127 · Área: 1.644,96 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                            <li data-cidade><strong>Cidade do Cabo</strong> — Pop.: 4.710.000 · Área: 2.446,00 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                        </ul>
                    </div>
                </div>
                <div class="card pais">
                    <h2>🇪🇬 Egito</h2>
                    <p><span class="badge">ID: 7</span> Capital: Cairo · Área: 1.002.450 km² · População: 109.262.178</p>
                    <div class="card estado">
                        <h2>Cairo</h2>
                        <p><strong>Cidades</strong></p>
                        <ul>
                            <li data-cidade><strong>Cairo</strong> — Pop.: 10.025.657 · Área: 3.085,00 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                            <li data-cidade><strong>Alexandria</strong> — Pop.: 5.200.000 · Área: 2.679,00 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>

        <div id="content-asia" class="continente-conteudo">
            <div class="inner">
                <div class="card continente">
                    <h2>Continente: Ásia</h2>
                    <p><span class="badge">ID: 4</span></p>
                    <div class="resumo">
                        <p><strong>Área total</strong><br>c. 9.974.936 km²</p>
                        <p><strong>Densidade demográfica</strong><br>c. 150 hab/km²</p>
                        <p><strong>Países</strong><br>China, Japão</p>
                    </div>
                </div>
                <div class="card pais">
                    <h2>🇨🇳 China</h2>
                    <p><span class="badge">ID: 8</span> Capital: Pequim · Área: 9.596.961 km² · População: 1.411.750.000</p>
                    <div class="card estado">
                        <h2>Pequim</h2>
                        <p><strong>Cidades</strong></p>
                        <ul>
                            <li data-cidade><strong>Pequim</strong> — Pop.: 21.893.095 · Área: 16.410,54 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                            <li data-cidade><strong>Xangai</strong> — Pop.: 24.870.895 · Área: 6.340,50 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                        </ul>
                    </div>
                </div>
                <div class="card pais">
                    <h2>🇯🇵 Japão</h2>
                    <p><span class="badge">ID: 9</span> Capital: Tóquio · Área: 377.975 km² · População: 124.214.766</p>
                    <div class="card estado">
                        <h2>Tóquio</h2>
                        <p><strong>Cidades</strong></p>
                        <ul>
                            <li data-cidade><strong>Tóquio</strong> — Pop.: 13.988.129 · Área: 2.194,07 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                            <li data-cidade><strong>Osaka</strong> — Pop.: 2.725.006 · Área: 223,00 km²<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>

        <div id="content-antartico" class="continente-conteudo">
            <div class="inner">
                <div class="card continente">
                    <h2>Continente: Antártico</h2>
                    <p><span class="badge">ID: 5</span></p>
                    <div class="resumo">
                        <p><strong>Área total</strong><br>c. 18.700.000 km²</p>
                        <p><strong>Densidade demográfica</strong><br>~0 (população científica)</p>
                        <p><strong>Países/Estações</strong><br>Antártida (EUA), Antártida (UK)</p>
                    </div>
                </div>
                <div class="card pais">
                    <h2>🇺🇸 Antártida (estações EUA)</h2>
                    <p><span class="badge">ID: 10</span> Capital: McMurdo · Área: 14.200.000 km² · População: c. 1.500</p>
                    <div class="card estado">
                        <h2>Território Antártico (EUA)</h2>
                        <p><strong>Bases</strong></p>
                        <ul>
                            <li data-cidade><strong>Base McMurdo</strong> — Pop.: 1.258<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                            <li data-cidade><strong>Base Amundsen-Scott</strong> — Pop.: 150<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                        </ul>
                    </div>
                </div>
                <div class="card pais">
                    <h2>🇬🇧 Antártida (estações UK)</h2>
                    <p><span class="badge">ID: 11</span> Capital: Rothera · Área: 4.500.000 km² · População: c. 500</p>
                    <div class="card estado">
                        <h2>Território Antártico (Reino Unido)</h2>
                        <p><strong>Bases</strong></p>
                        <ul>
                            <li data-cidade><strong>Estação Palmer</strong> — Pop.: 40<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                            <li data-cidade><strong>Base Rothera</strong> — Pop.: 100<br><span class="cidade-materia"><img src="imagens/carrinho.png" alt="Carrinho" class="icon-materia"> Carrinho (crianças masc.): <span class="carrinho">-</span> · <img src="imagens/boneca.png" alt="Boneca" class="icon-materia"> Boneca (crianças fem.): <span class="boneca">-</span> · <img src="imagens/crianca.png" alt="Crianças malcriadas" class="icon-materia"> Crianças malcriadas (≤5%): <span class="malcriadas">-</span></span></li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <script>
        (function() {
            function randomEntre(min, max) {
                return Math.floor(min + Math.random() * (max - min + 1));
            }
            function preencherCarrinhoBonecaMalcriadas() {
                document.querySelectorAll('li[data-cidade]').forEach(function(li) {
                    var masculinas = randomEntre(100000, 2000000);
                    var femininas = randomEntre(100000, 2000000);
                    var carrinho = masculinas;
                    var boneca = femininas;
                    var totalCriancas = masculinas + femininas;
                    var maxMalcriadas = Math.floor(totalCriancas * 0.05);
                    var malcriadas = randomEntre(0, Math.max(0, maxMalcriadas));
                    var spanCarrinho = li.querySelector('.val-carrinho, .carrinho');
                    var spanBoneca = li.querySelector('.val-boneca, .boneca');
                    var spanMalcriadas = li.querySelector('.val-malcriadas, .malcriadas');
                    if (spanCarrinho) spanCarrinho.textContent = carrinho.toLocaleString('pt-BR');
                    if (spanBoneca) spanBoneca.textContent = boneca.toLocaleString('pt-BR');
                    if (spanMalcriadas) spanMalcriadas.textContent = malcriadas.toLocaleString('pt-BR');
                });
            }
            if (document.readyState === 'loading') {
                document.addEventListener('DOMContentLoaded', preencherCarrinhoBonecaMalcriadas);
            } else {
                preencherCarrinhoBonecaMalcriadas();
            }
        })();

        (function() {
            var track = document.querySelector('.carrossel-track');
            if (!track) return;
            var step = 2;
            var itemWidth = 180 + 28;
            var totalWidth = 5 * itemWidth;
            setInterval(function() {
                track.scrollLeft += step;
                if (track.scrollLeft >= totalWidth) track.scrollLeft = 0;
            }, 20);
        })();

        document.querySelectorAll('.continente-trigger').forEach(function(trigger) {
            trigger.addEventListener('click', function() {
                var id = this.getAttribute('data-continente');
                var content = document.getElementById('content-' + id);
                var isAberto = content && content.classList.contains('aberto');
                document.querySelectorAll('.continente-conteudo').forEach(function(c) { c.classList.remove('aberto'); });
                document.querySelectorAll('.continente-trigger').forEach(function(t) { t.classList.remove('ativo'); });
                if (content && !isAberto) {
                    content.classList.add('aberto');
                    document.querySelectorAll('.continente-trigger[data-continente="' + id + '"]').forEach(function(t) { t.classList.add('ativo'); });
                }
            });
            trigger.addEventListener('keydown', function(e) {
                if (e.key === 'Enter' || e.key === ' ') {
                    e.preventDefault();
                    this.click();
                }
            });
        });
    </script>
</body>
</html>
