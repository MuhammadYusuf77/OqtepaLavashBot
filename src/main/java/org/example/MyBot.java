package org.example;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class MyBot extends TelegramLongPollingBot {

    MyBotService myBotService = new MyBotService();
    @Override
    public void onUpdateReceived(Update update) {

        if(update.hasMessage() && update.getMessage().hasText()) {
            Long chatId = update.getMessage().getChatId();
            String text = update.getMessage().getText();


            if (text.equals("/start")) {
                try {
                    execute(myBotService.menu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDEF5 Yetkazib berish")) {
                try {
                    execute(myBotService.deliver(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("❎ Yo'q")) {
                try {
                    execute(myBotService.deliver(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDEB6 Borib olish")) {
                try {
                    execute(myBotService.getFood(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("⬅\uFE0F Asosiy menu")) {
                try {
                    execute(myBotService.menu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("✅ Ha")) {
                try {
                    execute(myBotService.categories(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

        }
        else if (update.hasCallbackQuery()) {
            CallbackQuery callbackQuery = update.getCallbackQuery();
            String data = callbackQuery.getData();
            Long chatId = callbackQuery.getMessage().getChatId();

            System.out.println(data);

            if(data.equals("buyId")) {
                try {
                    execute(myBotService.buyurtmaBerish(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("filialId")) {
                try {
                    execute(myBotService.filiallar(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if(data.equals("nextFilialId")) {
                try {
                    execute(myBotService.filiallarTwo(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("nextFilial2Id")) {
                try {
                    execute(myBotService.filiallarThree(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("mainmenuId")) {
                try {
                    execute(myBotService.menu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("aboutId")) {
                try {
                    execute(myBotService.aboutUs(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("myorderId")) {
                try {
                    execute(myBotService.myOrders(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("settingsId")) {
                try {
                    execute(myBotService.settings(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("commLangId")) {
                try {
                    execute(myBotService.communicationLang(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("telId")) {
                try {
                    execute(myBotService.telChange(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("cityId")) {
                try {
                    execute(myBotService.cityChange(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }


        }
        else if (update.hasMessage() && update.getMessage().hasContact()) {
            Long chatId = update.getMessage().getChatId();

            try {
                execute(myBotService.menu(chatId));
            } catch (TelegramApiException e) {
                throw new RuntimeException(e);
            }

        }

        else if (update.hasMessage() && update.getMessage().hasLocation()) {
            Long chatId = update.getMessage().getChatId();

            try {
                execute(myBotService.confirmLocation(chatId));
            } catch (TelegramApiException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public String getBotUsername() {
        return "oqtepaofficial_bot";
    }

    @Override
    public String getBotToken() {
        return  "7529684346:AAHnMceA_pcrH0MBjWd9Kv4wczzPflNGZco";
    }
}
