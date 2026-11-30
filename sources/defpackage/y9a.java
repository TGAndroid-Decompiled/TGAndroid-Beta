package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class y9a implements RequestDelegate {
    public final TLRPC.TL_stickers_createStickerSet a;
    public final z9a b;

    public y9a(z9a z9aVar, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet) {
        this.b = z9aVar;
        this.a = tL_stickers_createStickerSet;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new rr8(this, tL_error, this.a, tLObject));
    }
}
