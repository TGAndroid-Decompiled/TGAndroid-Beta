package defpackage;

import org.telegram.tgnet.TLRPC;
public final class whb implements ubf {
    public final byte a;
    public final xhb b;

    public whb(xhb xhbVar, byte b) {
        this.a = b;
        this.b = xhbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xhb xhbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                xhbVar.d(tL_messages_stickerSet);
                return;
            default:
                xhbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
