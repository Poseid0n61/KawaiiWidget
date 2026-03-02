package com.kw

enum class Anim { SHAKE_FALL, WAKE_UP, SUPER_HAPPY, DIZZY, BOUNCE, SPIN_JUMP, SHY, ANGRY, FLOAT_UP, LOVE }
enum class SC { INSTAGRAM, TIKTOK, WHATSAPP, YOUTUBE, SPOTIFY, PHONE, CAMERA, MESSAGES, TWITTER, SNAPCHAT, TELEGRAM, MAPS, CLOCK, CALCULATOR, SETTINGS, NONE }

data class Char(val id:Int, val name:String, val emoji:String, val cat:String, val res:Int, val anim:Anim, val bg:String, val msg:String, val wake:String)

object Data {
    val all = listOf(
        Char(0,"HK Uyuyor","😴","Uyuyan",R.drawable.c00,Anim.WAKE_UP,"#FFF0F5","Zzz 🎀","Hah?! Kim o?!"),
        Char(1,"Cinnamoroll Uyuyor","💤","Uyuyan",R.drawable.c01,Anim.WAKE_UP,"#EFF8FF","Zzz ☁️","Rüyamdaydım..."),
        Char(2,"Purin Uyuyor","🥱","Uyuyan",R.drawable.c02,Anim.WAKE_UP,"#FFFDE7","Zzz 🟡","Bırak uyu!"),
        Char(3,"Melody Uyuyor","🌙","Uyuyan",R.drawable.c03,Anim.WAKE_UP,"#FFF0FA","Zzz 🌸","Günaydın!"),
        Char(4,"Keroppi Uyuyor","🐸","Uyuyan",R.drawable.c04,Anim.WAKE_UP,"#F0FFF0","Zzz 🍃","Kim uyandırdı?!"),
        Char(5,"Kuromi Uyuyor","🖤","Uyuyan",R.drawable.c05,Anim.WAKE_UP,"#2A0A2A","Zzz 💀","Cezasını çeker!"),
        Char(6,"HK Mutlu","😊","Mutlu",R.drawable.c06,Anim.SUPER_HAPPY,"#FFE4F0","Hello! 🎀","YAY! 💗"),
        Char(7,"Cinnamoroll Mutlu","☁️","Mutlu",R.drawable.c07,Anim.BOUNCE,"#DDEEFF","Hiii~ ☁️","Wheee! 🌈"),
        Char(8,"Melody Mutlu","🌸","Mutlu",R.drawable.c08,Anim.SPIN_JUMP,"#FFEBF7","Merhaba! 🌸","Çok mutluyum!"),
        Char(9,"Purin Mutlu","🍮","Mutlu",R.drawable.c09,Anim.BOUNCE,"#FFFACD","Purin~! 🍮","Woof woof!"),
        Char(10,"Keroppi Mutlu","🎵","Mutlu",R.drawable.c10,Anim.BOUNCE,"#E8FFE8","Kero kero!","Ribbit! 🎶"),
        Char(11,"Kuromi Mutlu","💜","Mutlu",R.drawable.c11,Anim.SUPER_HAPPY,"#3D0066","Hmph... 💜","B-beni uyandırma!"),
        Char(12,"HK El Sallıyor","👋","Neşeli",R.drawable.c12,Anim.SHAKE_FALL,"#FFF0F5","Hey! 👋","Yakalandım!"),
        Char(13,"Cinnamoroll Uçuyor","🕊️","Neşeli",R.drawable.c13,Anim.FLOAT_UP,"#E0F0FF","Wheee! 🕊️","Whoops!"),
        Char(14,"Gudetama","🥚","Neşeli",R.drawable.c14,Anim.SHAKE_FALL,"#FFFDE0","...meh 🥚","Bırak beni..."),
        Char(15,"Aggretsuko Kızgın","🤘","Neşeli",R.drawable.c15,Anim.ANGRY,"#3D0000","RAWR! 🤘","DEATH METAL!"),
        Char(16,"HK Aşık","💕","Romantik",R.drawable.c16,Anim.LOVE,"#FFE4E4","Seviyorum 💕","💗💗💗"),
        Char(17,"Melody Aşık","💝","Romantik",R.drawable.c17,Anim.LOVE,"#FFE0F5","Sevgi 💝","Kalbim dolu!"),
        Char(18,"HK Melek","👼","Romantik",R.drawable.c18,Anim.FLOAT_UP,"#FFFFF0","Melek 👼","Gökyüzüne!"),
        Char(19,"HK Prenses","👑","Romantik",R.drawable.c19,Anim.SUPER_HAPPY,"#FFF9F0","Prenses 👑","Majesteleri!"),
        Char(20,"Kuromi Cadı","🔮","Romantik",R.drawable.c20,Anim.SPIN_JUMP,"#200030","Cadı~ 🔮","Büyü yaptım!"),
        Char(21,"HK Kış","❄️","Mevsim",R.drawable.c21,Anim.BOUNCE,"#E8F4FF","Kış 🌨️","Kartopu!"),
        Char(22,"Cinnamoroll Yaz","🌊","Mevsim",R.drawable.c22,Anim.BOUNCE,"#E0FFFF","Yaz! 🏖️","Cowabunga!"),
        Char(23,"HK Sonbahar","🍂","Mevsim",R.drawable.c23,Anim.SPIN_JUMP,"#FFF5E0","Sonbahar 🍂","Hışır hışır!"),
        Char(24,"HK İlkbahar","🌸","Mevsim",R.drawable.c24,Anim.LOVE,"#FFF0F8","İlkbahar! 🌸","Çiçek yağmuru!"),
        Char(25,"HK Halloween","🎃","Mevsim",R.drawable.c25,Anim.DIZZY,"#1A0A00","Boo! 🎃","Trick or treat!"),
        Char(26,"HK Noel","🎄","Mevsim",R.drawable.c26,Anim.LOVE,"#002200","Noel! 🎄","Ho ho ho!"),
        Char(27,"HK DJ","🎧","Cool",R.drawable.c27,Anim.BOUNCE,"#111122","DJ Kitty 🎧","Drop the bass!"),
        Char(28,"Kuromi Rock","🎸","Cool",R.drawable.c28,Anim.ANGRY,"#0A000A","ROCK! 🎸","Encore!"),
        Char(29,"HK Astronot","🚀","Cool",R.drawable.c29,Anim.FLOAT_UP,"#000814","Uzay! 🚀","3-2-1!"),
        Char(30,"HK Pixel","👾","Cool",R.drawable.c30,Anim.DIZZY,"#001100","Pixel 👾","8-BIT!"),
        Char(31,"Twin Stars","⭐","Mutlu",R.drawable.c31,Anim.FLOAT_UP,"#EEE8FF","Kiki Lala! ⭐","Yıldızlara!"),
        Char(32,"HK Doğum Günü","🎂","Mutlu",R.drawable.c32,Anim.LOVE,"#FFF5CC","Doğum günü!","Happy Birthday!"),
        Char(33,"Aggretsuko Mutlu","🎤","Mutlu",R.drawable.c33,Anim.BOUNCE,"#FFE0E8","Retsuko~!","Konser!"),
        Char(34,"Pochacco Uyuyor","🐶","Uyuyan",R.drawable.c34,Anim.WAKE_UP,"#F5F5FF","Zzz 🐾","Hav! Hav!"),
        Char(35,"Pochacco Mutlu","⚽","Mutlu",R.drawable.c35,Anim.SPIN_JUMP,"#EEF5FF","Hav! ⚽","Oynayalım!"),
        Char(36,"Tuxedo Sam","🐧","Uyuyan",R.drawable.c36,Anim.WAKE_UP,"#E8F4FF","Zzz 🎩","Efendim?!"),
        Char(37,"Badtz-Maru","😏","Neşeli",R.drawable.c37,Anim.DIZZY,"#16213E","Heh heh 😏","Planım tuttu!"),
        Char(38,"HK Sporcu","🎽","Neşeli",R.drawable.c38,Anim.SPIN_JUMP,"#E8FFE8","Haydi! 🏃","Goal!"),
        Char(39,"Melody Bahçe","🌷","Neşeli",R.drawable.c39,Anim.SPIN_JUMP,"#FFF5F0","Bahçem! 🌷","Çiçekler!"),
        Char(40,"Cinnamoroll Kahve","☕","Neşeli",R.drawable.c40,Anim.BOUNCE,"#F5EEE0","Kahve! ☕","Slurp!"),
        Char(41,"Melody Yıldız","⭐","Romantik",R.drawable.c41,Anim.SPIN_JUMP,"#FAFFD5","Yıldız! ⭐","Süperstar!"),
        Char(42,"Cinnamoroll Yağmur","🌂","Romantik",R.drawable.c42,Anim.SHY,"#E8F0FF","Yağmur 🌂","Islandım!"),
        Char(43,"Twin Stars Gece","🌙","Romantik",R.drawable.c43,Anim.FLOAT_UP,"#0D0D2B","İyi geceler 🌙","Rüyanda!"),
        Char(44,"HK Gece","🌃","Cool",R.drawable.c44,Anim.SHAKE_FALL,"#050510","Gece 🌃","Gece yarısı!"),
        Char(45,"Cinnamoroll Gökkuşağı","🌈","Mevsim",R.drawable.c45,Anim.FLOAT_UP,"#FAFFFF","Gökkuşağı! 🌈","Pots of gold!"),
        Char(46,"HK Bahçe","🌻","Neşeli",R.drawable.c46,Anim.LOVE,"#FFFDE7","Bahçe! 🌻","Çiçekler açtı!"),
        Char(47,"Keroppi Atlıyor","🐸","Neşeli",R.drawable.c47,Anim.BOUNCE,"#E0FFE0","Hop! 🐸","Boing!"),
        Char(48,"HK Müzik","🎵","Cool",R.drawable.c48,Anim.BOUNCE,"#1A001A","Müzik! 🎵","La la la!"),
        Char(49,"Melody Tatlı","🍰","Mutlu",R.drawable.c49,Anim.LOVE,"#FFF0FA","Tatlı! 🍰","Yum yum!")
    )

    val shortcuts = linkedMapOf(
        SC.INSTAGRAM to "Instagram",SC.TIKTOK to "TikTok",SC.WHATSAPP to "WhatsApp",
        SC.YOUTUBE to "YouTube",SC.SPOTIFY to "Spotify",SC.PHONE to "Telefon",
        SC.CAMERA to "Kamera",SC.MESSAGES to "Mesajlar",SC.TWITTER to "Twitter/X",
        SC.SNAPCHAT to "Snapchat",SC.TELEGRAM to "Telegram",SC.MAPS to "Haritalar",
        SC.CLOCK to "Saat",SC.CALCULATOR to "Hesap Makinesi",SC.SETTINGS to "Ayarlar",
        SC.NONE to "Kisayol Yok"
    )
}
