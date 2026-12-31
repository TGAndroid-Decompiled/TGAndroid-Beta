package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class w32 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final z77 b;
    public final boolean c;
    public final ViewGroup d;
    public final qb9 e;

    public w32(qb9 qb9Var, ViewGroup viewGroup, z77 z77Var, boolean z, byte b) {
        this.a = b;
        this.e = qb9Var;
        this.d = viewGroup;
        this.b = z77Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        qb9 qb9Var = this.e;
        ViewGroup viewGroup = this.d;
        z77 z77Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                qia qiaVar = (qia) viewGroup;
                qiaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                x32 x32Var = (x32) qb9Var;
                bj4 bj4Var = x32Var.L;
                y32 y32Var = x32Var.b0;
                if (y32Var.d.k2.M()) {
                    int j1 = z77Var.j1();
                    bj4Var.a = z77.E0(z77Var.k);
                    bj4Var.b = j1;
                    qiaVar.b(y32Var.l0.containsKey(bj4Var), z);
                } else {
                    qiaVar.b(false, z);
                }
                return true;
            case 1:
                hh3 hh3Var = (hh3) viewGroup;
                hh3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                hj4 hj4Var = (hj4) ((xc) qb9Var).d;
                if (hj4Var.s0.R()) {
                    bj4 bj4Var2 = hj4Var.W;
                    int j12 = z77Var.j1();
                    bj4Var2.a = z77.E0(z77Var.k);
                    bj4Var2.b = j12;
                    hh3Var.a0(hj4Var.s0.g(hj4Var.W), z);
                } else {
                    hh3Var.a0(false, z);
                }
                return true;
            case 2:
                qia qiaVar2 = (qia) viewGroup;
                qiaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                hj4 hj4Var2 = ((dj4) qb9Var).w;
                if (hj4Var2.s0.R()) {
                    bj4 bj4Var3 = hj4Var2.W;
                    int j13 = z77Var.j1();
                    bj4Var3.a = z77.E0(z77Var.k);
                    bj4Var3.b = j13;
                    qiaVar2.b(hj4Var2.s0.g(hj4Var2.W), z);
                } else {
                    qiaVar2.b(false, z);
                }
                return true;
            case 3:
                mia miaVar = (mia) viewGroup;
                miaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                hj4 hj4Var3 = ((dj4) qb9Var).w;
                if (hj4Var3.s0.R()) {
                    bj4 bj4Var4 = hj4Var3.W;
                    int j14 = z77Var.j1();
                    bj4Var4.a = z77.E0(z77Var.k);
                    bj4Var4.b = j14;
                    miaVar.e(hj4Var3.s0.g(hj4Var3.W), z);
                } else {
                    miaVar.e(false, z);
                }
                return true;
            default:
                tia tiaVar = (tia) viewGroup;
                tiaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                hj4 hj4Var4 = ((fj4) qb9Var).w;
                if (hj4Var4.s0.R()) {
                    bj4 bj4Var5 = hj4Var4.W;
                    int j15 = z77Var.j1();
                    bj4Var5.a = z77.E0(z77Var.k);
                    bj4Var5.b = j15;
                    tiaVar.f(hj4Var4.s0.g(hj4Var4.W), z);
                } else {
                    tiaVar.f(false, z);
                }
                return true;
        }
    }
}
