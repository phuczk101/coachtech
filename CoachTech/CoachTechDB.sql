-- =============================================
-- COACHTECH DATABASE (Fresh Schema)
-- Tuong thich voi Entity Java (UC-01 den UC-06)
-- =============================================

IF DB_ID(N'CoachTechDB') IS NOT NULL
BEGIN
    ALTER DATABASE [CoachTechDB] SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE [CoachTechDB];
END
GO

CREATE DATABASE [CoachTechDB];
GO

USE [CoachTechDB];
GO

-- =============================================
-- 1. BANG USERS (PK = email, role: CLIENT/PT/ADMIN)
-- =============================================
CREATE TABLE [dbo].[users] (
    [email]        VARCHAR(150)      NOT NULL PRIMARY KEY,
    [password_hash] VARCHAR(255)     NOT NULL,
    [full_name]     NVARCHAR(100)    NOT NULL,
    [avatar_url]    NVARCHAR(MAX)    NULL,
    [phone]         VARCHAR(20)      NULL,
    [role]          VARCHAR(20)      NOT NULL CONSTRAINT [DF_users_role] DEFAULT ('CLIENT'),
    [status]        VARCHAR(20)      NOT NULL CONSTRAINT [DF_users_status] DEFAULT ('ACTIVE'),
    CONSTRAINT [CHK_users_role] CHECK ([role] IN ('CLIENT', 'PT', 'ADMIN')),
    CONSTRAINT [CHK_users_status] CHECK ([status] IN ('ACTIVE', 'LOCKED'))
);
GO

-- =============================================
-- 2. BANG CLIENT_PROFILES (1-1 voi users, PK = user_email)
-- =============================================
CREATE TABLE [dbo].[client_profiles] (
    [user_email]     VARCHAR(150)   NOT NULL PRIMARY KEY,
    [gender]         VARCHAR(10)    NULL,
    [date_of_birth]  DATE           NULL,
    [height_cm]      DECIMAL(5,2)   NULL,
    [weight_kg]      DECIMAL(5,2)   NULL,
    [goal]           NVARCHAR(100)  NULL,
    [injury_history] NVARCHAR(MAX)  NULL,
    CONSTRAINT [FK_client_profiles_users] FOREIGN KEY ([user_email])
        REFERENCES [dbo].[users] ([email]) ON DELETE CASCADE,
    CONSTRAINT [CHK_client_profiles_gender] CHECK ([gender] IS NULL OR [gender] IN ('MALE', 'FEMALE', 'OTHER'))
);
GO

-- =============================================
-- 3. BANG PASSWORD_RESET_TOKENS (moi them cho UC-03)
-- =============================================
CREATE TABLE [dbo].[password_reset_tokens] (
    [id]          BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
    [email]       VARCHAR(150)          NOT NULL,
    [token]       VARCHAR(200)          NOT NULL UNIQUE,
    [expiry_date] DATETIME2             NOT NULL,
    [used]        BIT                   NOT NULL CONSTRAINT [DF_password_reset_tokens_used] DEFAULT (0),
    CONSTRAINT [FK_password_reset_tokens_users] FOREIGN KEY ([email])
        REFERENCES [dbo].[users] ([email])
);
GO

-- =============================================
-- 4. BANG COURSE_REQUESTS (Client gui yeu cau tham gia khoa hoc den PT)
-- =============================================
CREATE TABLE [dbo].[course_requests] (
    [id]         BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
    [client_email] VARCHAR(150)      NOT NULL,
    [pt_email]     VARCHAR(150)      NOT NULL,
    [message]    NVARCHAR(MAX)       NULL,
    [status]     VARCHAR(20)         NOT NULL CONSTRAINT [DF_course_requests_status] DEFAULT ('PENDING'),
    [created_at] DATETIME2(0)        NOT NULL CONSTRAINT [DF_course_requests_created_at] DEFAULT (SYSDATETIME()),
    CONSTRAINT [FK_course_requests_client] FOREIGN KEY ([client_email]) REFERENCES [dbo].[users] ([email]),
    CONSTRAINT [FK_course_requests_pt]     FOREIGN KEY ([pt_email])     REFERENCES [dbo].[users] ([email]),
    CONSTRAINT [CHK_course_requests_status] CHECK ([status] IN ('PENDING', 'APPROVED', 'REJECTED'))
);
GO

