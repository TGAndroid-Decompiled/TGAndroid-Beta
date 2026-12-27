package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xp3 extends b76 {
    public pp9 e;
    public boolean f;
    public boolean g;
    public final yp3 h;
    public final zp3 i;

    public xp3(zp3 zp3Var, yp3 yp3Var) {
        this.i = zp3Var;
        this.h = yp3Var;
    }

    @Override
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        zp3 zp3Var;
        vl3 vl3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (vl3Var = (zp3Var = this.i).c1) != null) {
            an.i3(new he(vl3Var, (byte) 1), this.h.y.e);
            zp3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.pp9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp3.f(androidx.recyclerview.widget.RecyclerView, pp9):int");
    }

    @Override
    public final float g(float f) {
        return 3500.0f;
    }

    @Override
    public final float h() {
        return 0.45f;
    }

    @Override
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2) {
        char c;
        zp3 zp3Var = this.i;
        ArrayList arrayList = zp3Var.f1;
        View view = pp9Var2.a;
        char c2 = 0;
        if (view instanceof vl3) {
            long dialogId = ((vl3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) zp3Var.getMessagesController().W.f(dialogId);
            if (dialog != null && zp3Var.P3(dialog) && !dm3.C(dialogId)) {
                int b = pp9Var.b();
                int b2 = pp9Var2.b();
                yp3 yp3Var = this.h;
                if (yp3Var.a.getItemAnimator() == null) {
                    yp3Var.a.setItemAnimator(yp3Var.y);
                }
                eo3 eo3Var = yp3Var.d;
                zp3 zp3Var2 = eo3Var.V;
                int i = eo3Var.J;
                ArrayList v3 = zp3Var2.v3(i, eo3Var.h, eo3Var.r, false);
                int H = eo3Var.H(b);
                int H2 = eo3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) v3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) v3.get(H2);
                int i2 = eo3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i3;
                } else {
                    qp7[] qp7VarArr = kq7.w1(i).Q;
                    if (eo3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = qp7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(v3, H, H2);
                eo3Var.S(null);
                int i5 = zp3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    zp3Var.e1 = true;
                    return true;
                }
                qp7[] qp7VarArr2 = zp3Var.getMessagesController().Q;
                if (zp3Var.i0[0].s == 8) {
                    c2 = 1;
                }
                qp7 qp7Var = qp7VarArr2[c2];
                if (!arrayList.contains(qp7Var)) {
                    arrayList.add(qp7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(pp9 pp9Var, int i) {
        if (pp9Var != null) {
            this.h.a.j1(false);
        }
        this.e = pp9Var;
        if (pp9Var != null) {
            View view = pp9Var.a;
            if (view instanceof vl3) {
                ((vl3) view).w = false;
            }
        }
    }

    @Override
    public final void r(pp9 pp9Var) {
        int i;
        zp3 zp3Var = this.i;
        if (pp9Var != null) {
            vl3 vl3Var = (vl3) pp9Var.a;
            long dialogId = vl3Var.getDialogId();
            boolean C = dm3.C(dialogId);
            int i2 = 0;
            yp3 yp3Var = this.h;
            if (C) {
                vp3 vp3Var = yp3Var.a;
                int i3 = vp3.F3;
                vp3Var.L1(false, vl3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) zp3Var.getMessagesController().W.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!zp3Var.getMessagesController().K2(dialogId, false) && zp3Var.b3 == 0) {
                i = ((e) zp3Var).currentAccount;
                if (pxa.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (dialog.unread_count > 0 || dialog.unread_mark) {
                        i2 = 1;
                    }
                    zp3Var.S2 = i2;
                    zp3Var.S4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (yg2.Y(zp3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                zp3Var.S4(arrayList2, 111, true, false, null);
                return;
            }
            zp3Var.b1 = vl3Var;
            us1 us1Var = new us1(this, dialog, yp3Var.d.b(), pp9Var.b(), (byte) 4);
            zp3Var.c5(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                gb8 gb8Var = zp3Var.a1;
                gb8 gb8Var2 = gb8Var;
                if (gb8Var == null) {
                    vp3 vp3Var2 = yp3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(an.M(2.0f));
                    obj.c = vp3Var2;
                    zp3Var.a1 = obj;
                    gb8Var2 = obj;
                }
                gb8Var2.d = us1Var;
                gb8Var2.h = 0.0f;
                gb8Var2.g = 0.0f;
                gb8Var2.e = System.currentTimeMillis();
                gb8Var2.c.invalidate();
                return;
            }
            us1Var.run();
            return;
        }
        zp3Var.b1 = null;
    }
}
