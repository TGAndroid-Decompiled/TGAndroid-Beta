package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xu1 implements Runnable {
    public final byte a;
    public final lv1 b;
    public final TLRPC.Chat c;

    public xu1(lv1 lv1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = lv1Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        lv1 lv1Var = this.b;
        switch (b) {
            case 0:
                b41.b0(lv1Var.a).Q(2131623990, 36, pf6.a0(null, null, 2131742380, chat.title)).k(true);
                return;
            case 1:
                lv1Var.m(chat);
                return;
            case 2:
                lv1Var.a(chat);
                return;
            default:
                lv1Var.a.Aa(chat);
                return;
        }
    }
}
