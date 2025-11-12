package org.example;

import org.glassfish.hk2.api.InstanceLifecycleEvent;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.lang.classfile.ClassFile;
import java.util.ArrayList;
import java.util.List;

public class MyBotService {

    public SendMessage menu  (Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Buyurtma berishni boshlash uchun \uD83D\uDED2 Buyurtma qilish tugmasini bosing\n" +
                " \n" +
                "Shuningdek, aksiyalarni ko'rishingiz va bizning filiallar bilan tanishishingiz mumkin\n" +
                "\n" +
                "Oqtepa Lavash menu");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();

        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83D\uDED2 Buyurtma berish");
        button.setCallbackData("buyId");
        row.add(button);
        rowList.add(row);

        List<InlineKeyboardButton> row1 = new ArrayList<>();

        InlineKeyboardButton button1 = new InlineKeyboardButton();
        button1.setText("ℹ\uFE0F Biz haqimizda");
        button1.setCallbackData("aboutId");
        row1.add(button1);
        rowList.add(row1);

        InlineKeyboardButton button2 = new InlineKeyboardButton();
        button2.setText("\uD83D\uDECD Buyurtmalarim");
        button2.setCallbackData("myorderId");
        row1.add(button2);

        List<InlineKeyboardButton> row2 = new ArrayList<>();

        InlineKeyboardButton button3 = new InlineKeyboardButton();
        button3.setText("\uD83C\uDFD8 Filiallar");
        button3.setCallbackData("filialId");
        row2.add(button3);
        rowList.add(row2);

        List<InlineKeyboardButton> row3 = new ArrayList<>();

        InlineKeyboardButton button4 = new InlineKeyboardButton();
        button4.setText("✍\uFE0F Fikr bildirish");
        button4.setCallbackData("opinionId");
        row3.add(button4);
        rowList.add(row3);

        InlineKeyboardButton button5 = new InlineKeyboardButton();
        button5.setText("⚙\uFE0F Sozlamalar");
        button5.setCallbackData("settingsId");
        row3.add(button5);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage buyurtmaBerish(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Buyurtmani birga joylashtiramizmi? \uD83E\uDD17 \n Buyurtma turini tanlang");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDEF5 Yetkazib berish");
        row.add(button);
        rowList.add(row);

        KeyboardButton button1 = new KeyboardButton();
        button1.setText("\uD83D\uDEB6 Borib olish");
        row.add(button1);

        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("⬅\uFE0F Ortga");
        row1.add(button2);
        rowList.add(row1);

