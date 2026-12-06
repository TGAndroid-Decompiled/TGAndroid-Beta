package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xua implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final k97 d;
    public final qd2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public xua(TLRPC.Document document, int i, k97 k97Var, qd2 qd2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = k97Var;
        this.e = qd2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        qd2 qd2Var = this.e;
        k97 k97Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                ss3.q(i).a(df4.s(null, document), k97Var, qd2Var);
                df4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                ss3.q(i).a(df4.s(null, document), k97Var, qd2Var);
                df4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
