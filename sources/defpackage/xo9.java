package defpackage;

import android.view.View;
public final class xo9 implements Runnable {
    public final byte a;
    public final cq9 b;
    public final wl0 c;
    public final int d;

    public xo9(cq9 cq9Var, wl0 wl0Var, int i, byte b) {
        this.a = b;
        this.b = cq9Var;
        this.c = wl0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        wl0 wl0Var = this.c;
        cq9 cq9Var = this.b;
        switch (b) {
            case 0:
                if (wl0Var != null) {
                    view = cq9Var.J1(wl0Var);
                }
                if (view instanceof xt9) {
                    xt9 xt9Var = (xt9) view;
                    xt9Var.A();
                    xt9Var.getEditText().setSelection(Math.min(i, xt9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (wl0Var != null) {
                    view = cq9Var.J1(wl0Var);
                }
                if (view instanceof xt9) {
                    xt9 xt9Var2 = (xt9) view;
                    xt9Var2.A();
                    xt9Var2.getEditText().setSelection(Math.min(i, xt9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View J1 = cq9Var.J1(wl0Var);
                if (J1 instanceof xt9) {
                    xt9 xt9Var3 = (xt9) J1;
                    xt9Var3.A();
                    xt9Var3.getEditText().setSelection(Math.max(0, Math.min(i, xt9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View J12 = cq9Var.J1(wl0Var);
                if (J12 instanceof xt9) {
                    xt9 xt9Var4 = (xt9) J12;
                    xt9Var4.A();
                    xt9Var4.getEditText().setSelection(Math.max(0, Math.min(i, xt9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View J13 = cq9Var.J1(wl0Var);
                if (J13 instanceof xt9) {
                    xt9 xt9Var5 = (xt9) J13;
                    xt9Var5.A();
                    xt9Var5.getEditText().setSelection(Math.max(0, Math.min(i, xt9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View J14 = cq9Var.J1(wl0Var);
                if (J14 instanceof xt9) {
                    xt9 xt9Var6 = (xt9) J14;
                    xt9Var6.A();
                    xt9Var6.getEditText().setSelection(Math.max(0, Math.min(i, xt9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
