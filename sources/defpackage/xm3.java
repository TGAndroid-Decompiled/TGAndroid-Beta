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
public final class xm3 extends j16 {
    public kg9 e;
    public boolean f;
    public boolean g;
    public final ym3 h;
    public final zm3 i;

    public xm3(zm3 zm3Var, ym3 ym3Var) {
        this.i = zm3Var;
        this.h = ym3Var;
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
        zm3 zm3Var;
        xi3 xi3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (xi3Var = (zm3Var = this.i).c1) != null) {
            nm.i3(new de(xi3Var, (byte) 1), this.h.y.e);
            zm3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.kg9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xm3.f(androidx.recyclerview.widget.RecyclerView, kg9):int");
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
    public final boolean o(RecyclerView recyclerView, kg9 kg9Var, kg9 kg9Var2) {
        char c;
        zm3 zm3Var = this.i;
        ArrayList arrayList = zm3Var.f1;
        View view = kg9Var2.a;
        char c2 = 0;
        if (view instanceof xi3) {
            long dialogId = ((xi3) view).getDialogId();
            yxb yxbVar = (yxb) zm3Var.getMessagesController().W.f(dialogId);
            if (yxbVar != null && zm3Var.P3(yxbVar) && !fj3.C(dialogId)) {
                int b = kg9Var.b();
                int b2 = kg9Var2.b();
                ym3 ym3Var = this.h;
                if (ym3Var.a.getItemAnimator() == null) {
                    ym3Var.a.setItemAnimator(ym3Var.y);
                }
                gl3 gl3Var = ym3Var.d;
                zm3 zm3Var2 = gl3Var.V;
                int i = gl3Var.J;
                ArrayList v3 = zm3Var2.v3(i, gl3Var.h, gl3Var.r, false);
                int H = gl3Var.H(b);
                int H2 = gl3Var.H(b2);
                yxb yxbVar2 = (yxb) v3.get(H);
                yxb yxbVar3 = (yxb) v3.get(H2);
                int i2 = gl3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = yxbVar2.pinnedNum;
                    yxbVar2.pinnedNum = yxbVar3.pinnedNum;
                    yxbVar3.pinnedNum = i3;
                } else {
                    ni7[] ni7VarArr = gj7.w1(i).Q;
                    if (gl3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = ni7VarArr[c].j;
                    int i4 = longSparseIntArray.get(yxbVar2.id);
                    longSparseIntArray.put(yxbVar2.id, longSparseIntArray.get(yxbVar3.id));
                    longSparseIntArray.put(yxbVar3.id, i4);
                }
                Collections.swap(v3, H, H2);
                gl3Var.S(null);
                int i5 = zm3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    zm3Var.e1 = true;
                    return true;
                }
                ni7[] ni7VarArr2 = zm3Var.getMessagesController().Q;
                if (zm3Var.i0[0].s == 8) {
                    c2 = 1;
                }
                ni7 ni7Var = ni7VarArr2[c2];
                if (!arrayList.contains(ni7Var)) {
                    arrayList.add(ni7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(kg9 kg9Var, int i) {
        if (kg9Var != null) {
            this.h.a.j1(false);
        }
        this.e = kg9Var;
        if (kg9Var != null) {
            View view = kg9Var.a;
            if (view instanceof xi3) {
                ((xi3) view).w = false;
            }
        }
    }

    @Override
    public final void r(kg9 kg9Var) {
        int i;
        zm3 zm3Var = this.i;
        if (kg9Var != null) {
            xi3 xi3Var = (xi3) kg9Var.a;
            long dialogId = xi3Var.getDialogId();
            boolean C = fj3.C(dialogId);
            int i2 = 0;
            ym3 ym3Var = this.h;
            if (C) {
                vm3 vm3Var = ym3Var.a;
                int i3 = vm3.F3;
                vm3Var.L1(false, xi3Var);
                return;
            }
            yxb yxbVar = (yxb) zm3Var.getMessagesController().W.f(dialogId);
            if (yxbVar == null) {
                return;
            }
            if (!zm3Var.getMessagesController().K2(dialogId, false) && zm3Var.b3 == 0) {
                i = ((e) zm3Var).currentAccount;
                if (fna.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (yxbVar.unread_count > 0 || yxbVar.unread_mark) {
                        i2 = 1;
                    }
                    zm3Var.S2 = i2;
                    zm3Var.S4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (pe2.Y(zm3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                zm3Var.S4(arrayList2, 111, true, false, null);
                return;
            }
            zm3Var.b1 = xi3Var;
            ir1 ir1Var = new ir1(this, yxbVar, ym3Var.d.b(), kg9Var.b(), (byte) 4);
            zm3Var.c5(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                n38 n38Var = zm3Var.a1;
                n38 n38Var2 = n38Var;
                if (n38Var == null) {
                    vm3 vm3Var2 = ym3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(nm.M(2.0f));
                    obj.c = vm3Var2;
                    zm3Var.a1 = obj;
                    n38Var2 = obj;
                }
                n38Var2.d = ir1Var;
                n38Var2.h = 0.0f;
                n38Var2.g = 0.0f;
                n38Var2.e = System.currentTimeMillis();
                n38Var2.c.invalidate();
                return;
            }
            ir1Var.run();
            return;
        }
        zm3Var.b1 = null;
    }
}
