package defpackage;

import android.view.View;
public final class vx9 implements Runnable {
    public final byte a;
    public final az9 b;
    public final mn0 c;

    public vx9(az9 az9Var, mn0 mn0Var, byte b) {
        this.a = b;
        this.b = az9Var;
        this.c = mn0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        mn0 mn0Var = this.c;
        az9 az9Var = this.b;
        switch (b) {
            case 0:
                az9Var.i3(mn0Var);
                return;
            case 1:
                View L1 = az9Var.L1(mn0Var);
                if (L1 instanceof v2a) {
                    v2a v2aVar = (v2a) L1;
                    v2aVar.A();
                    v2aVar.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                az9Var.i3(mn0Var);
                return;
            case 3:
                az9Var.h3(mn0Var, true);
                return;
            case 4:
                az9Var.h3(mn0Var, false);
                return;
            case 5:
                az9Var.h3(mn0Var, true);
                return;
            case 6:
                az9Var.i3(mn0Var);
                return;
            case 7:
                az9Var.g3(mn0Var, false);
                return;
            case 8:
                az9Var.g3(mn0Var, true);
                return;
            case 9:
                az9Var.g3(mn0Var, true);
                return;
            case 10:
                az9Var.i3(mn0Var);
                return;
            case 11:
                az9Var.h3(mn0Var, false);
                return;
            case 12:
                az9Var.g3(mn0Var, true);
                return;
            case 13:
                View L12 = az9Var.L1(mn0Var);
                if (L12 instanceof e5c) {
                    az9Var.y3.a0(0, 0, (e5c) L12);
                    return;
                }
                return;
            case 14:
                View L13 = az9Var.L1(mn0Var);
                if (L13 instanceof e5c) {
                    if (L13 instanceof v2a) {
                        i = ((v2a) L13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    az9Var.y3.a0(0, i, (e5c) L13);
                    return;
                }
                return;
            case 15:
                az9Var.k3(mn0Var);
                return;
            case 16:
                az9Var.i3(mn0Var);
                return;
            case 17:
                View L14 = az9Var.L1(mn0Var);
                if (L14 instanceof v2a) {
                    v2a v2aVar2 = (v2a) L14;
                    v2aVar2.A();
                    v2aVar2.getEditText().setSelection(v2aVar2.getEditText().length());
                    return;
                } else if (L14 instanceof i2a) {
                    i2a i2aVar = (i2a) L14;
                    if (i2aVar.getGrid().getChildCount() > 0) {
                        View childAt = i2aVar.getGrid().getChildAt(0);
                        if (childAt instanceof l2a) {
                            ((l2a) childAt).a.P();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                az9Var.j3(mn0Var);
                return;
            case 19:
                View L15 = az9Var.L1(mn0Var);
                if (L15 instanceof dw9) {
                    ((dw9) L15).d.P();
                    return;
                }
                return;
            case 20:
                az9Var.j3(mn0Var);
                return;
            case 21:
                View L16 = az9Var.L1(mn0Var);
                if (L16 instanceof v2a) {
                    v2a v2aVar3 = (v2a) L16;
                    v2aVar3.A();
                    v2aVar3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                az9Var.m5(mn0Var, "");
                return;
            case 23:
                az9Var.j3(mn0Var);
                return;
            case 24:
                View L17 = az9Var.L1(mn0Var);
                if (L17 instanceof v2a) {
                    v2a v2aVar4 = (v2a) L17;
                    v2aVar4.A();
                    v2aVar4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                az9Var.i3(mn0Var);
                return;
            case 26:
                az9Var.i3(mn0Var);
                return;
            case 27:
                az9Var.i3(mn0Var);
                return;
            case 28:
                az9Var.i3(mn0Var);
                return;
            default:
                az9Var.i3(mn0Var);
                return;
        }
    }
}
