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
public final class zl3 extends zz5 {
    public ig9 e;
    public boolean f;
    public boolean g;
    public final am3 h;
    public final bm3 i;

    public zl3(bm3 bm3Var, am3 am3Var) {
        this.i = bm3Var;
        this.h = am3Var;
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
        bm3 bm3Var;
        yh3 yh3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (yh3Var = (bm3Var = this.i).Z0) != null) {
            bm.g3(new gd(yh3Var, (byte) 1), this.h.y.e);
            bm3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.ig9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl3.f(androidx.recyclerview.widget.RecyclerView, ig9):int");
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
    public final boolean o(RecyclerView recyclerView, ig9 ig9Var, ig9 ig9Var2) {
        char c;
        bm3 bm3Var = this.i;
        ArrayList arrayList = bm3Var.c1;
        View view = ig9Var2.a;
        char c2 = 0;
        if (view instanceof yh3) {
            long dialogId = ((yh3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) bm3Var.getMessagesController().T.f(dialogId);
            if (dialog != null && bm3Var.H3(dialog) && !gi3.C(dialogId)) {
                int b = ig9Var.b();
                int b2 = ig9Var2.b();
                am3 am3Var = this.h;
                if (am3Var.a.getItemAnimator() == null) {
                    am3Var.a.setItemAnimator(am3Var.y);
                }
                gk3 gk3Var = am3Var.d;
                bm3 bm3Var2 = gk3Var.S;
                int i = gk3Var.G;
                ArrayList n3 = bm3Var2.n3(i, gk3Var.h, gk3Var.r, false);
                int H = gk3Var.H(b);
                int H2 = gk3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) n3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) n3.get(H2);
                int i2 = gk3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i3;
                } else {
                    di7[] di7VarArr = xi7.s1(i).N;
                    if (gk3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = di7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(n3, H, H2);
                gk3Var.S(null);
                int i5 = bm3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    bm3Var.b1 = true;
                    return true;
                }
                di7[] di7VarArr2 = bm3Var.getMessagesController().N;
                if (bm3Var.f0[0].s == 8) {
                    c2 = 1;
                }
                di7 di7Var = di7VarArr2[c2];
                if (!arrayList.contains(di7Var)) {
                    arrayList.add(di7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(ig9 ig9Var, int i) {
        if (ig9Var != null) {
            this.h.a.i1(false);
        }
        this.e = ig9Var;
        if (ig9Var != null) {
            View view = ig9Var.a;
            if (view instanceof yh3) {
                ((yh3) view).w = false;
            }
        }
    }

    @Override
    public final void r(ig9 ig9Var) {
        int i;
        bm3 bm3Var = this.i;
        if (ig9Var != null) {
            yh3 yh3Var = (yh3) ig9Var.a;
            long dialogId = yh3Var.getDialogId();
            boolean C = gi3.C(dialogId);
            int i2 = 0;
            am3 am3Var = this.h;
            if (C) {
                xl3 xl3Var = am3Var.a;
                int i3 = xl3.D3;
                xl3Var.J1(false, yh3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) bm3Var.getMessagesController().T.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!bm3Var.getMessagesController().G2(dialogId, false) && bm3Var.Y2 == 0) {
                i = ((e) bm3Var).currentAccount;
                if (bna.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (dialog.unread_count > 0 || dialog.unread_mark) {
                        i2 = 1;
                    }
                    bm3Var.P2 = i2;
                    bm3Var.K4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (we2.Y(bm3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                bm3Var.K4(arrayList2, 111, true, false, null);
                return;
            }
            bm3Var.Y0 = yh3Var;
            mr1 mr1Var = new mr1(this, dialog, am3Var.d.b(), ig9Var.b(), (byte) 4);
            bm3Var.U4(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                j28 j28Var = bm3Var.X0;
                j28 j28Var2 = j28Var;
                if (j28Var == null) {
                    xl3 xl3Var2 = am3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(bm.M(2.0f));
                    obj.c = xl3Var2;
                    bm3Var.X0 = obj;
                    j28Var2 = obj;
                }
                j28Var2.d = mr1Var;
                j28Var2.h = 0.0f;
                j28Var2.g = 0.0f;
                j28Var2.e = System.currentTimeMillis();
                j28Var2.c.invalidate();
                return;
            }
            mr1Var.run();
            return;
        }
        bm3Var.Y0 = null;
    }
}
