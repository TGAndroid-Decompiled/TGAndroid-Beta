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
public final class zk3 extends ew5 {
    public xa9 e;
    public boolean f;
    public boolean g;
    public final al3 h;
    public final bl3 i;

    public zk3(bl3 bl3Var, al3 al3Var) {
        this.i = bl3Var;
        this.h = al3Var;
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
        bl3 bl3Var;
        xg3 xg3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (xg3Var = (bl3Var = this.i).Z0) != null) {
            hm.d3(new vd(xg3Var, (byte) 1), this.h.y.e);
            bl3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.xa9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk3.f(androidx.recyclerview.widget.RecyclerView, xa9):int");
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
    public final boolean o(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2) {
        char c;
        bl3 bl3Var = this.i;
        ArrayList arrayList = bl3Var.c1;
        View view = xa9Var2.a;
        char c2 = 0;
        if (view instanceof xg3) {
            long dialogId = ((xg3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) bl3Var.getMessagesController().R.f(dialogId);
            if (dialog != null && bl3Var.H3(dialog) && !fh3.C(dialogId)) {
                int b = xa9Var.b();
                int b2 = xa9Var2.b();
                al3 al3Var = this.h;
                if (al3Var.a.getItemAnimator() == null) {
                    al3Var.a.setItemAnimator(al3Var.y);
                }
                fj3 fj3Var = al3Var.d;
                bl3 bl3Var2 = fj3Var.S;
                int i = fj3Var.G;
                ArrayList o3 = bl3Var2.o3(i, fj3Var.h, fj3Var.r, false);
                int H = fj3Var.H(b);
                int H2 = fj3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(H2);
                int i2 = fj3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i3;
                } else {
                    ee7[] ee7VarArr = ye7.t1(i).N;
                    if (fj3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = ee7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(o3, H, H2);
                fj3Var.S(null);
                int i5 = bl3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    bl3Var.b1 = true;
                    return true;
                }
                ee7[] ee7VarArr2 = bl3Var.getMessagesController().N;
                if (bl3Var.f0[0].s == 8) {
                    c2 = 1;
                }
                ee7 ee7Var = ee7VarArr2[c2];
                if (!arrayList.contains(ee7Var)) {
                    arrayList.add(ee7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(xa9 xa9Var, int i) {
        if (xa9Var != null) {
            this.h.a.g1(false);
        }
        this.e = xa9Var;
        if (xa9Var != null) {
            View view = xa9Var.a;
            if (view instanceof xg3) {
                ((xg3) view).x = false;
            }
        }
    }

    @Override
    public final void r(xa9 xa9Var) {
        int i;
        bl3 bl3Var = this.i;
        if (xa9Var != null) {
            xg3 xg3Var = (xg3) xa9Var.a;
            long dialogId = xg3Var.getDialogId();
            boolean C = fh3.C(dialogId);
            int i2 = 0;
            al3 al3Var = this.h;
            if (C) {
                xk3 xk3Var = al3Var.a;
                int i3 = xk3.C3;
                xk3Var.E1(false, xg3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) bl3Var.getMessagesController().R.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!bl3Var.getMessagesController().H2(dialogId, false) && bl3Var.Y2 == 0) {
                i = ((e) bl3Var).currentAccount;
                if (rha.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (dialog.unread_count > 0 || dialog.unread_mark) {
                        i2 = 1;
                    }
                    bl3Var.P2 = i2;
                    bl3Var.K4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (de2.Y(bl3Var.getMessagesController().N0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                bl3Var.K4(arrayList2, 111, true, false, null);
                return;
            }
            bl3Var.Y0 = xg3Var;
            ar1 ar1Var = new ar1(this, dialog, al3Var.d.b(), xa9Var.b(), (byte) 4);
            bl3Var.U4(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                yw7 yw7Var = bl3Var.X0;
                yw7 yw7Var2 = yw7Var;
                if (yw7Var == null) {
                    xk3 xk3Var2 = al3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(hm.L(2.0f));
                    obj.c = xk3Var2;
                    bl3Var.X0 = obj;
                    yw7Var2 = obj;
                }
                yw7Var2.d = ar1Var;
                yw7Var2.h = 0.0f;
                yw7Var2.g = 0.0f;
                yw7Var2.e = System.currentTimeMillis();
                yw7Var2.c.invalidate();
                return;
            }
            ar1Var.run();
            return;
        }
        bl3Var.Y0 = null;
    }
}