        replyKeyboardMarkup.setKeyboard(rowList);
        replyKeyboardMarkup.setResizeKeyboard(true);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage filiallar(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Bizning filiallarimiz : 99 (1-10)");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("⬅️ Asosiy Menu");
        button.setCallbackData("mainmenuId");
        row.add(button);

        InlineKeyboardButton button1 = new InlineKeyboardButton();
        button1.setText("🏠 Eng yaqin filial");
        button1.setCallbackData("engYaqinId");
        row.add(button1);
        rowList.add(row);

        List<InlineKeyboardButton> row1 = new ArrayList<>();
        InlineKeyboardButton button2 = new InlineKeyboardButton();
        button2.setText("➡️ Keyingi");
        button2.setCallbackData("nextFilialId");
        row1.add(button2);
        rowList.add(row1);

        List<InlineKeyboardButton> row2 = new ArrayList<>();
        InlineKeyboardButton button3 = new InlineKeyboardButton();
        button3.setText("Algoritm");
        button3.setCallbackData("algoritmId");
        row2.add(button3);

        InlineKeyboardButton button4 = new InlineKeyboardButton();
        button4.setText("Andalus");
        button4.setCallbackData("andalusId");
        row2.add(button4);
        rowList.add(row2);

        List<InlineKeyboardButton> row3 = new ArrayList<>();
        InlineKeyboardButton button5 = new InlineKeyboardButton();
        button5.setText("Andijon 1");
        button5.setCallbackData("andijon1Id");
        row3.add(button5);

        InlineKeyboardButton button6 = new InlineKeyboardButton();
        button6.setText("Andijon 2");
        button6.setCallbackData("andijon2Id");
        row3.add(button6);
        rowList.add(row3);

        List<InlineKeyboardButton> row4 = new ArrayList<>();
        InlineKeyboardButton button7 = new InlineKeyboardButton();
        button7.setText("Aviasozlar bozori");
        button7.setCallbackData("aviasozlarId");
        row4.add(button7);

        InlineKeyboardButton button8 = new InlineKeyboardButton();
        button8.setText("Bahodir");
        button8.setCallbackData("bahodirId");
        row4.add(button8);
        rowList.add(row4);

        List<InlineKeyboardButton> row5 = new ArrayList<>();
        InlineKeyboardButton button9 = new InlineKeyboardButton();
        button9.setText("Beruniy");
        button9.setCallbackData("beruniyId");
        row5.add(button9);

        InlineKeyboardButton button10 = new InlineKeyboardButton();
        button10.setText("Beruniy 2");
        button10.setCallbackData("beruniy2Id");
        row5.add(button10);
        rowList.add(row5);

        List<InlineKeyboardButton> row6 = new ArrayList<>();
        InlineKeyboardButton button11 = new InlineKeyboardButton();
        button11.setText("Bodomzor");
        button11.setCallbackData("bodomzorId");
        row6.add(button11);

        InlineKeyboardButton button12 = new InlineKeyboardButton();
        button12.setText("Bodomzor 2");
        button12.setCallbackData("bodomzor2Id");
        row6.add(button12);
        rowList.add(row6);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage filiallarTwo(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Bizning filiallarimiz : 99 (11-20)");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        InlineKeyboardButton button1 = new InlineKeyboardButton();
        button1.setText("⬅️ Asosiy menu");
        button1.setCallbackData("mainmenuId");
        row.add(button1);

        InlineKeyboardButton button2 = new InlineKeyboardButton();
        button2.setText("🏠 Eng yaqin filial");
        button2.setCallbackData("engYaqinId");
        row.add(button2);
        rowList.add(row);

        List<InlineKeyboardButton> row1 = new ArrayList<>();
        InlineKeyboardButton button3 = new InlineKeyboardButton();
        button3.setText("⬅️ Ortga");
        button3.setCallbackData("backId");
        row1.add(button3);

        InlineKeyboardButton button4 = new InlineKeyboardButton();
        button4.setText("➡️ Keyingi");
        button4.setCallbackData("nextFilial2Id");
        row1.add(button4);
        rowList.add(row1);

        List<InlineKeyboardButton> row2 = new ArrayList<>();
        InlineKeyboardButton button5 = new InlineKeyboardButton();
        button5.setText("BO'KA");
        button5.setCallbackData("bokaId");
        row2.add(button5);

        InlineKeyboardButton button6 = new InlineKeyboardButton();
        button6.setText("Chig'atoy");
        button6.setCallbackData("chigatayId");
        row2.add(button6);
        rowList.add(row2);

        List<InlineKeyboardButton> row3 = new ArrayList<>();
        InlineKeyboardButton button7 = new InlineKeyboardButton();
        button7.setText("Chilonzor");
        button7.setCallbackData("chilonzorId");
        row3.add(button7);

        InlineKeyboardButton button8 = new InlineKeyboardButton();
        button8.setText("Chilonzor savdo markazi");
        button8.setCallbackData("chilonzor2Id");
        row3.add(button8);
        rowList.add(row3);

        List<InlineKeyboardButton> row4 = new ArrayList<>();
        InlineKeyboardButton button9 = new InlineKeyboardButton();
        button9.setText("Chilonzor-19");
        button9.setCallbackData("chilonzor3Id");
        row4.add(button9);

        InlineKeyboardButton button10 = new InlineKeyboardButton();
        button10.setText("Chinoz");
        button10.setCallbackData("chinozId");
        row4.add(button10);
        rowList.add(row4);

        List<InlineKeyboardButton> row5 = new ArrayList<>();
        InlineKeyboardButton button11 = new InlineKeyboardButton();
        button11.setText("Chirchiq");
        button11.setCallbackData("chirchiqId");
        row5.add(button11);

        InlineKeyboardButton button12 = new InlineKeyboardButton();
        button12.setText("Cho'pon ota");
        button12.setCallbackData("choponId");
        row5.add(button12);
        rowList.add(row5);

        List<InlineKeyboardButton> row6 = new ArrayList<>();
        InlineKeyboardButton button13 = new InlineKeyboardButton();
        button13.setText("Chorbog'");
        button13.setCallbackData("chorbogId");
        row6.add(button13);

        InlineKeyboardButton button14 = new InlineKeyboardButton();
        button14.setText("Chorsu");
        button14.setCallbackData("chorsuId");
        row6.add(button14);
        rowList.add(row6);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage filiallarThree(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Bizning filiallarimiz : 99 (21-30)");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        InlineKeyboardButton button1 = new InlineKeyboardButton();
        button1.setText("⬅️ Asosiy menu");
        button1.setCallbackData("mainmenuId");
        row.add(button1);

        InlineKeyboardButton button2 = new InlineKeyboardButton();
        button2.setText("🏠 Eng yaqin filial");
        button2.setCallbackData("engYaqinId");
        row.add(button2);
        rowList.add(row);

        List<InlineKeyboardButton> row1 = new ArrayList<>();
        InlineKeyboardButton button3 = new InlineKeyboardButton();
        button3.setText("⬅️ Ortga");
        button3.setCallbackData("backFilial2Id");
        row1.add(button3);

        InlineKeyboardButton button4 = new InlineKeyboardButton();
        button4.setText("➡️ Keyingi");
        button4.setCallbackData("nextFilial3Id");
        row1.add(button4);
        rowList.add(row1);

        List<InlineKeyboardButton> row2 = new ArrayList<>();
        InlineKeyboardButton button5 = new InlineKeyboardButton();
        button5.setText("Chorsu 2");
        button5.setCallbackData("chorsu2Id");
        row2.add(button5);

        InlineKeyboardButton button6 = new InlineKeyboardButton();
        button6.setText("Compass Mall");
        button6.setCallbackData("compassId");
        row2.add(button6);
        rowList.add(row2);

        List<InlineKeyboardButton> row3 = new ArrayList<>();
        InlineKeyboardButton button7 = new InlineKeyboardButton();
        button7.setText("Depo Mall");
        button7.setCallbackData("depoId");
        row3.add(button7);

        InlineKeyboardButton button8 = new InlineKeyboardButton();
        button8.setText("Do'mbirobod");
        button8.setCallbackData("dombirobodId");
        row3.add(button8);
        rowList.add(row3);

        List<InlineKeyboardButton> row4 = new ArrayList<>();
        InlineKeyboardButton button9 = new InlineKeyboardButton();
        button9.setText("Erkin");
        button9.setCallbackData("erkinId");
        row4.add(button9);

        InlineKeyboardButton button10 = new InlineKeyboardButton();
        button10.setText("Farg'ona 1");
        button10.setCallbackData("fargona1Id");
        row4.add(button10);
        rowList.add(row4);

        List<InlineKeyboardButton> row5 = new ArrayList<>();
        InlineKeyboardButton button11 = new InlineKeyboardButton();
        button11.setText("Farg'ona 2");
        button11.setCallbackData("fargona2Id");
        row5.add(button11);

        InlineKeyboardButton button12 = new InlineKeyboardButton();
        button12.setText("Farhod bozori");
        button12.setCallbackData("farhodId");
        row5.add(button12);
        rowList.add(row5);

        List<InlineKeyboardButton> row6 = new ArrayList<>();
        InlineKeyboardButton button13 = new InlineKeyboardButton();
        button13.setText("Feruza");
        button13.setCallbackData("feruzaId");
        row6.add(button13);

        InlineKeyboardButton button14 = new InlineKeyboardButton();
        button14.setText("Food track");
        button14.setCallbackData("foodId");
        row6.add(button14);
        rowList.add(row6);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage deliver(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Eltib berish uchun geo-joylashuvni jo'nating yoki manzilni tanlang");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();

        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDCCD Geo-joylashuvni yuborish");
        button.setRequestLocation(true);
        row.add(button);
        rowList.add(row);

        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button1 = new KeyboardButton();
        button1.setText("⬅\uFE0F Ortga");
        row1.add(button1);
        rowList.add(row1);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage confirmLocation(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Buyurtma qilmoqchi bo'lgan manzilingiz: \n" +
                "Ташкент, Янгихаётский район, массив Йулдош, 4-й квартал, 51\n" +
                "Ushbu manzilni tasdiqlaysizmi?");


        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();

        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("❎ Yo'q");
        row.add(button);
        rowList.add(row);

        KeyboardButton button1 = new KeyboardButton();
        button1.setText("✅ Ha");
        row.add(button1);

        replyKeyboardMarkup.setKeyboard(rowList);
        replyKeyboardMarkup.setResizeKeyboard(true);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage getFood(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Borib olish uchun geo-joylashuvni jo'nating, sizga yaqin bo'lgan filialni aniqlaymiz");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();

        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDCCD Geo-joylashuvni yuborish");
        row.add(button);
        rowList.add(row);

        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button1 = new KeyboardButton();
        button1.setText("⬅\uFE0F Ortga");
        row1.add(button1);
        rowList.add(row1);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage aboutUs(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Biz O‘zbekiston bozorida 12 yildan beri faoliyat yuritamiz va bugungi kunda butun mamlakat bo‘ylab 50 dan ortiq filiallarimiz mavjud. Mazali va to‘yimli taomlar, qulay narxlar, tez yetkazib berish xizmatidan mamnun mijozlar yana va yana bizni tanlamoqda.\n" +
                "\n" +
                "Qaynoqqina va mazali lavashlarimiz, shaurmayu donerlarimiz, gamburger va pitsalarimizdan albatta tatib ko'rishingizni tavsiya qilamiz va buyurtmangizga tovuq go'shtidan yangiliklarimizni qo'shishni unutmang!\n" +
                "\n" +
                "Yetkazib berish xizmati:  +998781500030\n" +
                "Sayt | Facebook | Instagram");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();

        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("⬅\uFE0F Asosiy Menu");
        button.setCallbackData("mainmenuId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage myOrders(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Siz hali hanuz birorta ham buyurtma bermagansiz.");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();

        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("⬅\uFE0F Asosiy menu");
        row.add(button);
        rowList.add(row);

        replyKeyboardMarkup.setKeyboard(rowList);
        replyKeyboardMarkup.setResizeKeyboard(true);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage settings(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Muloqot tili: \uD83C\uDDFA\uD83C\uDDFF O'zbekcha\n" +
                "Telefon: 998946316116\n" +
                "Shahar:Tashkent\n" +
                "\n" +
                "Quyidagilardan birini tanlang");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();

        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("Muloqot tili");
        button.setCallbackData("commLangId");
        row.add(button);
        rowList.add(row);

        InlineKeyboardButton button1 = new InlineKeyboardButton();
        button1.setText("Telefon");
        button1.setCallbackData("telId");
        row.add(button1);

        InlineKeyboardButton button2 = new InlineKeyboardButton();
        button2.setText("Shahar");
        button2.setCallbackData("cityId");
        row.add(button2);

        List<InlineKeyboardButton> row1 = new ArrayList<>();
        InlineKeyboardButton button3 = new InlineKeyboardButton();
        button3.setText("⬅\uFE0F Asosiy menu");
        button3.setCallbackData("mainmenuId");
        row1.add(button3);
        rowList.add(row1);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage communicationLang(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Muloqot tili: \uD83C\uDDFA\uD83C\uDDFF O'zbekcha\n" +
                "Telefon: 998946316116\n" +
                "Shahar:Tashkent\n" +
                "\n" +
                "Quyidagilardan birini tanlang");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();

        List<List<InlineKeyboardButton>> rowList  = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDDFA\uD83C\uDDFF O'zbekcha");
        button.setCallbackData("uzbLangId");
        row.add(button);
        rowList.add(row);

        InlineKeyboardButton button1 = new InlineKeyboardButton();
        button1.setText("\uD83C\uDDF7\uD83C\uDDFA Русский");
        button1.setCallbackData("rusLangId");
        row.add(button1);

        InlineKeyboardButton button2 = new InlineKeyboardButton();
        button2.setText("\uD83C\uDDFA\uD83C\uDDF8 English");
        button2.setCallbackData("engLangId");
        row.add(button2);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage telChange(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Muloqot tili: \uD83C\uDDFA\uD83C\uDDFF O'zbekcha\n" +
                "Telefon: 998946316116\n" +
                "Shahar:Tashkent\n" +
                "\n" +
                "Telefon nomeringizni jo'nating");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();

        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDCDE Share contact");
        button.setRequestContact(true);
        row.add(button);
        rowList.add(row);

        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button1 = new KeyboardButton();
        button1.setText("⬅\uFE0F Ortga");
        row1.add(button1);
        rowList.add(row1);

        replyKeyboardMarkup.setKeyboard(rowList);
        replyKeyboardMarkup.setResizeKeyboard(true);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage cityChange(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Muloqot tili: \uD83C\uDDFA\uD83C\uDDFF O'zbekcha\n" +
                "Telefon: 998946316116\n" +
                "Shahar:Tashkent\n" +
                "\n" +
                "Quyidagilardan birini tanlang");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();

        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("TASHKENT");
        button.setCallbackData("tashkentId");
        row.add(button);
        rowList.add(row);

        List<InlineKeyboardButton> row1 = new ArrayList<>();
        InlineKeyboardButton button1 = new InlineKeyboardButton();
        button1.setText("NUKUS");
        button1.setCallbackData("nukusId");
        row1.add(button1);
        rowList.add(row1);

        List<InlineKeyboardButton> row2 = new ArrayList<>();
        InlineKeyboardButton button2 = new InlineKeyboardButton();
        button2.setText("NAMANGAN");
        button2.setCallbackData("namanganId");
        row2.add(button2);
        rowList.add(row2);

        List<InlineKeyboardButton> row3 = new ArrayList<>();
        InlineKeyboardButton button3 = new InlineKeyboardButton();
        button3.setText("QO'QON");
        button3.setCallbackData("qoqonId");
        row3.add(button3);
        rowList.add(row3);

        List<InlineKeyboardButton> row4 = new ArrayList<>();
        InlineKeyboardButton button4 = new InlineKeyboardButton();
        button4.setText("ANDIJON");
        button4.setCallbackData("andijonId");
        row4.add(button4);
        rowList.add(row4);

        List<InlineKeyboardButton> row5 = new ArrayList<>();
        InlineKeyboardButton button5 = new InlineKeyboardButton();
        button5.setText("FARG'ONA");
        button5.setCallbackData("fargonaId");
        row5.add(button5);
        rowList.add(row5);

        List<InlineKeyboardButton> row6 = new ArrayList<>();
        InlineKeyboardButton button6 = new InlineKeyboardButton();
        button6.setText("SAMARQAND");
        button6.setCallbackData("samarqandId");
        row6.add(button6);
        rowList.add(row6);

        List<InlineKeyboardButton> row7 = new ArrayList<>();
        InlineKeyboardButton button7 = new InlineKeyboardButton();
        button7.setText("G'AZALKENT");
        button7.setCallbackData("gazalkentId");
        row7.add(button7);
        rowList.add(row7);

        List<InlineKeyboardButton> row8 = new ArrayList<>();
        InlineKeyboardButton button8 = new InlineKeyboardButton();
        button8.setText("УРГЕНЧ");
        button8.setCallbackData("urganchId");
        row8.add(button8);
        rowList.add(row8);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage interactiveMenu(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Interaktiv menyu orqali buyurtma bering");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();

        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDF2FInteraktiv menyu\uD83C\uDF2F");
        button.setCallbackData("interactiveId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage categories(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Kategoriyalardan birini tanlang");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        // 1-qator
        List<InlineKeyboardButton> row = new ArrayList<>();
        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("🌃 Tungi Toshkent boksi");
        button.setCallbackData("nightTashkentSetId");
        row.add(button);

        InlineKeyboardButton button2 = new InlineKeyboardButton();
        button2.setText("💸 Kulgili narxlar");
        button2.setCallbackData("funPriceId");
        row.add(button2);
        rowList.add(row);

        // 2-qator
        List<InlineKeyboardButton> row1 = new ArrayList<>();
        InlineKeyboardButton button3 = new InlineKeyboardButton();
        button3.setText("🎁 AKSIYALAR");
        button3.setCallbackData("discountId");
        row1.add(button3);

        InlineKeyboardButton button4 = new InlineKeyboardButton();
        button4.setText("👶 Zumrasha setlari");
        button4.setCallbackData("zumrashaSetsId");
        row1.add(button4);
        rowList.add(row1);

        // 3-qator
        List<InlineKeyboardButton> row2 = new ArrayList<>();
        InlineKeyboardButton button5 = new InlineKeyboardButton();
        button5.setText("🍹 Limonadlar");
        button5.setCallbackData("lemonadesId");
        row2.add(button5);

        InlineKeyboardButton button6 = new InlineKeyboardButton();
        button6.setText("🔗 Duetlar");
        button6.setCallbackData("duetsId");
        row2.add(button6);
        rowList.add(row2);

        // 4-qator
        List<InlineKeyboardButton> row3 = new ArrayList<>();
        InlineKeyboardButton button7 = new InlineKeyboardButton();
        button7.setText("🍱 Barakali setlar");
        button7.setCallbackData("richSetsId");
        row3.add(button7);

        InlineKeyboardButton button8 = new InlineKeyboardButton();
        button8.setText("🌶 Alangali yangiliklar");
        button8.setCallbackData("spicyNewsId");
        row3.add(button8);
        rowList.add(row3);

        // 5-qator
        List<InlineKeyboardButton> row4 = new ArrayList<>();
        InlineKeyboardButton button9 = new InlineKeyboardButton();
        button9.setText("🌯 Lavashlar");
        button9.setCallbackData("lavashId");
        row4.add(button9);

        InlineKeyboardButton button10 = new InlineKeyboardButton();
        button10.setText("🍔 Yangilangan burgerlar");
        button10.setCallbackData("updatedBurgersId");
        row4.add(button10);
        rowList.add(row4);

        // 6-qator
        List<InlineKeyboardButton> row5 = new ArrayList<>();
        InlineKeyboardButton button11 = new InlineKeyboardButton();
        button11.setText("🍔 Burger va Hot-doglar");
        button11.setCallbackData("burgerHotdogId");
        row5.add(button11);

        InlineKeyboardButton button12 = new InlineKeyboardButton();
        button12.setText("🌮 Donarlar");
        button12.setCallbackData("donarId");
        row5.add(button12);
        rowList.add(row5);

        // 7-qator
        List<InlineKeyboardButton> row6 = new ArrayList<>();
        InlineKeyboardButton button13 = new InlineKeyboardButton();
        button13.setText("🍗 Tovuq");
        button13.setCallbackData("chickenId");
        row6.add(button13);

        InlineKeyboardButton button14 = new InlineKeyboardButton();
        button14.setText("🍟 Sneklar");
        button14.setCallbackData("snacksId");
        row6.add(button14);
        rowList.add(row6);

        // 8-qator
        List<InlineKeyboardButton> row7 = new ArrayList<>();
        InlineKeyboardButton button15 = new InlineKeyboardButton();
        button15.setText("🥗 Salatlar");
        button15.setCallbackData("saladsId");
        row7.add(button15);

        InlineKeyboardButton button16 = new InlineKeyboardButton();
        button16.setText("🥤 Ichimliklar");
        button16.setCallbackData("drinksId");
        row7.add(button16);
        rowList.add(row7);

        // 9-qator
        List<InlineKeyboardButton> row8 = new ArrayList<>();
        InlineKeyboardButton button17 = new InlineKeyboardButton();
        button17.setText("🍰 Shirinliklar");
        button17.setCallbackData("dessertsId");
        row8.add(button17);

        InlineKeyboardButton button18 = new InlineKeyboardButton();
        button18.setText("🍅 Souslar");
        button18.setCallbackData("saucesId");
        row8.add(button18);
        rowList.add(row8);

        // 10-qator
        List<InlineKeyboardButton> row9 = new ArrayList<>();
        InlineKeyboardButton button19 = new InlineKeyboardButton();
        button19.setText("💳 Promo-kod");
        button19.setCallbackData("promoCodeId");
        row9.add(button19);
        rowList.add(row9);

        // 11-qator
        List<InlineKeyboardButton> row10 = new ArrayList<>();
        InlineKeyboardButton button20 = new InlineKeyboardButton();
        button20.setText("⬅️ Asosiy menu");
        button20.setCallbackData("mainMenuId");
        row10.add(button20);
        rowList.add(row10);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }



}
