package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yt1 implements Runnable {
    public final byte a;
    public final mu1 b;
    public final TLRPC.Chat c;

    public yt1(mu1 mu1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = mu1Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        mu1 mu1Var = this.b;
        switch (b) {
            case 0:
                e31.b0(mu1Var.a).Q(2131623990, 36, sc6.a0(null, null, 2131742459, chat.title)).k(true);
                return;
            case 1:
                mu1Var.n(chat);
                return;
            case 2:
                mu1Var.a(chat);
                return;
            default:
                mu1Var.a.Aa(chat);
                return;
        }
    }
}
