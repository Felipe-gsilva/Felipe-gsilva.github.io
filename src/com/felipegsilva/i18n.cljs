(ns com.felipegsilva.i18n)

(def shared-links
  {:email "felipe.gsilva@protonmail.com"
   :github "https://github.com/Felipe-gsilva"
   :linkedin "https://linkedin.com/in/felipe-gsilva"
   :lattes "https://busca-cv-lattes.cnpq.br/curriculo/0558727786432116"
   :website "https://felipe-gsilva.github.io"
   :codingferpa "https://codingferpa.org"})

(def translations
  {"en"
   {:meta {:title "Felipe Gomes da Silva — Software Engineer & Researcher"}
    :topbar {:location "São José do Rio Preto, BR"
             :theme-light "Light"
             :theme-dark "Dark"}
    :nav [{:id "top" :label "Profile"}
          {:id "experience" :label "Experience"}
          {:id "research" :label "Research"}
          {:id "projects" :label "Projects"}
          {:id "education" :label "Education"}]
    :masthead {:role "Software Engineer · Computer Science, UNESP"
               :copy-hint "copy"
               :copied-hint "copied"}
    :profile {:label "Profile"
              :bio-1 "Software Engineer and Computer Science student at UNESP with experience in backend, search, data-driven systems (Python, PostgreSQL, Redis, Docker), and generative AI integration in production."
              :bio-2 "Computer vision researcher at LIPAI/UNESP, with papers at SIBGRAPI 2026 and VISAPP 2027 on Neural Radiance Fields (NeRFs) and data augmentation."}
    :experience {:label "Experience"
                 :span "2024 — Present"
                 :expand-all "Expand all"
                 :collapse-all "Collapse all"
                 :items
                 [{:id "gocache"
                   :title "Junior Software Developer"
                   :company "GoCache"
                   :url "https://gocache.com.br"
                   :period "Nov 2026 — Present"
                   :summary "Full stack engineering, performance, and CDN infrastructure."
                   :bullets []
                   :stack nil}
                  {:id "vinellu"
                   :title "Software Engineer"
                   :company "Vinellu"
                   :url "https://vinellu.com/"
                   :period "Aug 2025 — Nov 2026"
                   :summary "Overhauled search across 118k+ wines (~9× faster, 4.5s → 300ms; +30% nDCG@10), built a GPT-4o Vision label scanner, and architected offline-first mobile & realtime social features."
                   :bullets ["Architected a mobile wine discovery platform with React Native, Expo, and Supabase, adopting Feature-Sliced Design (FSD) and offline-first state management with React Query."
                             "Developed a label scanner powered by GPT-4o Vision and embeddings for automated metadata extraction, continuously enriching the catalog via crowdsourcing."
                             "Rebuilt search across a 118,000+ wine catalog using HNSW, Full-Text Search, and PGroonga (BM25-style lexical ranking), cutting latency ~9× (4.5s → 300ms) and raising nDCG@10 by 30%."
                             "Engineered real-time social features (friendships, likes, comments) using PostgreSQL Triggers, Expo Push, and Supabase Realtime."]
                   :stack "React Native · Expo · Supabase · PostgreSQL · PGroonga · HNSW · GPT-4o Vision"}
                  {:id "passagem"
                   :title "Software Engineer"
                   :company "passagemdeonibus.com"
                   :url "https://www.passagemdeonibus.com"
                   :period "Mar 2025 — Jul 2025"
                   :summary "Cut CI/CD deployment time by 58% (12h → 5h) for a 200,000+ page Hugo site through build segmentation and caching."
                   :bullets ["Optimized the CI/CD build pipeline for a Hugo site exceeding 200,000 pages, reducing deployment time by 58% (from 12h to 5h) through build segmentation and build caching."]
                   :stack "CI/CD · Hugo · Build Segmentation · Caching"}
                  {:id "moclojer"
                   :title "Product Engineer (Full Stack)"
                   :company "moclojer"
                   :url "https://www.moclojer.com"
                   :period "Aug 2024 — Mar 2025"
                   :summary "Open-source Clojure backend (130+ ★ on GitHub), dynamic namespace logging via metaprogramming, and GitHub Apps repository sync."
                   :bullets ["Contributed to moclojer (open-source HTTP/WebSocket mock server, 130+ GitHub stars) and built backend services using Clojure and Stuart Sierra's Component with Redis, LocalStack, Docker, and PostgreSQL."
                             "Architected a logging system using Clojure metaprogramming, dynamically instrumenting namespaces to reduce boilerplate and improve system observability."
                             "Developed continuous file synchronization with repositories via GitHub Apps with automated authentication."]
                   :stack "Clojure · Stuart Sierra Component · PostgreSQL · Redis · LocalStack · Docker · GitHub Apps"}]}
    :research {:label "Research"
               :sublabel "LIPAI / UNESP"
               :lattes-link "Lattes CV"
               :paper-link "Paper"
               :code-link "Code"
               :bibtex-link "BibTeX"
               :copy-bibtex "Copy"
               :copied-bibtex "Copied"
               :publications
               [{:id "visapp-2027"
                 :venue "VISAPP 2027, Malta"
                 :status "Accepted & Registered"
                 :year "2026"
                 :title "Exploration of Neural Radiance Fields as a Data Augmentation Strategy: A Histopathology Approach"
                 :description "Evaluates Neural Radiance Fields and hybrid generative strategies as data augmentation to mitigate scarcity in histopathological imaging datasets."
                 :paper-url nil
                 :code-url nil
                 :bibtex "@inproceedings{silva2027visapp,\n  author    = {Silva, Felipe Gomes da},\n  title     = {Exploration of Neural Radiance Fields as a Data Augmentation Strategy: A Histopathology Approach},\n  booktitle = {Proceedings of the International Joint Conference on Computer Vision, Imaging and Computer Graphics Theory and Applications (VISAPP)},\n  location  = {Malta},\n  year      = {2027},\n  note      = {Accepted and registered}\n}"}
                {:id "sibgrapi-2026"
                 :venue "SIBGRAPI 2026 (WIP Track)"
                 :status "Published"
                 :year "2026"
                 :title "Generalizable and Per-Scene NeRF Architectures under Sparse-View Conditions: A Systematic Benchmarking Methodology"
                 :description "Reproducible benchmark (Docker, 4-fold cross-validation, 3 seeds) of GNT, PixelNeRF, Nerfacto, and Instant-NGP on a 6 GB GPU; in follow-up work, a 5-strategy fine-tuning taxonomy (Full-FT, PFT, BitFit, LoRA) lifted GNT PSNR by +4.6 dB."
                 :paper-url "https://sol.sbc.org.br/index.php/sibgrapi_estendido/article/view/48055"
                 :code-url "https://github.com/Felipe-gsilva/generalizable-nerf-benchmark"
                 :bibtex "@inproceedings{silva2026sibgrapi,\n  author    = {Silva, Felipe Gomes da},\n  title     = {Generalizable and Per-Scene NeRF Architectures under Sparse-View Conditions: A Systematic Benchmarking Methodology},\n  booktitle = {Anais Estendidos do SIBGRAPI (WIP Track)},\n  publisher = {SBC},\n  year      = {2026},\n  url       = {https://sol.sbc.org.br/index.php/sibgrapi_estendido/article/view/48055}\n}"}]
               :initiation
               {:role "Scientific Initiation Researcher — LIPAI / UNESP"
                :period "Oct 2025 — Oct 2026"
                :title "Investigation of Hybrid Approaches for Data Augmentation in Histopathological Images"}}
    :projects {:label "Projects"
               :all-github "All repositories"
               :private-label "private"
               :filters [{:id :all :label "All"}
                         {:id :ai :label "AI & Research"}
                         {:id :systems :label "Systems & DBs"}
                         {:id :product :label "Product"}]
               :items
               [{:id "few-shot-nerfs"
                 :name "Few-Shot NeRFs"
                 :subtitle "Nerfstudio plugins on PyPI"
                 :year "2026"
                 :categories [:ai]
                 :url "https://github.com/Felipe-gsilva/Few-Shot-NeRFs"
                 :description "GNT and PixelNeRF packaged as Nerfstudio plugins (nerfstudio-gnt, nerfstudio-pixelnerf), with test-time adaptation via BitFit and zero-inference-cost weight-merged LoRA."
                 :stack "PyTorch · Nerfstudio · PyPI · BitFit · LoRA"}
                {:id "intrinsics-governance"
                 :name "Intrinsics Governance Playground"
                 :subtitle "LLM alignment · PPGCC/UNESP"
                 :year "2026"
                 :categories [:ai]
                 :url "https://github.com/Felipe-gsilva/Intrinsics-Governance-Playground"
                 :description "Safety alignment of small LLMs via DPO + QLoRA (TRL, PEFT, BitsAndBytes) on hh-rlhf and sparse neuron-level unlearning on TinyLlama-1.1B."
                 :stack "DPO · QLoRA · TRL · PEFT · TinyLlama"}
                {:id "claquete"
                 :name "Claquete"
                 :subtitle "AI recommendation platform"
                 :year "2026"
                 :categories [:product :ai]
                 :url "https://app.claquetefilm.com/"
                 :description "Movie recommendations with FastAPI and PostgreSQL: hybrid search (pgvector + BM25 via ParadeDB) and AI reranking from user preferences and Letterboxd history."
                 :stack "FastAPI · PostgreSQL · pgvector · ParadeDB · BM25"}
                {:id "tableware"
                 :name "TableWare"
                 :subtitle "Columnar database in Rust"
                 :year "2026"
                 :categories [:systems]
                 :url nil
                 :private? true
                 :description "Columnar database engine written in Rust, exploring analytical storage layouts and query execution."
                 :stack "Rust · Columnar Storage · Systems"}
                {:id "gavetadb"
                 :name "GavetaDB"
                 :subtitle "Storage engine in C"
                 :year "2025 —"
                 :categories [:systems]
                 :url "https://github.com/Felipe-gsilva/GavetaDB"
                 :description "Pure C storage engine in development: generic data structures, B-link tree indexing, and test suite with CTest."
                 :stack "C · B-link Tree · CMake · CTest"}
                {:id "chicos"
                 :name "ChicOS"
                 :subtitle "OS simulator in C"
                 :year "2025"
                 :categories [:systems]
                 :url "https://github.com/Felipe-gsilva/ChicOS"
                 :description "Round Robin scheduler, process and memory APIs, semaphores, disk simulation (SSTF/FIFO), and ncurses interface."
                 :stack "C · Round Robin · Semaphores · ncurses"}
                {:id "st3d"
                 :name "ST3D"
                 :subtitle "3D renderer in C with Vulkan"
                 :year "2025"
                 :categories [:systems]
                 :url "https://github.com/Felipe-gsilva/ST3D_project"
                 :description "Low-level 3D rendering pipeline built directly over the Vulkan API with GLFW windowing for mesh rendering."
                 :stack "C · Vulkan · GLFW · Computer Graphics"}]}
    :education {:label "Education"
                :degrees
                [{:id "bsc-unesp"
                  :degree "B.Sc. in Computer Science"
                  :institution "UNESP"
                  :period "2023 — 2026"
                  :detail-label "Thesis:"
                  :detail "Exploration of Neural Radiance Fields (NeRFs) as a Data Augmentation Strategy: A Histopathology Application. Evaluated hybrid GAN-NeRF architectures to mitigate medical data scarcity."}
                 {:id "ppgcc-unesp"
                  :degree "Special Graduate Student — PPGCC (M.Sc.)"
                  :institution "UNESP"
                  :period "2026"
                  :detail-label "Coursework:"
                  :detail "Artificial Neural Networks, Deep Learning, and Distributed Systems."}]}
    :skills {:label "Skills"
             :groups
             [{:id "langs"
               :label "Languages"
               :items "Python, C, C++, JavaScript / TypeScript, Clojure"}
              {:id "backend"
               :label "Backend, Systems & UI"
               :items "FastAPI, REST APIs, Distributed Systems, React, React Native, CMake"}
              {:id "infra"
               :label "Infrastructure & Data"
               :items "SQL, Linux, Docker, PostgreSQL, Redis, Supabase, Cloud Computing, CI/CD"}
              {:id "ai"
               :label "AI & Machine Learning"
               :items "PyTorch, Hugging Face (Transformers, TRL, PEFT), LoRA / QLoRA, DPO, Nerfstudio, OpenCV, OpenAI API, Vector Search (HNSW, pgvector), Sentence-BERT, NumPy, Pandas"}]}
    :community {:label "Community"
                :name "codingferpa"
                :role "Co-creator & Lead Maintainer"
                :period "2024 — Present"
                :url "https://codingferpa.org"
                :description "Tech education community hosting talks, open learning materials, and local meetups."}
    :footer {:left "Felipe Gomes da Silva · São José do Rio Preto"
             :right "ClojureScript · MIT © 2026"
             :top "Top"}}

   "pt"
   {:meta {:title "Felipe Gomes da Silva — Engenheiro de Software & Pesquisador"}
    :topbar {:location "São José do Rio Preto, BR"
             :theme-light "Claro"
             :theme-dark "Escuro"}
    :nav [{:id "top" :label "Perfil"}
          {:id "experience" :label "Experiência"}
          {:id "research" :label "Pesquisa"}
          {:id "projects" :label "Projetos"}
          {:id "education" :label "Formação"}]
    :masthead {:role "Engenheiro de Software · Ciência da Computação, UNESP"
               :copy-hint "copiar"
               :copied-hint "copiado"}
    :profile {:label "Perfil"
              :bio-1 "Engenheiro de Software e estudante de Ciência da Computação (UNESP), com experiência em backend, busca e sistemas orientados a dados (Python, PostgreSQL, Redis, Docker) e integração de IA generativa em produto."
              :bio-2 "Pesquisador em visão computacional no LIPAI/UNESP, com artigos no SIBGRAPI 2026 e VISAPP 2027 sobre Campos de Radiância Neural (NeRFs) e aumento de dados."}
    :experience {:label "Experiência"
                 :span "2024 — Atual"
                 :expand-all "Expandir tudo"
                 :collapse-all "Recolher"
                 :items
                 [{:id "gocache"
                   :title "Desenvolvedor de Software Jr."
                   :company "GoCache"
                   :url "https://gocache.com.br"
                   :period "Nov 2026 — Atual"
                   :summary "Engenharia de software full stack, performance e infraestrutura."
                   :bullets []
                   :stack nil}
                  {:id "vinellu"
                   :title "Engenheiro de Software"
                   :company "Vinellu"
                   :url "https://vinellu.com/"
                   :period "Ago 2025 — Nov 2026"
                   :summary "Reformulou busca em catálogo de 118 mil+ vinhos (~9× menor latência, 4,5s → 300ms; +30% nDCG@10), scanner de rótulos com GPT-4o Vision e plataforma mobile offline-first."
                   :bullets ["Arquitetou uma plataforma móvel de descoberta de vinhos utilizando React Native, Expo e Supabase, adotando Feature-Sliced Design (FSD) e gerenciamento de estado offline-first com React Query."
                             "Desenvolveu um scanner de rótulos baseado em GPT-4o Vision e embeddings para extração automática de metadados, alimentando continuamente o catálogo por crowdsourcing."
                             "Reformulou a busca para um catálogo com mais de 118 mil vinhos utilizando HNSW, Full-Text Search e PGroonga (ranqueamento léxico estilo BM25), reduzindo a latência em aproximadamente 9× (4,5s → 300ms) com aumento de 30% no nDCG@10."
                             "Desenvolveu funcionalidades sociais em tempo real (amizades, curtidas e comentários) utilizando PostgreSQL Triggers, Expo Push e Supabase Realtime."]
                   :stack "React Native · Expo · Supabase · PostgreSQL · PGroonga · HNSW · GPT-4o Vision"}
                  {:id "passagem"
                   :title "Engenheiro de Software"
                   :company "passagemdeonibus.com"
                   :url "https://www.passagemdeonibus.com"
                   :period "Mar 2025 — Jul 2025"
                   :summary "Reduziu o tempo de implantação CI/CD em 58% (12h → 5h) em um site Hugo com mais de 200 mil páginas via segmentação e cache."
                   :bullets ["Otimizou o pipeline de build CI/CD para um site Hugo com mais de 200.000 páginas, reduzindo o tempo de implantação em 58% (de 12h para 5h) através de segmentação e cache de build."]
                   :stack "CI/CD · Hugo · Segmentação · Cache de Build"}
                  {:id "moclojer"
                   :title "Engenheiro de Produto (Full Stack)"
                   :company "moclojer"
                   :url "https://www.moclojer.com"
                   :period "Ago 2024 — Mar 2025"
                   :summary "Backend em Clojure open source (130+ ★ no GitHub), logging por metaprogramação com instrumentação dinâmica de namespaces e sincronização via GitHub Apps."
                   :bullets ["Contribuiu para o moclojer (servidor de mock HTTP/WebSocket open source, 130+ estrelas no GitHub) e construiu serviços de backend usando Clojure e os componentes de Stuart Sierra junto com Redis, LocalStack, Docker e PostgreSQL."
                             "Arquitetou um sistema de logging usando metaprogramação em Clojure, instrumentando namespaces dinamicamente para reduzir código padronizado e melhorar a observabilidade do sistema."
                             "Desenvolveu sincronização contínua de arquivos com repositórios via GitHub Apps, com autenticação automatizada."]
                   :stack "Clojure · Stuart Sierra Component · PostgreSQL · Redis · LocalStack · Docker · GitHub Apps"}]}
    :research {:label "Pesquisa"
               :sublabel "LIPAI / UNESP"
               :lattes-link "Currículo Lattes"
               :paper-link "Artigo"
               :code-link "Código"
               :bibtex-link "BibTeX"
               :copy-bibtex "Copiar"
               :copied-bibtex "Copiado"
               :publications
               [{:id "visapp-2027"
                 :venue "VISAPP 2027, Malta"
                 :status "Aceito e registrado"
                 :year "2026"
                 :title "Exploration of Neural Radiance Fields as a Data Augmentation Strategy: A Histopathology Approach"
                 :description "Avalia Campos de Radiância Neural e abordagens generativas híbridas como estratégia de aumento de dados para mitigar a escassez em bases histopatológicas."
                 :paper-url nil
                 :code-url nil
                 :bibtex "@inproceedings{silva2027visapp,\n  author    = {Silva, Felipe Gomes da},\n  title     = {Exploration of Neural Radiance Fields as a Data Augmentation Strategy: A Histopathology Approach},\n  booktitle = {Proceedings of the International Joint Conference on Computer Vision, Imaging and Computer Graphics Theory and Applications (VISAPP)},\n  location  = {Malta},\n  year      = {2027},\n  note      = {Accepted and registered}\n}"}
                {:id "sibgrapi-2026"
                 :venue "SIBGRAPI 2026 (WIP Track)"
                 :status "Publicado"
                 :year "2026"
                 :title "Generalizable and Per-Scene NeRF Architectures under Sparse-View Conditions: A Systematic Benchmarking Methodology"
                 :description "Benchmark reprodutível (Docker, validação cruzada 4-fold, 3 seeds) de GNT, PixelNeRF, Nerfacto e Instant-NGP em GPU de 6 GB; na continuação, uma taxonomia de 5 estratégias de fine-tuning (Full-FT, PFT, BitFit, LoRA) elevou o PSNR do GNT em +4,6 dB."
                 :paper-url "https://sol.sbc.org.br/index.php/sibgrapi_estendido/article/view/48055"
                 :code-url "https://github.com/Felipe-gsilva/generalizable-nerf-benchmark"
                 :bibtex "@inproceedings{silva2026sibgrapi,\n  author    = {Silva, Felipe Gomes da},\n  title     = {Generalizable and Per-Scene NeRF Architectures under Sparse-View Conditions: A Systematic Benchmarking Methodology},\n  booktitle = {Anais Estendidos do SIBGRAPI (WIP Track)},\n  publisher = {SBC},\n  year      = {2026},\n  url       = {https://sol.sbc.org.br/index.php/sibgrapi_estendido/article/view/48055}\n}"}]
               :initiation
               {:role "Pesquisador de Iniciação Científica — LIPAI / UNESP"
                :period "Out 2025 — Out 2026"
                :title "Investigação de Abordagens Híbridas para Aumento de Dados em Imagens Histopatológicas"}}
    :projects {:label "Projetos"
               :all-github "Todos os repositórios"
               :private-label "privado"
               :filters [{:id :all :label "Todos"}
                         {:id :ai :label "IA & Pesquisa"}
                         {:id :systems :label "Sistemas & DBs"}
                         {:id :product :label "Produto"}]
               :items
               [{:id "few-shot-nerfs"
                 :name "Few-Shot NeRFs"
                 :subtitle "Plugins Nerfstudio no PyPI"
                 :year "2026"
                 :categories [:ai]
                 :url "https://github.com/Felipe-gsilva/Few-Shot-NeRFs"
                 :description "GNT e PixelNeRF como plugins do Nerfstudio (nerfstudio-gnt, nerfstudio-pixelnerf), com adaptação em tempo de teste (BitFit e LoRA com fusão de pesos sem custo de inferência)."
                 :stack "PyTorch · Nerfstudio · PyPI · BitFit · LoRA"}
                {:id "intrinsics-governance"
                 :name "Intrinsics Governance Playground"
                 :subtitle "Alinhamento de LLMs · PPGCC/UNESP"
                 :year "2026"
                 :categories [:ai]
                 :url "https://github.com/Felipe-gsilva/Intrinsics-Governance-Playground"
                 :description "Alinhamento de segurança de LLMs pequenos via DPO + QLoRA (TRL, PEFT, BitsAndBytes) no hh-rlhf e unlearning esparso em nível de neurônio no TinyLlama-1.1B."
                 :stack "DPO · QLoRA · TRL · PEFT · TinyLlama"}
                {:id "claquete"
                 :name "Claquete"
                 :subtitle "Recomendação baseada em IA"
                 :year "2026"
                 :categories [:product :ai]
                 :url "https://app.claquetefilm.com/"
                 :description "Recomendação de filmes com FastAPI e PostgreSQL: busca híbrida (pgvector + BM25 via ParadeDB) e reranqueamento por IA a partir das preferências e do histórico do Letterboxd."
                 :stack "FastAPI · PostgreSQL · pgvector · ParadeDB · BM25"}
                {:id "tableware"
                 :name "TableWare"
                 :subtitle "Banco de dados colunar (Rust)"
                 :year "2026"
                 :categories [:systems]
                 :url nil
                 :private? true
                 :description "Motor de banco de dados colunar em Rust, explorando armazenamento analítico e execução de consultas."
                 :stack "Rust · Armazenamento Colunar · Sistemas"}
                {:id "gavetadb"
                 :name "GavetaDB"
                 :subtitle "Storage engine em C"
                 :year "2025 —"
                 :categories [:systems]
                 :url "https://github.com/Felipe-gsilva/GavetaDB"
                 :description "Storage engine em C puro em desenvolvimento: estruturas de dados genéricas, árvore B-link e testes com CTest."
                 :stack "C · B-link Tree · CMake · CTest"}
                {:id "chicos"
                 :name "ChicOS"
                 :subtitle "Simulador de SO em C"
                 :year "2025"
                 :categories [:systems]
                 :url "https://github.com/Felipe-gsilva/ChicOS"
                 :description "Escalonador Round Robin, API de processos e memória, semáforos e simulação de disco (SSTF/FIFO), com interface ncurses."
                 :stack "C · Round Robin · Semáforos · ncurses"}
                {:id "st3d"
                 :name "ST3D"
                 :subtitle "Renderizador 3D em C com Vulkan"
                 :year "2025"
                 :categories [:systems]
                 :url "https://github.com/Felipe-gsilva/ST3D_project"
                 :description "Pipeline de renderização 3D de baixo nível construído diretamente sobre a API Vulkan com gerenciamento de janelas em GLFW."
                 :stack "C · Vulkan · GLFW · Computação Gráfica"}]}
    :education {:label "Formação"
                :degrees
                [{:id "bsc-unesp"
                  :degree "Bacharelado em Ciência da Computação"
                  :institution "UNESP"
                  :period "2023 — 2026"
                  :detail-label "TCC:"
                  :detail "Explorando Campos de Radiância Neural (NeRFs) como uma Estratégia de Aumento de Dados: Uma Aplicação em Histopatologia. Avaliou arquiteturas híbridas GAN-NeRF para mitigar a escassez de dados médicos."}
                 {:id "ppgcc-unesp"
                  :degree "Aluno Especial — PPGCC (Mestrado)"
                  :institution "UNESP"
                  :period "2026"
                  :detail-label "Disciplinas:"
                  :detail "Redes Neurais Artificiais, Aprendizado Profundo e Sistemas Distribuídos."}]}
    :skills {:label "Habilidades"
             :groups
             [{:id "langs"
               :label "Linguagens"
               :items "Python, C, C++, JavaScript / TypeScript, Clojure"}
              {:id "backend"
               :label "Backend, Sistemas & UI"
               :items "FastAPI, APIs REST, Sistemas Distribuídos, React, React Native, CMake"}
              {:id "infra"
               :label "Infraestrutura & Dados"
               :items "SQL, Linux, Docker, PostgreSQL, Redis, Supabase, Computação em Nuvem, CI/CD"}
              {:id "ai"
               :label "IA & Aprendizado de Máquina"
               :items "PyTorch, Hugging Face (Transformers, TRL, PEFT), LoRA / QLoRA, DPO, Nerfstudio, OpenCV, API da OpenAI, Busca Vetorial (HNSW, pgvector), Sentence-BERT, NumPy, Pandas"}]}
    :community {:label "Comunidade"
                :name "codingferpa"
                :role "Co-criador e mantenedor principal"
                :period "2024 — Presente"
                :url "https://codingferpa.org"
                :description "Comunidade de educação em tecnologia com palestras, materiais abertos e meetups."}
    :footer {:left "Felipe Gomes da Silva · São José do Rio Preto"
             :right "ClojureScript · MIT © 2026"
             :top "Topo"}}})

(defn get-copy [lang]
  (get translations (if (= lang "pt") "pt" "en")))
