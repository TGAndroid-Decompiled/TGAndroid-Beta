package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class ym3 extends k16 {
    public ci9 e;
    public boolean f;
    public boolean g;
    public final zm3 h;
    public final an3 i;

    public ym3(an3 an3Var, zm3 zm3Var) {
        this.i = an3Var;
        this.h = zm3Var;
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
        an3 an3Var;
        yi3 yi3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (yi3Var = (an3Var = this.i).c1) != null) {
            nm.i3(new de(yi3Var, (byte) 1), this.h.y.e);
            an3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.ci9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym3.f(androidx.recyclerview.widget.RecyclerView, ci9):int");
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
    public final boolean o(RecyclerView recyclerView, ci9 ci9Var, ci9 ci9Var2) {
        char c;
        an3 an3Var = this.i;
        ArrayList arrayList = an3Var.f1;
        View view = ci9Var2.a;
        char c2 = 0;
        if (view instanceof yi3) {
            long dialogId = ((yi3) view).getDialogId();
            g0c g0cVar = (g0c) an3Var.getMessagesController().W.f(dialogId);
            if (g0cVar != null && an3Var.P3(g0cVar) && !gj3.C(dialogId)) {
                int b = ci9Var.b();
                int b2 = ci9Var2.b();
                zm3 zm3Var = this.h;
                if (zm3Var.a.getItemAnimator() == null) {
                    zm3Var.a.setItemAnimator(zm3Var.y);
                }
                hl3 hl3Var = zm3Var.d;
                an3 an3Var2 = hl3Var.V;
                int i = hl3Var.J;
                ArrayList v3 = an3Var2.v3(i, hl3Var.h, hl3Var.r, false);
                int H = hl3Var.H(b);
                int H2 = hl3Var.H(b2);
                g0c g0cVar2 = (g0c) v3.get(H);
                g0c g0cVar3 = (g0c) v3.get(H2);
                int i2 = hl3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = g0cVar2.pinnedNum;
                    g0cVar2.pinnedNum = g0cVar3.pinnedNum;
                    g0cVar3.pinnedNum = i3;
                } else {
                    sj7[] sj7VarArr = mk7.w1(i).Q;
                    if (hl3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = sj7VarArr[c].j;
                    int i4 = longSparseIntArray.get(g0cVar2.id);
                    longSparseIntArray.put(g0cVar2.id, longSparseIntArray.get(g0cVar3.id));
                    longSparseIntArray.put(g0cVar3.id, i4);
                }
                Collections.swap(v3, H, H2);
                hl3Var.S(null);
                int i5 = an3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    an3Var.e1 = true;
                    return true;
                }
                sj7[] sj7VarArr2 = an3Var.getMessagesController().Q;
                if (an3Var.i0[0].s == 8) {
                    c2 = 1;
                }
                sj7 sj7Var = sj7VarArr2[c2];
                if (!arrayList.contains(sj7Var)) {
                    arrayList.add(sj7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(ci9 ci9Var, int i) {
        if (ci9Var != null) {
            this.h.a.j1(false);
        }
        this.e = ci9Var;
        if (ci9Var != null) {
            View view = ci9Var.a;
            if (view instanceof yi3) {
                ((yi3) view).w = false;
            }
        }
    }

    @Override
    public final void r(ci9 ci9Var) {
        int i;
        an3 an3Var = this.i;
        if (ci9Var != null) {
            yi3 yi3Var = (yi3) ci9Var.a;
            long dialogId = yi3Var.getDialogId();
            boolean C = gj3.C(dialogId);
            int i2 = 0;
            zm3 zm3Var = this.h;
            if (C) {
                wm3 wm3Var = zm3Var.a;
                int i3 = wm3.F3;
                wm3Var.L1(false, yi3Var);
                return;
            }
            g0c g0cVar = (g0c) an3Var.getMessagesController().W.f(dialogId);
            if (g0cVar == null) {
                return;
            }
            if (!an3Var.getMessagesController().K2(dialogId, false) && an3Var.b3 == 0) {
                i = ((e) an3Var).currentAccount;
                if (apa.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (g0cVar.unread_count > 0 || g0cVar.unread_mark) {
                        i2 = 1;
                    }
                    an3Var.S2 = i2;
                    an3Var.S4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (qe2.Y(an3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                an3Var.S4(arrayList2, 111, true, false, null);
                return;
            }
            an3Var.b1 = yi3Var;
            kr1 kr1Var = new kr1(this, g0cVar, zm3Var.d.b(), ci9Var.b(), (byte) 4);
            an3Var.c5(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                g58 g58Var = an3Var.a1;
                g58 g58Var2 = g58Var;
                if (g58Var == null) {
                    wm3 wm3Var2 = zm3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(nm.M(2.0f));
                    obj.c = wm3Var2;
                    an3Var.a1 = obj;
                    g58Var2 = obj;
                }
                g58Var2.d = kr1Var;
                g58Var2.h = 0.0f;
                g58Var2.g = 0.0f;
                g58Var2.e = System.currentTimeMillis();
                g58Var2.c.invalidate();
                return;
            }
            kr1Var.run();
            return;
        }
        an3Var.b1 = null;
    }
}
