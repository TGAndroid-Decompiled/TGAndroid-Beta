package defpackage;

import org.telegram.tgnet.TLRPC;
public final class y4b implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final ug7 d;
    public final bf2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public y4b(TLRPC.Document document, int i, ug7 ug7Var, bf2 bf2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = ug7Var;
        this.e = bf2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        bf2 bf2Var = this.e;
        ug7 ug7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                bw3.q(i).a(kj4.s(null, document), ug7Var, bf2Var);
                kj4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                bw3.q(i).a(kj4.s(null, document), ug7Var, bf2Var);
                kj4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
