package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zhb implements cnc {
    public final byte a;
    public final aib b;

    public zhb(aib aibVar, byte b) {
        this.a = b;
        this.b = aibVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        aib aibVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                aibVar.d(tL_messages_stickerSet);
                return;
            default:
                aibVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
