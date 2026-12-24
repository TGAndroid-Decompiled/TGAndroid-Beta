package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_stickers_createStickerSet;
public final class ypa implements RequestDelegate {
    public final TLMethod_stickers_createStickerSet a;
    public final zpa b;

    public ypa(zpa zpaVar, TLMethod_stickers_createStickerSet tLMethod_stickers_createStickerSet) {
        this.b = zpaVar;
        this.a = tLMethod_stickers_createStickerSet;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new q69(this, tL_error, this.a, tLObject, (byte) 19));
    }
}
