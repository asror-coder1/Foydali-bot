package foydali_uz;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class MyBot extends TelegramLongPollingBot {
    @Override
    public void onUpdateReceived(Update update) {



        if (update.hasMessage() && update.getMessage().hasText()) {
            String messageText = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();

            if (messageText.equals("/start")) {
                sendMsg(chatId, "Salom! Siz test botga kirdingiz. /test buyrug'ini yuboring.");
            } else if (messageText.equals("/test")) {
                sendMsg(chatId, "Savol: 5 + 3 = ?");
            } else if (messageText.equals("8")) {
                sendMsg(chatId, "To‘g‘ri javob! 🎉");
            } else {
                sendMsg(chatId, "Xato javob. Qayta urinib ko‘ring.");
            }
        }
    }



    public void sendMsg(long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(String.valueOf(chatId));
        message.setText(text);

        try {
            execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }


    @Override
    public String getBotUsername() {
        return "jamoauserBot";
    }

    @Override
    public String getBotToken() {
        return "8291508337:AAEGVzClKodXEAk0GIY1jne--iivlXZbEfs";
    }
}