-- =============================================
-- 5. BANG PT_CLIENTS (PT quan ly hoc vien)
-- =============================================
CREATE TABLE [dbo].[pt_clients] (
    [id]         BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
    [pt_email]   VARCHAR(150)         NOT NULL,
    [client_email] VARCHAR(150)      NOT NULL,
    [request_id] BIGINT              NOT NULL,
    [pt_notes]   NVARCHAR(MAX)       NULL,
    [status]     VARCHAR(20)         NOT NULL CONSTRAINT [DF_pt_clients_status] DEFAULT ('ACTIVE'),
    CONSTRAINT [FK_pt_clients_pt]      FOREIGN KEY ([pt_email])      REFERENCES [dbo].[users] ([email]),
    CONSTRAINT [FK_pt_clients_client]  FOREIGN KEY ([client_email])  REFERENCES [dbo].[users] ([email]),
    CONSTRAINT [FK_pt_clients_request] FOREIGN KEY ([request_id])    REFERENCES [dbo].[course_requests] ([id]),
    CONSTRAINT [UQ_pt_clients_request_id] UNIQUE NONCLUSTERED ([request_id]),
    CONSTRAINT [CHK_pt_clients_status] CHECK ([status] IN ('ACTIVE', 'COMPLETED', 'CANCELLED'))
);
GO

-- =============================================
-- 6. BANG EXERCISES (Kho bai tap chung)
-- created_by VARCHAR(150) tham chiếu users.email
-- =============================================
CREATE TABLE [dbo].[exercises] (
    [id]                BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
    [name]              NVARCHAR(150)        NOT NULL,
    [muscle_group]      NVARCHAR(50)         NOT NULL,
    [synergist_muscles] NVARCHAR(150)        NULL,
    [equipment]         NVARCHAR(100)        NULL,
    [instructions]      NVARCHAR(MAX)        NOT NULL,
    [injury_warnings]   NVARCHAR(MAX)        NULL,
    [media_url]         NVARCHAR(MAX)        NULL,
    [created_by]        VARCHAR(150)         NULL,
    CONSTRAINT [FK_exercises_created_by] FOREIGN KEY ([created_by]) REFERENCES [dbo].[users] ([email])
);
GO

-- =============================================
-- 7. BANG WORKOUT_PLANS (Lich tap)
-- owner_client_email, created_by_email VARCHAR(150) tham chieu users.email
-- =============================================
CREATE TABLE [dbo].[workout_plans] (
    [id]               BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
    [title]            NVARCHAR(150)        NOT NULL,
    [description]      NVARCHAR(MAX)        NULL,
    [owner_client_email] VARCHAR(150)      NULL,
    [created_by_email] VARCHAR(150)         NOT NULL,
    [is_template]      BIT                  NOT NULL CONSTRAINT [DF_workout_plans_is_template] DEFAULT (0),
    [custom_columns]   NVARCHAR(MAX)        NULL,
    [start_date]       DATE                 NULL,
    [end_date]         DATE                 NULL,
    CONSTRAINT [FK_workout_plans_owner] FOREIGN KEY ([owner_client_email]) REFERENCES [dbo].[users] ([email]),
    CONSTRAINT [FK_workout_plans_creator] FOREIGN KEY ([created_by_email]) REFERENCES [dbo].[users] ([email]),
    CONSTRAINT [CHK_workout_plans_custom_columns_json] CHECK (
        [custom_columns] IS NULL OR ISJSON([custom_columns]) = 1
    )
);
GO

