package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class y24 extends qa9 {
    public final boolean c;
    public final a34 d;

    public y24(a34 a34Var, boolean z) {
        this.d = a34Var;
        this.c = z;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        a34 a34Var = this.d;
        if (z) {
            arrayList = a34Var.o1;
        } else {
            arrayList = a34Var.n1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        mp5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        de0 de0Var = (de0) ub9Var.a;
        boolean z = this.c;
        a34 a34Var = this.d;
        if (z) {
            arrayList = a34Var.o1;
        } else {
            arrayList = a34Var.n1;
        }
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        de0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = qu6.d0(a34Var.d1).n0(qu6.b0(stickerSetCovered.set), false);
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
                if (a77.B4(document)) {
                    colorFilter = xrb.n0(a34Var.a2);
                } else {
                    colorFilter = null;
                }
                de0Var.setColorFilter(colorFilter);
            }
            TLObject x = zc4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            dkb d = yp3.d(stickerSetCovered.set.thumbs, xrb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || a77.M4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = mp5.c(zc4.x(document.thumbs, 90, false, null, false), document);
            } else if (x instanceof TLRPC.PhotoSize) {
                k = mp5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            } else {
                return;
            }
            mp5 mp5Var = k;
            if (mp5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!oa6.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (a77.K2(document, true) || a77.M4(document))) {
                    if (d != null) {
                        de0Var.q(mp5.b(document), str2, d, stickerSetCovered);
                    } else {
                        de0Var.j(mp5.b(document), str2, mp5Var, null, 0, stickerSetCovered);
                    }
                } else if (mp5Var.p == 1) {
                    de0Var.o(mp5Var, str2, "tgs", d, stickerSetCovered);
                } else {
                    de0Var.o(mp5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        x24 x24Var = new x24(this, this.d.getContext());
        x24Var.u(hl.M(24.0f), hl.M(24.0f));
        x24Var.setLayerNum(1);
        x24Var.setAspectFit(true);
        x24Var.setLayoutParams(new gb9(hl.M(34.0f), hl.M(34.0f)));
        return new ub9(x24Var);
    }
}
