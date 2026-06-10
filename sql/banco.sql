CREATE TABLE `Usuarios` (
                            `id` bigint NOT NULL AUTO_INCREMENT,
                            `nome` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
                            `cpf` varchar(11) COLLATE utf8mb4_unicode_ci NOT NULL,
                            `cargo` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
                            `matricula` int NOT NULL,
                            `login` tinyint DEFAULT '0',
                            PRIMARY KEY (`id`),
                            UNIQUE KEY `cpf` (`cpf`)
                                UNIQUE KEY `matricula` (`matricula`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE `Acessos` (
                           `id` bigint NOT NULL AUTO_INCREMENT,
                           `usuario_id` bigint NOT NULL,
                           `data` date NOT NULL,
                           `entrada` time NOT NULL,
                           `saida` time DEFAULT NULL,
                           PRIMARY KEY (`id`),
                           KEY `usuario_id` (`usuario_id`),
                           CONSTRAINT `acessos_ibfk_1` FOREIGN KEY (`usuario_id`) REFERENCES `Usuarios` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