-- =============================================
-- 8. BANG WORKOUT_PLAN_ITEMS (Dong bai tap trong lich tap)
-- =============================================
CREATE TABLE [dbo].[workout_plan_items] (
    [id]                   BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
    [plan_id]              BIGINT              NOT NULL,
    [exercise_id]          BIGINT              NULL,
    [custom_exercise_name] NVARCHAR(150)       NOT NULL,
    [day_label]            NVARCHAR(50)        NOT NULL,
    [row_order]            INT                 NOT NULL CONSTRAINT [DF_workout_plan_items_row_order] DEFAULT (0),
    [sets]                 NVARCHAR(30)        NULL,
    [reps]                 NVARCHAR(30)        NULL,
    [rest_time]            NVARCHAR(30)        NULL,
    [extra_cells]          NVARCHAR(MAX)       NULL,
    [is_completed]         BIT                 NOT NULL CONSTRAINT [DF_workout_plan_items_is_completed] DEFAULT (0),
    [actual_result]        NVARCHAR(100)       NULL,
    [client_note]          NVARCHAR(MAX)       NULL,
    [pt_feedback]          NVARCHAR(MAX)       NULL,
    CONSTRAINT [FK_workout_items_plan] FOREIGN KEY ([plan_id]) REFERENCES [dbo].[workout_plans] ([id]) ON DELETE CASCADE,
    CONSTRAINT [FK_workout_items_exercise] FOREIGN KEY ([exercise_id]) REFERENCES [dbo].[exercises] ([id]),
    CONSTRAINT [CHK_workout_items_extra_cells_json] CHECK (
        [extra_cells] IS NULL OR ISJSON([extra_cells]) = 1
    )
);
GO

-- =============================================
-- 9. BANG NUTRITION_PLANS (Thuc don dinh duong)
-- =============================================
CREATE TABLE [dbo].[nutrition_plans] (
    [id]              BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
    [title]           NVARCHAR(150)        NOT NULL,
    [description]     NVARCHAR(MAX)        NULL,
    [owner_client_email] VARCHAR(150)      NULL,
    [created_by_email] VARCHAR(150)         NOT NULL,
    [is_template]     BIT                  NOT NULL CONSTRAINT [DF_nutrition_plans_is_template] DEFAULT (0),
    [grid_schema]     NVARCHAR(MAX)        NOT NULL,
    [grid_rows]       NVARCHAR(MAX)        NOT NULL,
    [pt_feedback]     NVARCHAR(MAX)        NULL,
    [start_date]      DATE                 NULL,
    [end_date]        DATE                 NULL,
    CONSTRAINT [FK_nutrition_plans_owner] FOREIGN KEY ([owner_client_email]) REFERENCES [dbo].[users] ([email]),
    CONSTRAINT [FK_nutrition_plans_creator] FOREIGN KEY ([created_by_email]) REFERENCES [dbo].[users] ([email]),
    CONSTRAINT [CHK_nutrition_plans_schema_json] CHECK (ISJSON([grid_schema]) = 1),
    CONSTRAINT [CHK_nutrition_plans_rows_json] CHECK (ISJSON([grid_rows]) = 1)
);
GO

-- =============================================
-- 10. BANG ACCESS_LOGS (Thong ke luot truy cap)
-- =============================================
CREATE TABLE [dbo].[access_logs] (
    [id]          BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
    [user_email]  VARCHAR(150)         NULL,
    [ip_address]  VARCHAR(45)          NULL,
    [endpoint]    VARCHAR(255)         NULL,
    [accessed_at] DATETIME2(0)         NOT NULL CONSTRAINT [DF_access_logs_accessed_at] DEFAULT (SYSDATETIME()),
    CONSTRAINT [FK_access_logs_user] FOREIGN KEY ([user_email]) REFERENCES [dbo].[users] ([email])
);
GO

CREATE NONCLUSTERED INDEX [IX_access_logs_accessed_at]
    ON [dbo].[access_logs] ([accessed_at] ASC);
GO

-- =============================================
-- DU LIEU MAU (Seed Data)
-- =============================================

-- Users (1 Admin, 1 Client, 1 PT)
-- Mat khau mac dinh: 123 (BCrypt se duoc sinh boi Backend, o day luu {noop}123 de demo)
INSERT INTO [dbo].[users] ([email], [password_hash], [full_name], [avatar_url], [phone], [role], [status])
VALUES 
    ('admin@coachtech.vn', '{noop}123', N'Quan Tri Vien He Thong', 'https://i.pravatar.cc/150?img=11', '0901000001', 'ADMIN', 'ACTIVE'),
    ('client@coachtech.vn', '{noop}123', N'Nguyen Van An', 'https://i.pravatar.cc/150?img=12', '0902000002', 'CLIENT', 'ACTIVE'),
    ('pt@coachtech.vn', '{noop}123', N'HLV Tran Minh Tuan', 'https://i.pravatar.cc/150?img=33', '0903000003', 'PT', 'ACTIVE');
