package defpackage;

import android.view.View;
public final class yn9 implements Runnable {
    public final byte a;
    public final dp9 b;
    public final kl0 c;

    public yn9(dp9 dp9Var, kl0 kl0Var, byte b) {
        this.a = b;
        this.b = dp9Var;
        this.c = kl0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        kl0 kl0Var = this.c;
        dp9 dp9Var = this.b;
        switch (b) {
            case 0:
                dp9Var.f3(kl0Var);
                return;
            case 1:
                View I1 = dp9Var.I1(kl0Var);
                if (I1 instanceof zs9) {
                    zs9 zs9Var = (zs9) I1;
                    zs9Var.A();
                    zs9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                dp9Var.f3(kl0Var);
                return;
            case 3:
                dp9Var.e3(kl0Var, true);
                return;
            case 4:
                dp9Var.e3(kl0Var, false);
                return;
            case 5:
                dp9Var.e3(kl0Var, true);
                return;
            case 6:
                dp9Var.f3(kl0Var);
                return;
            case 7:
                dp9Var.d3(kl0Var, false);
                return;
            case 8:
                dp9Var.d3(kl0Var, true);
                return;
            case 9:
                dp9Var.d3(kl0Var, true);
                return;
            case 10:
                dp9Var.f3(kl0Var);
                return;
            case 11:
                dp9Var.e3(kl0Var, false);
                return;
            case 12:
                dp9Var.d3(kl0Var, true);
                return;
            case 13:
                View I12 = dp9Var.I1(kl0Var);
                if (I12 instanceof ltb) {
                    dp9Var.v3.a0(0, 0, (ltb) I12);
                    return;
                }
                return;
            case 14:
                View I13 = dp9Var.I1(kl0Var);
                if (I13 instanceof ltb) {
                    if (I13 instanceof zs9) {
                        i = ((zs9) I13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    dp9Var.v3.a0(0, i, (ltb) I13);
                    return;
                }
                return;
            case 15:
                dp9Var.h3(kl0Var);
                return;
            case 16:
                dp9Var.f3(kl0Var);
                return;
            case 17:
                View I14 = dp9Var.I1(kl0Var);
                if (I14 instanceof zs9) {
                    zs9 zs9Var2 = (zs9) I14;
                    zs9Var2.A();
                    zs9Var2.getEditText().setSelection(zs9Var2.getEditText().length());
                    return;
                } else if (I14 instanceof ls9) {
                    ls9 ls9Var = (ls9) I14;
                    if (ls9Var.getGrid().getChildCount() > 0) {
                        View childAt = ls9Var.getGrid().getChildAt(0);
                        if (childAt instanceof os9) {
                            ((os9) childAt).a.P();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                dp9Var.g3(kl0Var);
                return;
            case 19:
                View I15 = dp9Var.I1(kl0Var);
                if (I15 instanceof hm9) {
                    ((hm9) I15).d.P();
                    return;
                }
                return;
            case 20:
                dp9Var.g3(kl0Var);
                return;
            case 21:
                View I16 = dp9Var.I1(kl0Var);
                if (I16 instanceof zs9) {
                    zs9 zs9Var3 = (zs9) I16;
                    zs9Var3.A();
                    zs9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                dp9Var.j5(kl0Var, "");
                return;
            case 23:
                dp9Var.g3(kl0Var);
                return;
            case 24:
                View I17 = dp9Var.I1(kl0Var);
                if (I17 instanceof zs9) {
                    zs9 zs9Var4 = (zs9) I17;
                    zs9Var4.A();
                    zs9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                dp9Var.f3(kl0Var);
                return;
            case 26:
                dp9Var.f3(kl0Var);
                return;
            case 27:
                dp9Var.f3(kl0Var);
                return;
            case 28:
                dp9Var.f3(kl0Var);
                return;
            default:
                dp9Var.f3(kl0Var);
                return;
        }
    }
}
