package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vv1 implements Runnable {
    public final byte a;
    public final jw1 b;
    public final TLRPC.Chat c;

    public vv1(jw1 jw1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = jw1Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        jw1 jw1Var = this.b;
        switch (b) {
            case 0:
                d51.b0(jw1Var.a).Q(2131623990, 36, on6.a0(null, null, 2131742255, chat.title)).k(true);
                return;
            case 1:
                jw1Var.j(chat);
                return;
            case 2:
                jw1Var.a(chat);
                return;
            default:
                jw1Var.a.Ea(chat);
                return;
        }
    }
}
