package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yjb implements cqc {
    public final byte a;
    public final zjb b;

    public yjb(zjb zjbVar, byte b) {
        this.a = b;
        this.b = zjbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zjb zjbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                zjbVar.d(tL_messages_stickerSet);
                return;
            default:
                zjbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
