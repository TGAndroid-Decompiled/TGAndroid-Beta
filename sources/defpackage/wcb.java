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
public final class wcb extends xe9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final adb r;

    public wcb(adb adbVar, Context context) {
        this.r = adbVar;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.h;
    }

    @Override
    public final int d(int i) {
        adb adbVar = this.r;
        if (adbVar.M1 != null) {
            Object obj = this.e.get(i);
            if (obj != null) {
                if (!(obj instanceof TLRPC.Document)) {
                    return 2;
                }
                return 0;
            }
            return 1;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = adbVar.I1;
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
        adb adbVar = this.r;
        int i4 = 0;
        if (adbVar.M1 != null) {
            int measuredWidth = adbVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = am.q.x;
            }
            int M = measuredWidth / am.M(72.0f);
            this.d = M;
            adbVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i5 = 0; i5 < adbVar.M1.size(); i5++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) adbVar.M1.get(i5);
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
            ArrayList arrayList = adbVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = adbVar.I1;
                if (tL_messages_stickerSet != null) {
                    i4 = tL_messages_stickerSet.documents.size();
                }
                this.h = i4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = adbVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = adbVar.I1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override
    public final void r(int i) {
        ArrayList arrayList = this.r.O1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.r(i);
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        View view = zf9Var.a;
        adb adbVar = this.r;
        ArrayList arrayList = adbVar.M1;
        if (arrayList != null) {
            int i2 = zf9Var.f;
            SparseArray sparseArray = this.e;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ((ob4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
                        return;
                    }
                    return;
                }
                ((d54) view).setHeight(am.M(82.0f));
                return;
            }
            ((ebb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (adbVar.N1 != null) {
            ((ebb) view).setSticker((bfa) adbVar.O1.get(i));
        } else if (zf9Var.f != 3) {
            ebb ebbVar = (ebb) view;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = adbVar.I1;
            if (tL_messages_stickerSet != null) {
                ebbVar.d(tL_messages_stickerSet.documents.get(i), null, adbVar.I1, null, adbVar.X1, adbVar.H1);
                ebbVar.K.setOnClickListener(new gx8(this, ebbVar, (byte) 28));
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        adb adbVar = this.r;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        frameLayout = null;
                    } else {
                        ewb ewbVar = adbVar.H0;
                        ?? frameLayout2 = new FrameLayout(context);
                        frameLayout2.a = ewbVar;
                        View view = new View(context);
                        frameLayout2.c = view;
                        int M = am.M(28.0f);
                        int i2 = jwb.Ef;
                        ShapeDrawable b0 = jwb.b0(M, jwb.r1(0.12f, jwb.w0(i2, ewbVar)));
                        frameLayout2.b = b0;
                        Drawable e = j10.e(context, 2131231085);
                        hxb.x(frameLayout2, e, i2, ewbVar, PorterDuff.Mode.MULTIPLY);
                        zo2 zo2Var = new zo2(b0, e);
                        int M2 = am.M(56.0f);
                        int M3 = am.M(56.0f);
                        zo2Var.h = M2;
                        zo2Var.n = M3;
                        int M4 = am.M(24.0f);
                        int M5 = am.M(24.0f);
                        zo2Var.e = M4;
                        zo2Var.f = M5;
                        view.setBackground(zo2Var);
                        n7f.a(view);
                        frameLayout2.addView(view, b1f.e(56, 56, 17));
                        frameLayout = frameLayout2;
                    }
                } else {
                    frameLayout = new ob4(8, adbVar.H0, this.c, true, false);
                }
            } else {
                frameLayout = new d54(context);
            }
        } else {
            vcb vcbVar = new vcb(this, context, adbVar.H0);
            vcbVar.getImageView().m0(7);
            frameLayout = vcbVar;
        }
        return new zf9(frameLayout);
    }
}
