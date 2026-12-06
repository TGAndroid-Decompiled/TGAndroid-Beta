package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wv6 implements mkc {
    public final byte a;
    public final yw6 b;
    public final TLRPC.StickerSet c;

    public wv6(yw6 yw6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = yw6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        yw6 yw6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                yw6Var.h1(stickerSet.id, false);
                return;
            default:
                yw6Var.i1(stickerSet.id, false);
                return;
        }
    }
}
