package defpackage;

import org.telegram.tgnet.TLRPC;
public final class w5b implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final qh7 d;
    public final dg2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public w5b(TLRPC.Document document, int i, qh7 qh7Var, dg2 dg2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = qh7Var;
        this.e = dg2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        dg2 dg2Var = this.e;
        qh7 qh7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                gx3.q(i).a(mk4.t(null, document), qh7Var, dg2Var);
                mk4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                gx3.q(i).a(mk4.t(null, document), qh7Var, dg2Var);
                mk4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
