package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ys1 extends d0i {
    public final byte a;
    public final Object b;

    public ys1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        xa7 xa7Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) obj;
                yv1Var.T9 = !z;
                if (z) {
                    if (yv1Var.E9 != null) {
                        yv1Var.Qc(0.0f);
                        yv1Var.E9 = null;
                    }
                    yv1Var.F9 = false;
                    yv1Var.L9 = false;
                    tt1 tt1Var = yv1Var.N9;
                    if (tt1Var != null) {
                        nm.r(tt1Var.L);
                        tt1Var.a();
                    }
                }
                yv1Var.wd();
                return;
            case 1:
                qb7 qb7Var = (qb7) obj;
                lb7 lb7Var = qb7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = qb7Var.s;
                wb7 wb7Var = qb7Var.g0;
                if (wb7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (lb7Var.v - lb7Var.u > gj7.w1(wb7Var.x).r4.d2.f()) {
                        qb7Var.f();
                        return;
                    } else {
                        jhe jheVar = lb7Var.W;
                        if (jheVar != null) {
                            xa7Var = ((od2) jheVar).getMessageObject();
                        }
                        xa7 a = qb7Var.a(xa7Var);
                        bb7 bb7Var = wb7Var.d;
                        if (bb7Var.d == null) {
                            int i = lb7Var.u;
                            bb7Var.e = i;
                            int i2 = lb7Var.v;
                            bb7Var.f = i2;
                            bb7Var.d = pv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(qb7Var.M);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                bf8 bf8Var = (bf8) obj;
                xe8 xe8Var = bf8Var.u1;
                boolean w = bf8Var.o0.c0.w();
                qkb qkbVar = ((hkb) xe8Var).d;
                qkbVar.m1 = w;
                qkbVar.U();
                return;
        }
    }

    @Override
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                yv1 yv1Var = (yv1) this.b;
                aVar = ((e) yv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) yv1Var).actionBar;
                    if (aVar2.D()) {
                        yv1Var.S5(false);
                    }
                }
                yv1Var.o6();
                yv1Var.R3.j(58, 0L, null);
                return;
            default:
                return;
        }
    }
}
