package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zwa implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final ab7 d;
    public final yd2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public zwa(TLRPC.Document document, int i, ab7 ab7Var, yd2 yd2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = ab7Var;
        this.e = yd2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        yd2 yd2Var = this.e;
        ab7 ab7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                kt3.q(i).a(wf4.s(null, document), ab7Var, yd2Var);
                wf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                kt3.q(i).a(wf4.s(null, document), ab7Var, yd2Var);
                wf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
