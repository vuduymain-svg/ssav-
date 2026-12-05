package com.example.model

/**
 * Catalog of 16 Relics (13 Rare, and 3 Epic: Binh Đoàn Vệ Binh, Đệ Tử Bóng Đêm, Dinner Invitation).
 * Every relic has Vietnamese localization, full gameplay implementation, and custom hexagonal artwork.
 */
object RelicCatalog {
    val all: List<RelicTemplate> = listOf(
        RelicTemplate(
            id = "R0037",
            name = "Anh Hùng Ca",
            rarity = Rarity.RARE,
            description = "Khi ta được triệu hồi, tạo trên tay 1 lá Trí Dũng Song Toàn. Lá bài đó có 3 tiêu hao."
        ),
        RelicTemplate(
            id = "R0052",
            name = "Băng Cầu",
            rarity = Rarity.RARE,
            description = "Khi ta được triệu hồi, ban vật phẩm Sử Thi cho 3 lá bài ngẫu nhiên trong bộ bài."
        ),
        RelicTemplate(
            id = "R0017",
            name = "Bão Tố Luden",
            rarity = Rarity.RARE,
            description = "Tất cả bài phép và kỹ năng đồng minh gây thêm 1 sát thương.",
            spellSkillDamageBonus = 1
        ),
        RelicTemplate(
            id = "R0003",
            name = "Búa Chiến Caulfield",
            rarity = Rarity.RARE,
            description = "+2|+1.",
            bonusPower = 2,
            bonusHealth = 1
        ),
        RelicTemplate(
            id = "R0041",
            name = "Chiếc Lá Nương Bóng Greenglade",
            rarity = Rarity.RARE,
            description = "Hỗ Trợ: Ban Huyền Ảo cho 1 đồng minh được ta hỗ trợ.",
            grantedKeyword = Keyword.SUPPORT
        ),
        RelicTemplate(
            id = "R0050",
            name = "Cung Phong Linh",
            rarity = Rarity.RARE,
            description = "Trinh Sát.\nKết Thúc Vòng Đấu: Tráo ta vào bộ bài của ngươi.",
            grantedKeyword = Keyword.SCOUT
        ),
        RelicTemplate(
            id = "R0169",
            name = "Dấu Ấn Máu",
            rarity = Rarity.RARE,
            description = "Khi ngươi sử dụng 1 đồng minh khác, gây 1 sát thương lên đồng minh đó và ban cho ta +1|+1."
        ),
        RelicTemplate(
            id = "R0053",
            name = "Dấu Ấn Yêu Nữ",
            rarity = Rarity.RARE,
            description = "+1|+1 và triệu hồi 1 Yêu Linh ngẫu nhiên khi ta tiêu diệt 1 bài quân.",
            bonusPower = 1,
            bonusHealth = 1
        ),
        RelicTemplate(
            id = "R0170",
            name = "Đẩy Sức Mạnh",
            rarity = Rarity.RARE,
            description = "Đồng minh có Khí Lực.",
            alliesGrantedKeywords = setOf(Keyword.IMPACT),
            alliesImpactStacks = 1
        ),
        RelicTemplate(
            id = "R0001",
            name = "Di Sản Crownguard",
            rarity = Rarity.RARE,
            description = "Khi ta thăng cấp, Tiến Công.",
            levelUpRally = true
        ),
        RelicTemplate(
            id = "R0040",
            name = "Gươm Truy Tung",
            rarity = Rarity.RARE,
            description = "Khi ta được triệu hồi, ta Ra Đòn lên kẻ địch Yếu Nhất.",
            strikeWeakestOnSummon = true
        ),
        RelicTemplate(
            id = "R0011",
            name = "Huy Hiệu Của Kẻ Lừa Đảo",
            rarity = Rarity.RARE,
            description = "Khi ta thăng cấp, tạo trên tay 1 bản sao bài phép anh hùng của ta. Lá bài đó có 0 tiêu hao trong vòng này."
        ),
        RelicTemplate(
            id = "R0020",
            name = "Kế Đối Phó Của Đại Tướng",
            rarity = Rarity.RARE,
            description = "Bắt Đầu Vòng Đấu: Tạo trên tay 1 bản sao Phù Du của ta.",
            createChampionSpellRoundStart = true
        ),
        RelicTemplate(
            id = "R0159",
            name = "Binh Đoàn Vệ Binh",
            rarity = Rarity.EPIC,
            description = "Lá Chắn\nNếu ta nhận sát thương và sống sót, ban cho ta +3|+3 và một đặc điểm ngẫu nhiên.",
            grantedKeyword = Keyword.BARRIER
        ),
        RelicTemplate(
            id = "R0060",
            name = "Đệ Tử Bóng Đêm",
            rarity = Rarity.EPIC,
            description = "Ta được giảm 1 tiêu hao với mỗi đồng minh trên bàn.\nXuất Trận: Gây 3 sát thương lên tất cả đồng minh khác."
        ),
        RelicTemplate(
            id = "R0190",
            name = "Dinner Invitation",
            rarity = Rarity.EPIC,
            description = "+0|+2 • Thư mời dự tiệc tối\nPlay (Khi đánh ra từ tay): Triệu hồi ngẫu nhiên 1 tùy tùng Crimson và tạo 1 lá Huyết Thuật trên tay.",
            bonusHealth = 2
        )
    )
}