GO

-- Client profile (user_id = client@coachtech.vn)
INSERT INTO [dbo].[client_profiles] ([user_email], [gender], [date_of_birth], [height_cm], [weight_kg], [goal], [injury_history])
VALUES 
    ('client@coachtech.vn', 'MALE', '2001-05-15', 173.50, 76.00, N'Giam mo bung, tang coc net toan than', N'Tung dau nhap khop cot tay phai khi day ta nap, khong di ung thuc pham.');
GO

-- Course request & PT-Client (Client id=2 gui yeu cau den PT id=3, da duoc duyet)
INSERT INTO [dbo].[course_requests] ([client_email], [pt_email], [message], [status], [created_at])
VALUES 
    ('client@coachtech.vn', 'pt@coachtech.vn', N'Chao HLV Tuan, minh muon dang ky goi tap 1-1 de giam 6kg mo trong 2 thang toi.', 'APPROVED', '2026-11-20 09:30:00');
GO

INSERT INTO [dbo].[pt_clients] ([pt_email], [client_email], [request_id], [pt_notes], [status])
VALUES 
    ('pt@coachtech.vn', 'client@coachtech.vn', 1, N'Hoc vien moi, can chu y ky thuat khoi dong cot tay truoc cac bai day nguc/vai.', 'ACTIVE');
GO

-- Exercises (10 bai tap, created_by = admin@coachtech.vn)
SET IDENTITY_INSERT [dbo].[exercises] ON;
INSERT INTO [dbo].[exercises] ([id], [name], [muscle_group], [synergist_muscles], [equipment], [instructions], [injury_warnings], [media_url], [created_by])
VALUES 
(1, N'Barbell Bench Press (Day nguc ngang voi don ta)', N'Nguc', N'Vai truoc, Tay sau', N'Ghe phang, Don ta Barbell', 
 N'Nam ngoa tren ghe, hai chan dat chac xuong san. Nam thanh don rong hon vai, ha ta co kiem soat xuong giua nguc roi day man len vi tri ban dau.', 
 N'Khong khoa khop khuyl tay o diem cao nhat; giu cot tay thang de tram dau dau cot tay.', 
 'https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjEx/bench-press.gif', 'admin@coachtech.vn'),

(2, N'Incline Dumbbell Press (Day nguc tren voi ta don)', N'Nguc', N'Vai truoc, Tay sau', N'Ghe doc len 30-45 do, Ta don', 
 N'Dieu chinh ghe doc 30 do, cam ta don day thang len tren nguc tren, ha ta sau de keo gan coc nguc roi lap lai.', 
 N'Tranh de ghe doc qua cao (>45 do) se dong luc nhieu vao coc vai truoc.', 
 'https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjEx/incline-press.gif', 'admin@coachtech.vn'),

(3, N'Lat Pulldown (Keo cap xo truoc)', N'Lung', N'Tay truoc, Vai sau', N'May keo cap', 
 N='Ngoi co dinh duoi dem, nam thanh don rong hon vai. Uot nhat nguc, keo thanh don xuong sat nguc tren boi luc coc xo, sau do tha len cham cham.', 
 N='Khong ngua nguoi qua sau de dung da.', 
 'https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjEx/lat-pulldown.gif', 'admin@coachtech.vn'),

(4, N'Barbell Bent-Over Row (Gap nguoi cho ta don)', N'Lung', N'Lung duoi, Tay truoc, Cau vai', N'Don ta Barbell', 
 N='Gap hong khoang 45 do, giu lung thang tu nhien. Keo thanh ta ve ben buong duoi, siet chat hai bau vai o dinh cao nhat.', 
 N='Tuyet doi khong cong lung duoi de tram thoat vi dia dem.', 
 'https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjEx/barbell-row.gif', 'admin@coachtech.vn'),

