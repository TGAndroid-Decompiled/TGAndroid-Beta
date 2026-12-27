package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class x62 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final vh7 b;
    public final boolean c;
    public final ViewGroup d;
    public final no9 e;

    public x62(no9 no9Var, ViewGroup viewGroup, vh7 vh7Var, boolean z, byte b) {
        this.a = b;
        this.e = no9Var;
        this.d = viewGroup;
        this.b = vh7Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        no9 no9Var = this.e;
        ViewGroup viewGroup = this.d;
        vh7 vh7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                rxa rxaVar = (rxa) viewGroup;
                rxaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                y62 y62Var = (y62) no9Var;
                gp4 gp4Var = y62Var.L;
                z62 z62Var = y62Var.b0;
                if (z62Var.d.k2.M()) {
                    int i1 = vh7Var.i1();
                    gp4Var.a = vh7.E0(vh7Var.k);
                    gp4Var.b = i1;
                    rxaVar.b(z62Var.l0.containsKey(gp4Var), z);
                } else {
                    rxaVar.b(false, z);
                }
                return true;
            case 1:
                vl3 vl3Var = (vl3) viewGroup;
                vl3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                op4 op4Var = ((hp4) no9Var).c;
                if (op4Var.s0.z()) {
                    gp4 gp4Var2 = op4Var.W;
                    int i12 = vh7Var.i1();
                    gp4Var2.a = vh7.E0(vh7Var.k);
                    gp4Var2.b = i12;
                    vl3Var.a0(op4Var.s0.b(op4Var.W), z);
                } else {
                    vl3Var.a0(false, z);
                }
                return true;
            case 2:
                rxa rxaVar2 = (rxa) viewGroup;
                rxaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                op4 op4Var2 = ((jp4) no9Var).w;
                if (op4Var2.s0.z()) {
                    gp4 gp4Var3 = op4Var2.W;
                    int i13 = vh7Var.i1();
                    gp4Var3.a = vh7.E0(vh7Var.k);
                    gp4Var3.b = i13;
                    rxaVar2.b(op4Var2.s0.b(op4Var2.W), z);
                } else {
                    rxaVar2.b(false, z);
                }
                return true;
            case 3:
                nxa nxaVar = (nxa) viewGroup;
                nxaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                op4 op4Var3 = ((jp4) no9Var).w;
                if (op4Var3.s0.z()) {
                    gp4 gp4Var4 = op4Var3.W;
                    int i14 = vh7Var.i1();
                    gp4Var4.a = vh7.E0(vh7Var.k);
                    gp4Var4.b = i14;
                    nxaVar.e(op4Var3.s0.b(op4Var3.W), z);
                } else {
                    nxaVar.e(false, z);
                }
                return true;
            default:
                uxa uxaVar = (uxa) viewGroup;
                uxaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                op4 op4Var4 = ((lp4) no9Var).w;
                if (op4Var4.s0.z()) {
                    gp4 gp4Var5 = op4Var4.W;
                    int i15 = vh7Var.i1();
                    gp4Var5.a = vh7.E0(vh7Var.k);
                    gp4Var5.b = i15;
                    uxaVar.f(op4Var4.s0.b(op4Var4.W), z);
                } else {
                    uxaVar.f(false, z);
                }
                return true;
        }
    }
}
