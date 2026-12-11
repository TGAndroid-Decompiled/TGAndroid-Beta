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
public final class yl3 extends xz5 {
    public zf9 e;
    public boolean f;
    public boolean g;
    public final zl3 h;
    public final am3 i;

    public yl3(am3 am3Var, zl3 zl3Var) {
        this.i = am3Var;
        this.h = zl3Var;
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
        am3 am3Var;
        xh3 xh3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (xh3Var = (am3Var = this.i).Z0) != null) {
            am.g3(new fd(xh3Var, (byte) 1), this.h.y.e);
            am3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.zf9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl3.f(androidx.recyclerview.widget.RecyclerView, zf9):int");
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
    public final boolean o(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2) {
        char c;
        am3 am3Var = this.i;
        ArrayList arrayList = am3Var.c1;
        View view = zf9Var2.a;
        char c2 = 0;
        if (view instanceof xh3) {
            long dialogId = ((xh3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) am3Var.getMessagesController().T.f(dialogId);
            if (dialog != null && am3Var.I3(dialog) && !fi3.C(dialogId)) {
                int b = zf9Var.b();
                int b2 = zf9Var2.b();
                zl3 zl3Var = this.h;
                if (zl3Var.a.getItemAnimator() == null) {
                    zl3Var.a.setItemAnimator(zl3Var.y);
                }
                fk3 fk3Var = zl3Var.d;
                am3 am3Var2 = fk3Var.S;
                int i = fk3Var.G;
                ArrayList o3 = am3Var2.o3(i, fk3Var.h, fk3Var.r, false);
                int H = fk3Var.H(b);
                int H2 = fk3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(H2);
                int i2 = fk3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i3;
                } else {
                    qh7[] qh7VarArr = li7.s1(i).N;
                    if (fk3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = qh7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(o3, H, H2);
                fk3Var.S(null);
                int i5 = am3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    am3Var.b1 = true;
                    return true;
                }
                qh7[] qh7VarArr2 = am3Var.getMessagesController().N;
                if (am3Var.f0[0].s == 8) {
                    c2 = 1;
                }
                qh7 qh7Var = qh7VarArr2[c2];
                if (!arrayList.contains(qh7Var)) {
                    arrayList.add(qh7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(zf9 zf9Var, int i) {
        if (zf9Var != null) {
            this.h.a.i1(false);
        }
        this.e = zf9Var;
        if (zf9Var != null) {
            View view = zf9Var.a;
            if (view instanceof xh3) {
                ((xh3) view).w = false;
            }
        }
    }

    @Override
    public final void r(zf9 zf9Var) {
        int i;
        am3 am3Var = this.i;
        if (zf9Var != null) {
            xh3 xh3Var = (xh3) zf9Var.a;
            long dialogId = xh3Var.getDialogId();
            boolean C = fi3.C(dialogId);
            int i2 = 0;
            zl3 zl3Var = this.h;
            if (C) {
                wl3 wl3Var = zl3Var.a;
                int i3 = wl3.D3;
                wl3Var.J1(false, xh3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) am3Var.getMessagesController().T.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!am3Var.getMessagesController().G2(dialogId, false) && am3Var.Y2 == 0) {
                i = ((e) am3Var).currentAccount;
                if (uma.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (dialog.unread_count > 0 || dialog.unread_mark) {
                        i2 = 1;
                    }
                    am3Var.P2 = i2;
                    am3Var.L4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (ve2.Y(am3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                am3Var.L4(arrayList2, 111, true, false, null);
                return;
            }
            am3Var.Y0 = xh3Var;
            kr1 kr1Var = new kr1(this, dialog, zl3Var.d.b(), zf9Var.b(), (byte) 4);
            am3Var.V4(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                y18 y18Var = am3Var.X0;
                y18 y18Var2 = y18Var;
                if (y18Var == null) {
                    wl3 wl3Var2 = zl3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(am.M(2.0f));
                    obj.c = wl3Var2;
                    am3Var.X0 = obj;
                    y18Var2 = obj;
                }
                y18Var2.d = kr1Var;
                y18Var2.h = 0.0f;
                y18Var2.g = 0.0f;
                y18Var2.e = System.currentTimeMillis();
                y18Var2.c.invalidate();
                return;
            }
            kr1Var.run();
            return;
        }
        am3Var.Y0 = null;
    }
}
