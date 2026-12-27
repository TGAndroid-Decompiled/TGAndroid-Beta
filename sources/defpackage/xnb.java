package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class xnb extends no9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final bob r;

    public xnb(bob bobVar, Context context) {
        this.r = bobVar;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.h;
    }

    @Override
    public final int d(int i) {
        bob bobVar = this.r;
        if (bobVar.P1 != null) {
            Object obj = this.e.get(i);
            if (obj != null) {
                if (!(obj instanceof TLRPC.Document)) {
                    return 2;
                }
                return 0;
            }
            return 1;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = bobVar.L1;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() == i) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void f() {
        List list;
        int i;
        int i2;
        int i3;
        bob bobVar = this.r;
        int i4 = 0;
        if (bobVar.P1 != null) {
            int measuredWidth = bobVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = an.q.x;
            }
            int M = measuredWidth / an.M(72.0f);
            this.d = M;
            bobVar.F1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i5 = 0; i5 < bobVar.P1.size(); i5++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) bobVar.P1.get(i5);
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    list = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else {
                    list = stickerSetCovered.covers;
                }
                if (list != null) {
                    list = list.subList(0, Math.min(list.size(), this.d));
                }
                if (list != null && (!list.isEmpty() || stickerSetCovered.cover != null)) {
                    this.n++;
                    sparseArray2.put(this.h, stickerSetCovered);
                    int i6 = this.h;
                    this.h = i6 + 1;
                    sparseArray.put(i6, Integer.valueOf(i5));
                    int i7 = this.h / this.d;
                    if (!list.isEmpty()) {
                        i = (int) Math.ceil(list.size() / this.d);
                        for (int i8 = 0; i8 < list.size(); i8++) {
                            sparseArray.put(this.h + i8, list.get(i8));
                        }
                    } else {
                        sparseArray.put(this.h, stickerSetCovered.cover);
                        i = 1;
                    }
                    int i9 = 0;
                    while (true) {
                        i2 = this.d * i;
                        i3 = this.h;
                        if (i9 >= i2) {
                            break;
                        }
                        sparseArray2.put(i3 + i9, stickerSetCovered);
                        i9++;
                    }
                    this.h = i2 + i3;
                }
            }
        } else {
            ArrayList arrayList = bobVar.R1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = bobVar.L1;
                if (tL_messages_stickerSet != null) {
                    i4 = tL_messages_stickerSet.documents.size();
                }
                this.h = i4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = bobVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = bobVar.L1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override
    public final void s(int i) {
        ArrayList arrayList = this.r.R1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        View view = pp9Var.a;
        bob bobVar = this.r;
        ArrayList arrayList = bobVar.P1;
        if (arrayList != null) {
            int i2 = pp9Var.f;
            SparseArray sparseArray = this.e;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ((pg4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
                        return;
                    }
                    return;
                }
                ((o94) view).setHeight(an.M(82.0f));
                return;
            }
            ((fmb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (bobVar.Q1 != null) {
            ((fmb) view).setSticker((ppa) bobVar.R1.get(i));
        } else if (pp9Var.f != 3) {
            fmb fmbVar = (fmb) view;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = bobVar.L1;
            if (tL_messages_stickerSet != null) {
                fmbVar.d(tL_messages_stickerSet.documents.get(i), null, bobVar.L1, null, bobVar.a2, bobVar.K1);
                fmbVar.N.setOnClickListener(new n69(this, fmbVar, (byte) 27));
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        bob bobVar = this.r;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        frameLayout = null;
                    } else {
                        krd krdVar = bobVar.K0;
                        ?? frameLayout2 = new FrameLayout(context);
                        frameLayout2.a = krdVar;
                        View view = new View(context);
                        frameLayout2.c = view;
                        int M = an.M(28.0f);
                        int i2 = ord.yf;
                        ShapeDrawable Z = ord.Z(M, ord.q1(0.12f, ord.u0(i2, krdVar)));
                        frameLayout2.b = Z;
                        Drawable e = w50.e(context, 2131231086);
                        qsd.x(frameLayout2, e, i2, krdVar, PorterDuff.Mode.MULTIPLY);
                        kr2 kr2Var = new kr2(Z, e);
                        int M2 = an.M(56.0f);
                        int M3 = an.M(56.0f);
                        kr2Var.h = M2;
                        kr2Var.n = M3;
                        int M4 = an.M(24.0f);
                        int M5 = an.M(24.0f);
                        kr2Var.e = M4;
                        kr2Var.f = M5;
                        view.setBackground(kr2Var);
                        m6h.a(view);
                        frameLayout2.addView(view, tzg.e(56, 56, 17));
                        frameLayout = frameLayout2;
                    }
                } else {
                    frameLayout = new pg4(8, bobVar.K0, this.c, true, false);
                }
            } else {
                frameLayout = new o94(context);
            }
        } else {
            wnb wnbVar = new wnb(this, context, bobVar.K0);
            wnbVar.getImageView().l0(7);
            frameLayout = wnbVar;
        }
        return new pp9(frameLayout);
    }
}
