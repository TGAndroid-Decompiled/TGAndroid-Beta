package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class y44 extends gf9 {
    public final boolean c;
    public final a54 d;

    public y44(a54 a54Var, boolean z) {
        this.d = a54Var;
        this.c = z;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        a54 a54Var = this.d;
        if (z) {
            arrayList = a54Var.o1;
        } else {
            arrayList = a54Var.n1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        ws5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        lf0 lf0Var = (lf0) ig9Var.a;
        boolean z = this.c;
        a54 a54Var = this.d;
        if (z) {
            arrayList = a54Var.o1;
        } else {
            arrayList = a54Var.n1;
        }
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        lf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = dy6.d0(a54Var.d1).n0(dy6.b0(stickerSetCovered.set), false);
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
                if (pa7.C4(document)) {
                    colorFilter = nwb.n0(a54Var.a2);
                } else {
                    colorFilter = null;
                }
                lf0Var.setColorFilter(colorFilter);
            }
            TLObject x = hf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            tob d = vr3.d(stickerSetCovered.set.thumbs, nwb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || pa7.N4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = ws5.c(hf4.x(document.thumbs, 90, false, null, false), document);
            } else if (x instanceof TLRPC.PhotoSize) {
                k = ws5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            } else {
                return;
            }
            ws5 ws5Var = k;
            if (ws5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!be6.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (pa7.L2(document, true) || pa7.N4(document))) {
                    if (d != null) {
                        lf0Var.q(ws5.b(document), str2, d, stickerSetCovered);
                    } else {
                        lf0Var.j(ws5.b(document), str2, ws5Var, null, 0, stickerSetCovered);
                    }
                } else if (ws5Var.p == 1) {
                    lf0Var.o(ws5Var, str2, "tgs", d, stickerSetCovered);
                } else {
                    lf0Var.o(ws5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        x44 x44Var = new x44(this, this.d.getContext());
        x44Var.u(bm.M(24.0f), bm.M(24.0f));
        x44Var.setLayerNum(1);
        x44Var.setAspectFit(true);
        x44Var.setLayoutParams(new uf9(bm.M(34.0f), bm.M(34.0f)));
        return new ig9(x44Var);
    }
}