(5, N'Barbell Back Squat (Ganh ta don sau vai)', N'Chan', N'Mong, Dui sau, Coc lo (Core)', N'Khuong Squat, Don ta Barbell', 
 N='Dat thanh don len cau vai sau, hai chan rong bang vai. Hit sau gong buong, day hong ra sau va ha nguoi xuong cho toi khi dui song song san, sau do day man dung len.', 
 N='Giu dau goi huong theo mui chan, khong de dau goi chum vao trong.', 
 'https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjEx/squat.gif', 'admin@coachtech.vn'),

(6, N'Romanian Deadlift (RDL - Keo ta don tap dui sau)', N'Chan', N'Mong, Lung duoi', N'Don ta Barbell', 
 N='Cam thanh don dung thang, dau goi hieu chung nhat va co dinh goc goi. Day hong ra sau, ha thanh ta truot sat ong dong cho toi khi cand toi da dui sau roi keo len.', 
 N='Luon giu thanh sat than nguoi, khong day ta ra xa trong tam.', 
 'https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjEx/rdl.gif', 'admin@coachtech.vn'),

(7, N'Dumbbell Shoulder Press (Day voi voi ta don)', N'Vai', N'Tay sau, Cau vai tren', N'Ghe tua thang, Ta don', 
 N='Ngoi thang lung, nang hai qua ta ngang tai. Day thang len qua dau nhung khong de hai qua ta cham nhau, ha xuong co kiem soat.', 
 N='Gong chat coc buong de tram vom lung duoi khi day nap.', 
 'https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjEx/shoulder-press.gif', 'admin@coachtech.vn'),

(8, N'Dumbbell Lateral Raise (Dang ta don tap vai giua)', N'Vai', N'Cau vai', N'Ta don', 
 N='Dung thang, cam ta don hai ben hong. Nang ta sang hai ben cho toi khi canh tay song song voi mat san, khuyl tay hieu gap nhat.', 
 N='Khong nhun cau qua muc; uu tien muc ta vua nhu de cam nhan coc.', 
 'https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjEx/lateral-raise.gif', 'admin@coachtech.vn'),

(9, N'Barbell Bicep Curl (Cuon ta don tap tay truoc)', N'Tay', N'Cang tay', N'Don ta Barbell hoac thanh EZ', 
 N='Dung thang, ep sat khuyl tay vao hai ben suong. Cuon ta len boi luc tay truoc, siet coc o diem cao nhat va ha xuong cham.', 
 N='Khong vom lung hoac da khuyl tay ra phia truoc qua nhieu.', 
 'https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjEx/bicep-curl.gif', 'admin@coachtech.vn'),

(10, N'Plank (Do van giu thang nguoi)', N'Buong', N'Vai, Lung duoi, Mong', N'Tham tap', 
 N='Chong hai khuyl tay vuong goc duoi vai, mui chan cham san. Giu the tan thanh mot duong thang tu dau den got chan, siet chat buong va mong trong thoi gian giu.', 
 N='Khong de hong vom xuong san gay ap luc len that lung.', 
 'https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjEx/plank.gif', 'admin@coachtech.vn');
SET IDENTITY_INSERT [dbo].[exercises] OFF;
GO

-- Workout plans (1 mau he thong, 1 lich PT giao cho client)
SET IDENTITY_INSERT [dbo].[workout_plans] ON;
INSERT INTO [dbo].[workout_plans] ([id], [title], [description], [owner_client_email], [created_by_email], [is_template], [custom_columns], [start_date], [end_date])
VALUES 
(1, N'Mau lich tap Push - Pull - Legs co ban', N'Lich mau chuan cho nguoi moi lam quen voi ta 3 buoi/tuan.', NULL, 'admin@coachtech.vn', 1, N'["Tempo", "RPE"]', NULL, NULL),

