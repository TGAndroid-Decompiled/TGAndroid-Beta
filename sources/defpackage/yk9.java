package defpackage;

import android.view.View;
public final class yk9 implements Runnable {
    public final byte a;
    public final em9 b;
    public final mk0 c;

    public yk9(em9 em9Var, mk0 mk0Var, byte b) {
        this.a = b;
        this.b = em9Var;
        this.c = mk0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        mk0 mk0Var = this.c;
        em9 em9Var = this.b;
        switch (b) {
            case 0:
                em9Var.c3(mk0Var);
                return;
            case 1:
                View F1 = em9Var.F1(mk0Var);
                if (F1 instanceof aq9) {
                    aq9 aq9Var = (aq9) F1;
                    aq9Var.A();
                    aq9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                em9Var.c3(mk0Var);
                return;
            case 3:
                em9Var.b3(mk0Var, true);
                return;
            case 4:
                em9Var.b3(mk0Var, false);
                return;
            case 5:
                em9Var.b3(mk0Var, true);
                return;
            case 6:
                em9Var.c3(mk0Var);
                return;
            case 7:
                em9Var.a3(mk0Var, false);
                return;
            case 8:
                em9Var.a3(mk0Var, true);
                return;
            case 9:
                em9Var.a3(mk0Var, true);
                return;
            case 10:
                em9Var.c3(mk0Var);
                return;
            case 11:
                em9Var.b3(mk0Var, false);
                return;
            case 12:
                em9Var.a3(mk0Var, true);
                return;
            case 13:
                View F12 = em9Var.F1(mk0Var);
                if (F12 instanceof xpb) {
                    em9Var.v3.a0(0, 0, (xpb) F12);
                    return;
                }
                return;
            case 14:
                View F13 = em9Var.F1(mk0Var);
                if (F13 instanceof xpb) {
                    if (F13 instanceof aq9) {
                        i = ((aq9) F13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    em9Var.v3.a0(0, i, (xpb) F13);
                    return;
                }
                return;
            case 15:
                em9Var.e3(mk0Var);
                return;
            case 16:
                em9Var.c3(mk0Var);
                return;
            case 17:
                View F14 = em9Var.F1(mk0Var);
                if (F14 instanceof aq9) {
                    aq9 aq9Var2 = (aq9) F14;
                    aq9Var2.A();
                    aq9Var2.getEditText().setSelection(aq9Var2.getEditText().length());
                    return;
                } else if (F14 instanceof np9) {
                    np9 np9Var = (np9) F14;
                    if (np9Var.getGrid().getChildCount() > 0) {
                        View childAt = np9Var.getGrid().getChildAt(0);
                        if (childAt instanceof qp9) {
                            ((qp9) childAt).a.O();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                em9Var.d3(mk0Var);
                return;
            case 19:
                View F15 = em9Var.F1(mk0Var);
                if (F15 instanceof hj9) {
                    ((hj9) F15).d.O();
                    return;
                }
                return;
            case 20:
                em9Var.d3(mk0Var);
                return;
            case 21:
                View F16 = em9Var.F1(mk0Var);
                if (F16 instanceof aq9) {
                    aq9 aq9Var3 = (aq9) F16;
                    aq9Var3.A();
                    aq9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                em9Var.g5(mk0Var, "");
                return;
            case 23:
                em9Var.d3(mk0Var);
                return;
            case 24:
                View F17 = em9Var.F1(mk0Var);
                if (F17 instanceof aq9) {
                    aq9 aq9Var4 = (aq9) F17;
                    aq9Var4.A();
                    aq9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                em9Var.c3(mk0Var);
                return;
            case 26:
                em9Var.c3(mk0Var);
                return;
            case 27:
                em9Var.c3(mk0Var);
                return;
            case 28:
                em9Var.c3(mk0Var);
                return;
            default:
                em9Var.c3(mk0Var);
                return;
        }
    }
}
