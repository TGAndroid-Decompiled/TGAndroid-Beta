package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xca implements RequestDelegate {
    public final TLRPC.TL_stickers_createStickerSet a;
    public final yca b;

    public xca(yca ycaVar, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet) {
        this.b = ycaVar;
        this.a = tL_stickers_createStickerSet;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new uu8(this, tL_error, this.a, tLObject));
    }
}