(2, N'Lich tap Giam mo - Tang coc (Thang 11-12/2026)', N'Lich ca nhan hoa do HLV Tuan thiet ke rieng cho Nguyen Van An.', 'client@coachtech.vn', 'pt@coachtech.vn', 0, N'["Tempo", "Muc ta muc tieu"]', '2026-11-23', '2026-12-23');
SET IDENTITY_INSERT [dbo].[workout_plans] OFF;
GO

-- Workout plan items
SET IDENTITY_INSERT [dbo].[workout_plan_items] ON;
INSERT INTO [dbo].[workout_plan_items] ([id], [plan_id], [exercise_id], [custom_exercise_name], [day_label], [row_order], [sets], [reps], [rest_time], [extra_cells], [is_completed], [actual_result], [client_note], [pt_feedback])
VALUES 
-- Dòng cho Lịch mẫu (plan_id = 1)
(1, 1, 1, N'Barbell Bench Press (Đẩy ngực ngang với đòn tạ)', N'Buổi 1 - Push (Đẩy)', 1, '3', '10-12', '90s', N'{"Tempo": "3-1-1", "RPE": "7"}', 0, NULL, NULL, NULL),
(2, 1, 3, N'Lat Pulldown (Kéo cáp xô trước)', N'Buổi 2 - Pull (Kéo)', 1, '3', '12', '60s', N'{"Tempo": "2-1-2", "RPE": "7"}', 0, NULL, NULL, NULL),
(3, 1, 5, N'Barbell Back Squat (Gánh tạ đòn sau vai)', N'Buổi 3 - Legs (Chân)', 1, '3', '10', '120s', N'{"Tempo": "3-1-1", "RPE": "8"}', 0, NULL, NULL, NULL),

-- Dòng cho Lịch PT giao cho Client An (plan_id = 2)
(4, 2, 1, N'Barbell Bench Press (Đẩy ngực ngang với đòn tạ)', N'Thứ 2 - Thân trên (Đẩy)', 1, '4', '10-12', '90s', N'{"Tempo": "3-1-1", "Mức tạ mục tiêu": "40kg"}', 1, N'40kg x 10 reps', N'Hiệp cuối hơi mỏi nhưng cổ tay ổn.', N'Tốt lắm em, tuần sau giữ vững form và tăng lên 12 reps nhé.'),
(5, 2, 7, N'Dumbbell Shoulder Press (Đẩy vai với tạ đơn)', N'Thứ 2 - Thân trên (Đẩy)', 2, '3', '12', '60s', N'{"Tempo": "2-0-2", "Mức tạ mục tiêu": "10kg/bên"}', 1, N'10kg x 12 reps', N'Hoàn thành đủ 3 hiệp.', N'Ok em!'),
(6, 2, 5, N'Barbell Back Squat (Gánh tạ đòn sau vai)', N'Thứ 4 - Thân dưới', 1, '4', '8-10', '120s', N'{"Tempo": "3-1-1", "Mức tạ mục tiêu": "50kg"}', 0, NULL, NULL, NULL),
(7, 2, NULL, N'Chạy bộ HIIT trên máy (Bài tự thêm)', N'Thứ 6 - Cardio & Bụng', 1, '1', '20 phút', '0s', N'{"Tempo": "Nhanh-Chậm", "Mức tạ mục tiêu": "Tốc độ 6-11 km/h"}', 0, NULL, NULL, NULL);
SET IDENTITY_INSERT [dbo].[workout_plan_items] OFF;
GO

-- Nutrition plans
SET IDENTITY_INSERT [dbo].[nutrition_plans] ON;
INSERT INTO [dbo].[nutrition_plans] ([id], [title], [description], [owner_client_email], [created_by_email], [is_template], [grid_schema], [grid_rows], [pt_feedback], [start_date], [end_date])
VALUES 
(1, N'Mau thuc don Eat Clean 1800 Kcal', N'Thuc don mau can bang dinh duong cho nguoi di lam.', NULL, 'admin@coachtech.vn', 1,
 N'["Bua an", "Thuc pham", "Khoi luong", "Calo (kcal)", "Protein (g)", "Carbs (g)", "Fat (g)"]',
 N'[
    {"Bua an": "Buoa sang", "Thuc pham": "Yen mach + Sua tuoi khong duong + 2 trung luoc", "Khoi luong": "60g + 200ml + 2 qua", "Calo (kcal)": 450, "Protein (g)": 24, "Carbs (g)": 52, "Fat (g)": 14},
    {"Bua an": "Buoa trua", "Thuc pham": "Com gao lut + Uc ga ap chao + Broc coli xanh", "Khoi luong": "150g + 180g + 150g", "Calo (kcal)": 560, "Protein (g)": 48, "Carbs (g)": 62, "Fat (g)": 10},
    {"Bua an": "Buoa toi", "Thuc pham": "Khoai lang luoc + Phi le ca hoi + Salad rau cu", "Khoi luong": "150g + 150g + 100g", "Calo (kcal)": 520, "Protein (g)": 36, "Carbs (g)": 42, "Fat (g)": 22}
  ]',
 NULL, NULL, NULL),

