package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_stickers_createStickerSet;
public final class yoa implements RequestDelegate {
    public final TLMethod_stickers_createStickerSet a;
    public final zoa b;

    public yoa(zoa zoaVar, TLMethod_stickers_createStickerSet tLMethod_stickers_createStickerSet) {
        this.b = zoaVar;
        this.a = tLMethod_stickers_createStickerSet;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new r59(this, tL_error, this.a, tLObject, (byte) 19));
    }
}
