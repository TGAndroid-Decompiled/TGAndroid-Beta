package defpackage;

import android.view.View;
public final class yl9 implements Runnable {
    public final byte a;
    public final en9 b;
    public final xk0 c;

    public yl9(en9 en9Var, xk0 xk0Var, byte b) {
        this.a = b;
        this.b = en9Var;
        this.c = xk0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        xk0 xk0Var = this.c;
        en9 en9Var = this.b;
        switch (b) {
            case 0:
                en9Var.f3(xk0Var);
                return;
            case 1:
                View I1 = en9Var.I1(xk0Var);
                if (I1 instanceof ar9) {
                    ar9 ar9Var = (ar9) I1;
                    ar9Var.A();
                    ar9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                en9Var.f3(xk0Var);
                return;
            case 3:
                en9Var.e3(xk0Var, true);
                return;
            case 4:
                en9Var.e3(xk0Var, false);
                return;
            case 5:
                en9Var.e3(xk0Var, true);
                return;
            case 6:
                en9Var.f3(xk0Var);
                return;
            case 7:
                en9Var.d3(xk0Var, false);
                return;
            case 8:
                en9Var.d3(xk0Var, true);
                return;
            case 9:
                en9Var.d3(xk0Var, true);
                return;
            case 10:
                en9Var.f3(xk0Var);
                return;
            case 11:
                en9Var.e3(xk0Var, false);
                return;
            case 12:
                en9Var.d3(xk0Var, true);
                return;
            case 13:
                View I12 = en9Var.I1(xk0Var);
                if (I12 instanceof arb) {
                    en9Var.v3.a0(0, 0, (arb) I12);
                    return;
                }
                return;
            case 14:
                View I13 = en9Var.I1(xk0Var);
                if (I13 instanceof arb) {
                    if (I13 instanceof ar9) {
                        i = ((ar9) I13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    en9Var.v3.a0(0, i, (arb) I13);
                    return;
                }
                return;
            case 15:
                en9Var.h3(xk0Var);
                return;
            case 16:
                en9Var.f3(xk0Var);
                return;
            case 17:
                View I14 = en9Var.I1(xk0Var);
                if (I14 instanceof ar9) {
                    ar9 ar9Var2 = (ar9) I14;
                    ar9Var2.A();
                    ar9Var2.getEditText().setSelection(ar9Var2.getEditText().length());
                    return;
                } else if (I14 instanceof nq9) {
                    nq9 nq9Var = (nq9) I14;
                    if (nq9Var.getGrid().getChildCount() > 0) {
                        View childAt = nq9Var.getGrid().getChildAt(0);
                        if (childAt instanceof qq9) {
                            ((qq9) childAt).a.O();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                en9Var.g3(xk0Var);
                return;
            case 19:
                View I15 = en9Var.I1(xk0Var);
                if (I15 instanceof hk9) {
                    ((hk9) I15).d.O();
                    return;
                }
                return;
            case 20:
                en9Var.g3(xk0Var);
                return;
            case 21:
                View I16 = en9Var.I1(xk0Var);
                if (I16 instanceof ar9) {
                    ar9 ar9Var3 = (ar9) I16;
                    ar9Var3.A();
                    ar9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                en9Var.j5(xk0Var, "");
                return;
            case 23:
                en9Var.g3(xk0Var);
                return;
            case 24:
                View I17 = en9Var.I1(xk0Var);
                if (I17 instanceof ar9) {
                    ar9 ar9Var4 = (ar9) I17;
                    ar9Var4.A();
                    ar9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                en9Var.f3(xk0Var);
                return;
            case 26:
                en9Var.f3(xk0Var);
                return;
            case 27:
                en9Var.f3(xk0Var);
                return;
            case 28:
                en9Var.f3(xk0Var);
                return;
            default:
                en9Var.f3(xk0Var);
                return;
        }
    }
}