(2, N'Thuc don Sied mo 1900 Kcal - Nguyen Van An', N'Uu tiên dam cao giu coc, chia 4 bua trong ngay.', 'client@coachtech.vn', 'pt@coachtech.vn', 0,
 N'["Bua an", "Thuc pham", "Khoi luong", "Calo (kcal)", "Protein (g)", "Carbs (g)", "Fat (g)", "Ghi chu"]',
 N'[
    {"Bua an": "Sang (07:30)", "Thuc pham": "Banh mi nguyen cam + 3 long trang & 1 nguyen qua trung", "Khoi luong": "2 lat + 4 trung", "Calo (kcal)": 380, "Protein (g)": 26, "Carbs (g)": 38, "Fat (g)": 11, "Ghi chu": "Uong kem 500ml nuoc loc"},
    {"Bua an": "Trua (12:00)", "Thuc pham": "Com trang + Uc ga nuong + Rau luoc", "Khoi luong": "180g + 200g + 150g", "Calo (kcal)": 610, "Protein (g)": 52, "Carbs (g)": 68, "Fat (g)": 9, "Ghi chu": "Han che nuoc cham nhieu duong"},
    {"Bua an": "Truoc tap (16:30)", "Thuc pham": "Chuoi chinh + 1 muoi Whey Protein", "Khoi luong": "1 qua + 30g", "Calo (kcal)": 230, "Protein (g)": 25, "Carbs (g)": 28, "Fat (g)": 2, "Ghi chu": "An truoc tap 45 phut"},
    {"Bua an": "Toi (19:30)", "Thuc pham": "Thit than bo ap chao + Khoai lang + Dua leo", "Khoi luong": "180g + 150g + 100g", "Calo (kcal)": 540, "Protein (g)": 44, "Carbs (g)": 40, "Fat (g)": 18, "Ghi chu": "Khong an sau 21h"}
  ]',
 N'Tuan dau co gong bam sat luong dam, neu do bua toi co the an them rau xanh hoac 1 hop sua chua khong duong.', '2026-11-23', '2026-12-23');
SET IDENTITY_INSERT [dbo].[nutrition_plans] OFF;
GO

-- Access logs (mau du lieu thong ke)
INSERT INTO [dbo].[access_logs] ([user_email], [ip_address], [endpoint], [accessed_at])
VALUES 
(NULL, '113.161.72.10', '/api/exercises', '2026-11-25 08:15:00'),
('client@coachtech.vn', '113.161.72.10', '/api/auth/login', '2026-11-25 08:16:12'),
('client@coachtech.vn', '113.161.72.10', '/api/workout-plans/my-plans', '2026-11-26 17:45:00'),
('pt@coachtech.vn', '14.169.45.88', '/api/pt/clients', '2026-11-27 09:00:00'),
('admin@coachtech.vn', '127.0.0.1', '/api/admin/statistics', '2026-11-27 10:05:00');
GO

-- =============================================
-- HOAN TAT TAO DATABASE
-- =============================================
PRINT 'CoachTechDB da duoc tao thanh cong!';
PRINT 'Tai khoan mau:';
PRINT '  admin@coachtech.vn / 123 (ADMIN)';
PRINT '  client@coachtech.vn / 123 (CLIENT)';
PRINT '  pt@coachtech.vn / 123 (PT)';
