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
public final class zo3 extends b66 {
    public co9 e;
    public boolean f;
    public boolean g;
    public final ap3 h;
    public final bp3 i;

    public zo3(bp3 bp3Var, ap3 ap3Var) {
        this.i = bp3Var;
        this.h = ap3Var;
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
        bp3 bp3Var;
        yk3 yk3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (yk3Var = (bp3Var = this.i).c1) != null) {
            cm.g3(new gd(yk3Var, (byte) 1), this.h.y.e);
            bp3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.co9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo3.f(androidx.recyclerview.widget.RecyclerView, co9):int");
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
    public final boolean o(RecyclerView recyclerView, co9 co9Var, co9 co9Var2) {
        char c;
        bp3 bp3Var = this.i;
        ArrayList arrayList = bp3Var.f1;
        View view = co9Var2.a;
        char c2 = 0;
        if (view instanceof yk3) {
            long dialogId = ((yk3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) bp3Var.getMessagesController().W.f(dialogId);
            if (dialog != null && bp3Var.P3(dialog) && !gl3.C(dialogId)) {
                int b = co9Var.b();
                int b2 = co9Var2.b();
                ap3 ap3Var = this.h;
                if (ap3Var.a.getItemAnimator() == null) {
                    ap3Var.a.setItemAnimator(ap3Var.y);
                }
                gn3 gn3Var = ap3Var.d;
                bp3 bp3Var2 = gn3Var.V;
                int i = gn3Var.J;
                ArrayList v3 = bp3Var2.v3(i, gn3Var.h, gn3Var.r, false);
                int H = gn3Var.H(b);
                int H2 = gn3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) v3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) v3.get(H2);
                int i2 = gn3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i3;
                } else {
                    ko7[] ko7VarArr = ep7.s1(i).Q;
                    if (gn3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = ko7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(v3, H, H2);
                gn3Var.S(null);
                int i5 = bp3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    bp3Var.e1 = true;
                    return true;
                }
                ko7[] ko7VarArr2 = bp3Var.getMessagesController().Q;
                if (bp3Var.i0[0].s == 8) {
                    c2 = 1;
                }
                ko7 ko7Var = ko7VarArr2[c2];
                if (!arrayList.contains(ko7Var)) {
                    arrayList.add(ko7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(co9 co9Var, int i) {
        if (co9Var != null) {
            this.h.a.i1(false);
        }
        this.e = co9Var;
        if (co9Var != null) {
            View view = co9Var.a;
            if (view instanceof yk3) {
                ((yk3) view).w = false;
            }
        }
    }

    @Override
    public final void r(co9 co9Var) {
        int i;
        bp3 bp3Var = this.i;
        if (co9Var != null) {
            yk3 yk3Var = (yk3) co9Var.a;
            long dialogId = yk3Var.getDialogId();
            boolean C = gl3.C(dialogId);
            int i2 = 0;
            ap3 ap3Var = this.h;
            if (C) {
                xo3 xo3Var = ap3Var.a;
                int i3 = xo3.G3;
                xo3Var.J1(false, yk3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) bp3Var.getMessagesController().W.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!bp3Var.getMessagesController().G2(dialogId, false) && bp3Var.b3 == 0) {
                i = ((e) bp3Var).currentAccount;
                if (hwa.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (dialog.unread_count > 0 || dialog.unread_mark) {
                        i2 = 1;
                    }
                    bp3Var.S2 = i2;
                    bp3Var.S4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (dg2.Y(bp3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                bp3Var.S4(arrayList2, 111, true, false, null);
                return;
            }
            bp3Var.b1 = yk3Var;
            cs1 cs1Var = new cs1(this, dialog, ap3Var.d.b(), co9Var.b(), (byte) 4);
            bp3Var.c5(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                v98 v98Var = bp3Var.a1;
                v98 v98Var2 = v98Var;
                if (v98Var == null) {
                    xo3 xo3Var2 = ap3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(cm.M(2.0f));
                    obj.c = xo3Var2;
                    bp3Var.a1 = obj;
                    v98Var2 = obj;
                }
                v98Var2.d = cs1Var;
                v98Var2.h = 0.0f;
                v98Var2.g = 0.0f;
                v98Var2.e = System.currentTimeMillis();
                v98Var2.c.invalidate();
                return;
            }
            cs1Var.run();
            return;
        }
        bp3Var.b1 = null;
    }
}
