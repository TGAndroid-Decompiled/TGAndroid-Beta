package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xhb implements zmc {
    public final byte a;
    public final yhb b;

    public xhb(yhb yhbVar, byte b) {
        this.a = b;
        this.b = yhbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yhb yhbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                yhbVar.d(tL_messages_stickerSet);
                return;
            default:
                yhbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
