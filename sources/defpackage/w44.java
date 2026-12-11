package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class w44 extends xe9 {
    public final boolean c;
    public final y44 d;

    public w44(y44 y44Var, boolean z) {
        this.d = y44Var;
        this.c = z;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        y44 y44Var = this.d;
        if (z) {
            arrayList = y44Var.o1;
        } else {
            arrayList = y44Var.n1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        vs5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        lf0 lf0Var = (lf0) zf9Var.a;
        boolean z = this.c;
        y44 y44Var = this.d;
        if (z) {
            arrayList = y44Var.o1;
        } else {
            arrayList = y44Var.n1;
        }
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        lf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = rx6.d0(y44Var.d1).n0(rx6.b0(stickerSetCovered.set), false);
            if (n0 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = n0.documents;
            }
        } else {
            arrayList2 = stickerSetCovered.covers;
        }
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                if (stickerSetCovered.set != null) {
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        if (arrayList2.get(i3).id == stickerSetCovered.set.thumb_document_id) {
                            document = arrayList2.get(i3);
                            break;
                        }
                    }
                }
                document = null;
                if (document == null) {
                    document = arrayList2.get(0);
                }
            } else {
                document = null;
            }
        }
        if (document != null) {
            if (z) {
                if (ca7.C4(document)) {
                    colorFilter = jwb.n0(y44Var.a2);
                } else {
                    colorFilter = null;
                }
                lf0Var.setColorFilter(colorFilter);
            }
            TLObject x = gf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            pob d = ur3.d(stickerSetCovered.set.thumbs, jwb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || ca7.N4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = vs5.c(gf4.x(document.thumbs, 90, false, null, false), document);
            } else if (x instanceof TLRPC.PhotoSize) {
                k = vs5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            } else {
                return;
            }
            vs5 vs5Var = k;
            if (vs5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!ae6.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (ca7.L2(document, true) || ca7.N4(document))) {
                    if (d != null) {
                        lf0Var.q(vs5.b(document), str2, d, stickerSetCovered);
                    } else {
                        lf0Var.j(vs5.b(document), str2, vs5Var, null, 0, stickerSetCovered);
                    }
                } else if (vs5Var.p == 1) {
                    lf0Var.o(vs5Var, str2, "tgs", d, stickerSetCovered);
                } else {
                    lf0Var.o(vs5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        v44 v44Var = new v44(this, this.d.getContext());
        v44Var.u(am.M(24.0f), am.M(24.0f));
        v44Var.setLayerNum(1);
        v44Var.setAspectFit(true);
        v44Var.setLayoutParams(new lf9(am.M(34.0f), am.M(34.0f)));
        return new zf9(v44Var);
    }
}
