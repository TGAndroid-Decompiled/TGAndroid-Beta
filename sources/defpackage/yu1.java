package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yu1 implements Runnable {
    public final byte a;
    public final mv1 b;
    public final TLRPC.Chat c;

    public yu1(mv1 mv1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = mv1Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        mv1 mv1Var = this.b;
        switch (b) {
            case 0:
                c41.b0(mv1Var.a).Q(2131623990, 36, qf6.a0(null, null, 2131742377, chat.title)).k(true);
                return;
            case 1:
                mv1Var.m(chat);
                return;
            case 2:
                mv1Var.a(chat);
                return;
            default:
                mv1Var.a.Aa(chat);
                return;
        }
    }
}
