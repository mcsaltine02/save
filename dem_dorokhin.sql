-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Хост: 127.0.0.1:3306
-- Время создания: Июн 04 2026 г., 01:29
-- Версия сервера: 8.0.30
-- Версия PHP: 7.2.34

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- База данных: `dem_dorokhin`
--

-- --------------------------------------------------------

--
-- Структура таблицы `category`
--

CREATE TABLE `category` (
  `category_id` int NOT NULL,
  `name` varchar(500) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Дамп данных таблицы `category`
--

INSERT INTO `category` (`category_id`, `name`) VALUES
(1, 'Общестроительные материалы'),
(2, 'Стеновые и фасадные материалы'),
(3, 'Сухие строительные смеси и гидроизоляция'),
(4, 'Ручной инструмент'),
(5, 'Защита лица, глаз, головы');

-- --------------------------------------------------------

--
-- Структура таблицы `ed_izmereniya`
--

CREATE TABLE `ed_izmereniya` (
  `ei_id` int NOT NULL,
  `name` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Дамп данных таблицы `ed_izmereniya`
--

INSERT INTO `ed_izmereniya` (`ei_id`, `name`) VALUES
(1, 'шт');

-- --------------------------------------------------------

--
-- Структура таблицы `postavshik`
--

CREATE TABLE `postavshik` (
  `post_id` int NOT NULL,
  `name` varchar(500) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Дамп данных таблицы `postavshik`
--

INSERT INTO `postavshik` (`post_id`, `name`) VALUES
(1, 'М500'),
(2, 'Изостронг'),
(3, 'Knauf'),
(4, 'MixMaster'),
(5, 'ЛСР'),
(6, 'ВОЛМА'),
(7, 'Vinylon'),
(8, 'Павловский завод '),
(9, 'Weber'),
(10, 'Hesler'),
(11, 'Armero'),
(12, 'Wenzo Roma'),
(13, 'KILIMGRIN'),
(14, 'Исток'),
(15, 'RUIZ'),
(16, 'Husqvarna'),
(17, 'Delta');

-- --------------------------------------------------------

--
-- Структура таблицы `proizvoditel`
--

CREATE TABLE `proizvoditel` (
  `proizv_id` int NOT NULL,
  `name` varchar(500) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Дамп данных таблицы `proizvoditel`
--

INSERT INTO `proizvoditel` (`proizv_id`, `name`) VALUES
(1, 'М500'),
(2, 'Изостронг'),
(3, 'Knauf'),
(4, 'MixMaster'),
(5, 'ЛСР'),
(6, 'ВОЛМА'),
(7, 'Vinylon'),
(8, 'Павловский завод \r\n'),
(9, 'Weber'),
(10, 'Hesler'),
(11, 'Armero'),
(12, 'Wenzo Roma'),
(13, 'KILIMGRIN'),
(14, 'Исток'),
(15, 'RUIZ'),
(16, 'Husqvarna'),
(17, 'Delta');

-- --------------------------------------------------------

--
-- Структура таблицы `pvz`
--

CREATE TABLE `pvz` (
  `pvz_id` int NOT NULL,
  `address` varchar(2000) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Дамп данных таблицы `pvz`
--

INSERT INTO `pvz` (`pvz_id`, `address`) VALUES
(1, '420151, г. Лесной, ул. Вишневая, 32'),
(2, '125061, г. Лесной, ул. Подгорная, 8'),
(3, '630370, г. Лесной, ул. Шоссейная, 24'),
(4, '400562, г. Лесной, ул. Зеленая, 32'),
(5, '614510, г. Лесной, ул. Маяковского, 47'),
(6, '410542, г. Лесной, ул. Светлая, 46'),
(7, '620839, г. Лесной, ул. Цветочная, 8'),
(8, '443890, г. Лесной, ул. Коммунистическая, 1'),
(9, '603379, г. Лесной, ул. Спортивная, 46'),
(10, '603721, г. Лесной, ул. Гоголя, 41'),
(11, '410172, г. Лесной, ул. Северная, 13'),
(12, '614611, г. Лесной, ул. Молодежная, 50'),
(13, '454311, г.Лесной, ул. Новая, 19'),
(14, '660007, г.Лесной, ул. Октябрьская, 19'),
(15, '603036, г. Лесной, ул. Садовая, 4'),
(16, '394060, г.Лесной, ул. Фрунзе, 43'),
(17, '410661, г. Лесной, ул. Школьная, 50'),
(18, '625590, г. Лесной, ул. Коммунистическая, 20'),
(19, '625683, г. Лесной, ул. 8 Марта'),
(20, '450983, г.Лесной, ул. Комсомольская, 26'),
(21, '394782, г. Лесной, ул. Чехова, 3'),
(22, '603002, г. Лесной, ул. Дзержинского, 28'),
(23, '450558, г. Лесной, ул. Набережная, 30'),
(24, '344288, г. Лесной, ул. Чехова, 1'),
(25, '614164, г.Лесной,  ул. Степная, 30'),
(26, '394242, г. Лесной, ул. Коммунистическая, 43'),
(27, '660540, г. Лесной, ул. Солнечная, 25'),
(28, '125837, г. Лесной, ул. Шоссейная, 40'),
(29, '125703, г. Лесной, ул. Партизанская, 49'),
(30, '625283, г. Лесной, ул. Победы, 46'),
(31, '614753, г. Лесной, ул. Полевая, 35'),
(32, '426030, г. Лесной, ул. Маяковского, 44'),
(33, '450375, г. Лесной ул. Клубная, 44'),
(34, '625560, г. Лесной, ул. Некрасова, 12'),
(35, '630201, г. Лесной, ул. Комсомольская, 17'),
(36, '190949, г. Лесной, ул. Мичурина, 26');

-- --------------------------------------------------------

--
-- Структура таблицы `roles`
--

CREATE TABLE `roles` (
  `role_id` int NOT NULL,
  `name` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Дамп данных таблицы `roles`
--

INSERT INTO `roles` (`role_id`, `name`) VALUES
(1, 'Администратор'),
(2, 'Менеджер'),
(3, 'Авторизованный клиент'),
(4, 'Неавторизованный клиент');

-- --------------------------------------------------------

--
-- Структура таблицы `status`
--

CREATE TABLE `status` (
  `status_id` int NOT NULL,
  `name` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Дамп данных таблицы `status`
--

INSERT INTO `status` (`status_id`, `name`) VALUES
(1, 'Новый'),
(2, 'Завершен');

-- --------------------------------------------------------

--
-- Структура таблицы `tovar`
--

CREATE TABLE `tovar` (
  `tovar_id` int NOT NULL,
  `articul` varchar(200) NOT NULL,
  `name` varchar(500) NOT NULL,
  `ed_izm` int NOT NULL,
  `price` double NOT NULL,
  `post` int NOT NULL,
  `proizv` int NOT NULL,
  `category` int NOT NULL,
  `sale` int NOT NULL,
  `count` int NOT NULL,
  `description` text NOT NULL,
  `image` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'picture.png'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Дамп данных таблицы `tovar`
--

INSERT INTO `tovar` (`tovar_id`, `articul`, `name`, `ed_izm`, `price`, `post`, `proizv`, `category`, `sale`, `count`, `description`, `image`) VALUES
(1, 'PMEZMH', 'Цемент', 1, 440, 1, 1, 1, 8, 34, 'Цемент Евроцемент М500 Д0 ЦЕМ I 42,5 50 кг', 'PMEZMH.jpg'),
(2, 'BPV4MM', 'Пленка техническая а', 1, 800, 5, 5, 1, 87, 2777, 'Алах в помощь', '1780515661886.png'),
(3, 'JVL42J', 'Пленка техническая', 1, 13.34, 2, 2, 1, 4, 34, 'Пленка техническая полиэтиленовая Изостронг 100 мк 3 м рукав 1,5 м, пог.м', 'JVL42J.jpg'),
(4, 'F895RB', 'Песок строительный', 1, 102, 3, 3, 1, 6, 7, 'Песок строительный 50 кг', 'F895RB.jpg\r'),
(5, '3XBOTN', 'Керамзит фракция', 1, 110, 4, 4, 1, 5, 21, 'Керамзит фракция 10-20 мм 0,05 куб.м', '3XBOTN.jpg\r'),
(6, '3L7RCZ', 'Газобетон', 1, 7400, 5, 5, 2, 2, 20, 'Газобетон ЛСР 100х250х625 мм D400', '3L7RCZ.jpg\r'),
(7, 'S72AM3', 'Пазогребневая плита ', 1, 500, 6, 6, 2, 5, 35, 'Пазогребневая плита ВОЛМА Гидро 667х500х80 мм полнотелая', 'S72AM3.jpg\r'),
(8, '2G3280', 'Угол наружный', 1, 795, 7, 7, 2, 9, 20, 'Угол наружный Vinylon 3050 мм серо-голубой', '2G3280.jpg\r'),
(9, 'MIO8YV', 'Кирпич', 1, 30, 6, 6, 2, 9, 31, 'Кирпич рядовой Боровичи полнотелый М150 250х120х65 мм 1NF', 'MIO8YV.jpg\r'),
(10, 'UER2QD', 'Скоба для пазогребневой плиты', 1, 25, 3, 3, 2, 8, 27, 'Скоба для пазогребневой плиты Knauf С1 120х100 мм', 'UER2QD.jpg\r'),
(11, 'ZR70B4', 'Кирпич', 1, 165, 8, 8, 2, 3, 0, 'Кирпич рядовой силикатный Павловский завод полнотелый М200 250х120х65 мм 1NF', 'picture.png'),
(12, 'LPDDM4', 'Штукатурка гипсовая', 1, 500, 3, 3, 3, 6, 38, 'Штукатурка гипсовая Knauf Ротбанд 30 кг', 'picture.png'),
(13, 'LQ48MW', 'Штукатурка гипсовая', 1, 462, 9, 9, 3, 6, 33, 'Штукатурка гипсовая Knauf МП-75 машинная 30 кг', 'picture.png'),
(14, 'O43COU', 'Шпаклевка', 1, 750, 6, 6, 3, 1, 16, 'Шпаклевка полимерная Weber.vetonit LR + для сухих помещений белая 20 кг', 'picture.png'),
(15, 'M26EXW', 'Клей для плитки, керамогранита и камня', 1, 340, 3, 3, 3, 8, 0, 'Клей для плитки, керамогранита и камня Крепс Усиленный серый (класс С1) 25 кг', 'picture.png'),
(16, 'K0YACK', 'Смесь цементно-песчаная', 1, 160, 4, 4, 3, 8, 19, 'Смесь цементно-песчаная (ЦПС) 300 по ТУ MixMaster Универсал 25 кг', 'picture.png'),
(17, 'ASPXSG', 'Ровнитель', 1, 711, 9, 9, 3, 10, 20, 'Ровнитель (наливной пол) финишный Weber.vetonit 4100 самовыравнивающийся высокопрочный 20 кг', 'picture.png'),
(18, 'ZKQ5FF', 'Лезвие для ножа ', 1, 65, 10, 10, 4, 6, 6, 'Лезвие для ножа Hesler 18 мм прямое (10 шт.)', 'picture.png'),
(19, '4WZEOT', 'Лезвие для ножа ', 1, 110, 11, 11, 4, 6, 17, 'Лезвие для ножа Armero 18 мм прямое (10 шт.)', 'picture.png'),
(20, '4JR1HN', 'Шпатель', 1, 26, 10, 10, 4, 6, 7, 'Шпатель малярный 100 мм с пластиковой ручкой', 'picture.png'),
(21, 'Z3XFSP', 'Нож строительный ', 1, 63, 10, 10, 4, 8, 5, 'Нож строительный Hesler 18 мм с ломающимся лезвием пластиковый корпус', 'picture.png'),
(22, 'I6MH89', 'Валик', 1, 326, 12, 12, 4, 12, 3, 'Валик Wenzo Roma полиакрил 250 мм ворс 18 мм для красок грунтов и антисептиков на водной основе с рукояткой', 'picture.png'),
(23, '83M5ME', 'Кисть', 1, 122, 11, 11, 4, 9, 26, 'Кисть плоская смешанная щетина 100х12 мм для красок и антисептиков на водной основе', 'picture.png'),
(24, '61PGH3', 'Очки защитные', 1, 184, 13, 13, 5, 6, 25, 'Очки защитные Delta Plus KILIMANDJARO (KILIMGRIN) открытые с прозрачными линзами', 'picture.png'),
(25, 'GN6ICZ', 'Каска защитная ', 1, 154, 14, 14, 5, 15, 8, 'Каска защитная Исток (КАС001О) оранжевая', 'picture.png'),
(26, 'Z3LO0U', 'Очки защитные ', 1, 228, 15, 15, 5, 9, 11, 'Очки защитные Delta Plus RUIZ (RUIZ1VI) закрытые с прозрачными линзами', 'picture.png'),
(27, 'QHNOKR', 'Маска защитная', 1, 251, 14, 14, 5, 2, 22, 'Маска защитная Исток (ЩИТ001) ударопрочная и термостойкая', 'picture.png'),
(28, 'EQ6RKO', 'Подшлемник', 1, 36, 16, 16, 5, 17, 22, 'Подшлемник для каски одноразовый', 'picture.png'),
(29, '81F1WG', 'Каска защитная', 1, 1500, 17, 17, 5, 2, 13, 'Каска защитная Delta Plus BASEBALL DIAMOND V UP (DIAM5UPBCFLBS) белая', 'picture.png'),
(30, '0YGHZ7', 'Очки защитные ', 1, 700, 16, 16, 5, 9, 36, 'Очки защитные Husqvarna Clear (5449638-01) открытые с прозрачными линзами', 'picture.png'),
(36, 'куп', 'укп', 1, 364, 2, 5, 3, 435, 345, '', 'picture.png');

-- --------------------------------------------------------

--
-- Структура таблицы `users`
--

CREATE TABLE `users` (
  `user_id` int NOT NULL,
  `role` int NOT NULL,
  `name` varchar(500) NOT NULL,
  `email` varchar(255) NOT NULL,
  `password` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Дамп данных таблицы `users`
--

INSERT INTO `users` (`user_id`, `role`, `name`, `email`, `password`) VALUES
(1, 1, 'Ворсин Петр Евгеньевич', '94d5ous@gmail.com', 'uzWC67'),
(2, 1, 'Старикова Елена Павловна', 'uth4iz@mail.com', '2L6KZG'),
(3, 1, 'Одинцов Серафим Артёмович', 'yzls62@outlook.com', 'JlFRCZ'),
(4, 2, 'Степанов Михаил Артёмович', '1diph5e@tutanota.com', '8ntwUp'),
(5, 2, 'Ворсин Петр Евгеньевич', 'tjde7c@yahoo.com', 'YOyhfR'),
(6, 2, 'Старикова Елена Павловна', 'wpmrc3do@tutanota.com', 'RSbvHv'),
(7, 3, 'Михайлюк Анна Вячеславовна', '5d4zbu@tutanota.com', 'rwVDh9'),
(8, 3, 'Ситдикова Елена Анатольевна', 'ptec8ym@yahoo.com', 'LdNyos'),
(9, 3, 'Никифорова Весения Николаевна', '1qz4kw@mail.com', 'gynQMT'),
(10, 3, 'Сазонов Руслан Германович', '4np6se@mail.com', 'AtnDjr');

-- --------------------------------------------------------

--
-- Структура таблицы `zakaz`
--

CREATE TABLE `zakaz` (
  `zakaz_id` int NOT NULL,
  `zakaz_date` date NOT NULL,
  `dostavka_date` date NOT NULL,
  `pvz` int NOT NULL,
  `client` int NOT NULL,
  `code` int NOT NULL,
  `status` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Дамп данных таблицы `zakaz`
--

INSERT INTO `zakaz` (`zakaz_id`, `zakaz_date`, `dostavka_date`, `pvz`, `client`, `code`, `status`) VALUES
(1, '2025-02-27', '2025-04-20', 1, 7, 901, 2),
(2, '2024-09-28', '2025-04-21', 11, 8, 902, 2),
(3, '2025-03-21', '2025-04-22', 2, 9, 903, 2),
(4, '2025-02-20', '2025-04-23', 11, 10, 904, 2),
(5, '2025-03-17', '2025-04-24', 2, 7, 905, 2),
(6, '2025-03-01', '2025-04-25', 15, 8, 906, 2),
(7, '2025-02-28', '2025-04-26', 3, 9, 907, 2),
(8, '2025-03-31', '2025-04-27', 19, 10, 908, 1),
(9, '2025-04-02', '2025-04-28', 5, 9, 909, 1),
(10, '2025-04-03', '2025-04-29', 19, 10, 910, 1),
(11, '2026-06-04', '2026-06-11', 2, 9, 967, 2);

-- --------------------------------------------------------

--
-- Структура таблицы `zakaz_articul`
--

CREATE TABLE `zakaz_articul` (
  `zart_id` int NOT NULL,
  `zakaz_id` int NOT NULL,
  `tovar` int NOT NULL,
  `count` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Дамп данных таблицы `zakaz_articul`
--

INSERT INTO `zakaz_articul` (`zart_id`, `zakaz_id`, `tovar`, `count`) VALUES
(1, 1, 1, 2),
(2, 1, 2, 2),
(3, 2, 3, 1),
(4, 2, 4, 1),
(5, 3, 5, 10),
(6, 3, 6, 10),
(7, 4, 7, 5),
(8, 4, 8, 4),
(9, 5, 9, 2),
(10, 5, 10, 2),
(11, 6, 11, 1),
(12, 6, 12, 1),
(13, 7, 13, 10),
(14, 7, 14, 10),
(15, 8, 15, 5),
(16, 8, 16, 4),
(17, 9, 17, 5),
(18, 9, 18, 1),
(19, 10, 19, 5),
(20, 10, 20, 5);

--
-- Индексы сохранённых таблиц
--

--
-- Индексы таблицы `category`
--
ALTER TABLE `category`
  ADD PRIMARY KEY (`category_id`);

--
-- Индексы таблицы `ed_izmereniya`
--
ALTER TABLE `ed_izmereniya`
  ADD PRIMARY KEY (`ei_id`);

--
-- Индексы таблицы `postavshik`
--
ALTER TABLE `postavshik`
  ADD PRIMARY KEY (`post_id`);

--
-- Индексы таблицы `proizvoditel`
--
ALTER TABLE `proizvoditel`
  ADD PRIMARY KEY (`proizv_id`);

--
-- Индексы таблицы `pvz`
--
ALTER TABLE `pvz`
  ADD PRIMARY KEY (`pvz_id`);

--
-- Индексы таблицы `roles`
--
ALTER TABLE `roles`
  ADD PRIMARY KEY (`role_id`);

--
-- Индексы таблицы `status`
--
ALTER TABLE `status`
  ADD PRIMARY KEY (`status_id`);

--
-- Индексы таблицы `tovar`
--
ALTER TABLE `tovar`
  ADD PRIMARY KEY (`tovar_id`),
  ADD KEY `ed_izm` (`ed_izm`),
  ADD KEY `post` (`post`),
  ADD KEY `proizv` (`proizv`),
  ADD KEY `category` (`category`);

--
-- Индексы таблицы `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`user_id`),
  ADD KEY `role` (`role`);

--
-- Индексы таблицы `zakaz`
--
ALTER TABLE `zakaz`
  ADD PRIMARY KEY (`zakaz_id`),
  ADD KEY `client` (`client`),
  ADD KEY `pvz` (`pvz`),
  ADD KEY `status` (`status`);

--
-- Индексы таблицы `zakaz_articul`
--
ALTER TABLE `zakaz_articul`
  ADD PRIMARY KEY (`zart_id`),
  ADD KEY `tovar` (`tovar`),
  ADD KEY `zakaz_id` (`zakaz_id`);

--
-- AUTO_INCREMENT для сохранённых таблиц
--

--
-- AUTO_INCREMENT для таблицы `category`
--
ALTER TABLE `category`
  MODIFY `category_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT для таблицы `ed_izmereniya`
--
ALTER TABLE `ed_izmereniya`
  MODIFY `ei_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT для таблицы `postavshik`
--
ALTER TABLE `postavshik`
  MODIFY `post_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=18;

--
-- AUTO_INCREMENT для таблицы `proizvoditel`
--
ALTER TABLE `proizvoditel`
  MODIFY `proizv_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=18;

--
-- AUTO_INCREMENT для таблицы `pvz`
--
ALTER TABLE `pvz`
  MODIFY `pvz_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=37;

--
-- AUTO_INCREMENT для таблицы `roles`
--
ALTER TABLE `roles`
  MODIFY `role_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT для таблицы `status`
--
ALTER TABLE `status`
  MODIFY `status_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT для таблицы `tovar`
--
ALTER TABLE `tovar`
  MODIFY `tovar_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=37;

--
-- AUTO_INCREMENT для таблицы `users`
--
ALTER TABLE `users`
  MODIFY `user_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT для таблицы `zakaz`
--
ALTER TABLE `zakaz`
  MODIFY `zakaz_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT для таблицы `zakaz_articul`
--
ALTER TABLE `zakaz_articul`
  MODIFY `zart_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- Ограничения внешнего ключа сохраненных таблиц
--

--
-- Ограничения внешнего ключа таблицы `tovar`
--
ALTER TABLE `tovar`
  ADD CONSTRAINT `tovar_ibfk_1` FOREIGN KEY (`ed_izm`) REFERENCES `ed_izmereniya` (`ei_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  ADD CONSTRAINT `tovar_ibfk_2` FOREIGN KEY (`post`) REFERENCES `postavshik` (`post_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  ADD CONSTRAINT `tovar_ibfk_3` FOREIGN KEY (`proizv`) REFERENCES `proizvoditel` (`proizv_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  ADD CONSTRAINT `tovar_ibfk_4` FOREIGN KEY (`category`) REFERENCES `category` (`category_id`) ON DELETE RESTRICT ON UPDATE RESTRICT;

--
-- Ограничения внешнего ключа таблицы `users`
--
ALTER TABLE `users`
  ADD CONSTRAINT `users_ibfk_1` FOREIGN KEY (`role`) REFERENCES `roles` (`role_id`) ON DELETE RESTRICT ON UPDATE RESTRICT;

--
-- Ограничения внешнего ключа таблицы `zakaz`
--
ALTER TABLE `zakaz`
  ADD CONSTRAINT `zakaz_ibfk_1` FOREIGN KEY (`client`) REFERENCES `users` (`user_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  ADD CONSTRAINT `zakaz_ibfk_2` FOREIGN KEY (`pvz`) REFERENCES `pvz` (`pvz_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  ADD CONSTRAINT `zakaz_ibfk_3` FOREIGN KEY (`status`) REFERENCES `status` (`status_id`) ON DELETE RESTRICT ON UPDATE RESTRICT;

--
-- Ограничения внешнего ключа таблицы `zakaz_articul`
--
ALTER TABLE `zakaz_articul`
  ADD CONSTRAINT `zakaz_articul_ibfk_1` FOREIGN KEY (`tovar`) REFERENCES `tovar` (`tovar_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  ADD CONSTRAINT `zakaz_articul_ibfk_2` FOREIGN KEY (`zakaz_id`) REFERENCES `zakaz` (`zakaz_id`) ON DELETE RESTRICT ON UPDATE RESTRICT;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
