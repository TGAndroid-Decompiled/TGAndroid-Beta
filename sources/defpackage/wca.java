package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wca implements RequestDelegate {
    public final TLRPC.TL_stickers_createStickerSet a;
    public final xca b;

    public wca(xca xcaVar, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet) {
        this.b = xcaVar;
        this.a = tL_stickers_createStickerSet;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ol.d3(new uu8(this, tL_error, this.a, tLObject));
    }
}
