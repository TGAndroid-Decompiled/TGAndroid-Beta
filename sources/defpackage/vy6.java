package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vy6 implements ubf {
    public final byte a;
    public final zz6 b;
    public final TLRPC.StickerSet c;

    public vy6(zz6 zz6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = zz6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        zz6 zz6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                zz6Var.i1(stickerSet.id, false);
                return;
            default:
                zz6Var.j1(stickerSet.id, false);
                return;
        }
    }
}
