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
public final class wk3 extends lx5 {
    public yc9 e;
    public boolean f;
    public boolean g;
    public final xk3 h;
    public final yk3 i;

    public wk3(yk3 yk3Var, xk3 xk3Var) {
        this.i = yk3Var;
        this.h = xk3Var;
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
        yk3 yk3Var;
        tg3 tg3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (tg3Var = (yk3Var = this.i).Z0) != null) {
            gl.e3(new uc(tg3Var, (byte) 1), this.h.y.e);
            yk3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.yc9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk3.f(androidx.recyclerview.widget.RecyclerView, yc9):int");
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
    public final boolean o(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2) {
        char c;
        yk3 yk3Var = this.i;
        ArrayList arrayList = yk3Var.c1;
        View view = yc9Var2.a;
        char c2 = 0;
        if (view instanceof tg3) {
            long dialogId = ((tg3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) yk3Var.getMessagesController().R.f(dialogId);
            if (dialog != null && yk3Var.G3(dialog) && !bh3.C(dialogId)) {
                int b = yc9Var.b();
                int b2 = yc9Var2.b();
                xk3 xk3Var = this.h;
                if (xk3Var.a.getItemAnimator() == null) {
                    xk3Var.a.setItemAnimator(xk3Var.y);
                }
                dj3 dj3Var = xk3Var.d;
                yk3 yk3Var2 = dj3Var.S;
                int i = dj3Var.G;
                ArrayList n3 = yk3Var2.n3(i, dj3Var.h, dj3Var.r, false);
                int H = dj3Var.H(b);
                int H2 = dj3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) n3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) n3.get(H2);
                int i2 = dj3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i3;
                } else {
                    lf7[] lf7VarArr = fg7.s1(i).N;
                    if (dj3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = lf7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(n3, H, H2);
                dj3Var.S(null);
                int i5 = yk3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    yk3Var.b1 = true;
                    return true;
                }
                lf7[] lf7VarArr2 = yk3Var.getMessagesController().N;
                if (yk3Var.f0[0].s == 8) {
                    c2 = 1;
                }
                lf7 lf7Var = lf7VarArr2[c2];
                if (!arrayList.contains(lf7Var)) {
                    arrayList.add(lf7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(yc9 yc9Var, int i) {
        if (yc9Var != null) {
            this.h.a.i1(false);
        }
        this.e = yc9Var;
        if (yc9Var != null) {
            View view = yc9Var.a;
            if (view instanceof tg3) {
                ((tg3) view).x = false;
            }
        }
    }

    @Override
    public final void r(yc9 yc9Var) {
        int i;
        yk3 yk3Var = this.i;
        if (yc9Var != null) {
            tg3 tg3Var = (tg3) yc9Var.a;
            long dialogId = tg3Var.getDialogId();
            boolean C = bh3.C(dialogId);
            int i2 = 0;
            xk3 xk3Var = this.h;
            if (C) {
                uk3 uk3Var = xk3Var.a;
                int i3 = uk3.C3;
                uk3Var.I1(false, tg3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) yk3Var.getMessagesController().R.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!yk3Var.getMessagesController().G2(dialogId, false) && yk3Var.Y2 == 0) {
                i = ((e) yk3Var).currentAccount;
                if (vja.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (dialog.unread_count > 0 || dialog.unread_mark) {
                        i2 = 1;
                    }
                    yk3Var.P2 = i2;
                    yk3Var.J4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (ae2.Y(yk3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                yk3Var.J4(arrayList2, 111, true, false, null);
                return;
            }
            yk3Var.Y0 = tg3Var;
            oq1 oq1Var = new oq1(this, dialog, xk3Var.d.b(), yc9Var.b(), (byte) 4);
            yk3Var.T4(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                zy7 zy7Var = yk3Var.X0;
                zy7 zy7Var2 = zy7Var;
                if (zy7Var == null) {
                    uk3 uk3Var2 = xk3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(gl.M(2.0f));
                    obj.c = uk3Var2;
                    yk3Var.X0 = obj;
                    zy7Var2 = obj;
                }
                zy7Var2.d = oq1Var;
                zy7Var2.h = 0.0f;
                zy7Var2.g = 0.0f;
                zy7Var2.e = System.currentTimeMillis();
                zy7Var2.c.invalidate();
                return;
            }
            oq1Var.run();
            return;
        }
        yk3Var.Y0 = null;
    }
}
