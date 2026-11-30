package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xpa implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final y57 d;
    public final ec2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public xpa(TLRPC.Document document, int i, y57 y57Var, ec2 ec2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = y57Var;
        this.e = ec2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        ec2 ec2Var = this.e;
        y57 y57Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                vq3.q(i).a(tc4.s(null, document), y57Var, ec2Var);
                tc4.H(i).Y(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                vq3.q(i).a(tc4.s(null, document), y57Var, ec2Var);
                tc4.H(i).Y(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
