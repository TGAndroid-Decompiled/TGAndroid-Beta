package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xk7 implements Runnable {
    public final byte a;
    public final ep7 b;
    public final TLRPC.Chat c;

    public xk7(ep7 ep7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.getNotificationCenter().k(93, chat);
                return;
            case 1:
                ep7Var.E(chat.id, true);
                return;
            case 2:
                ep7Var.getNotificationCenter().k(93, chat);
                return;
            case 3:
                ep7Var.getNotificationCenter().k(326, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                ep7Var.i5(null);
                ep7Var.getNotificationCenter().k(354, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                ep7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                ep7Var.g(chat);
                return;
        }
    }
}
