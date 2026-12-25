package defpackage;

import android.view.View;
public final class xx9 implements Runnable {
    public final byte a;
    public final az9 b;
    public final mn0 c;
    public final int d;

    public xx9(az9 az9Var, mn0 mn0Var, int i, byte b) {
        this.a = b;
        this.b = az9Var;
        this.c = mn0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        mn0 mn0Var = this.c;
        az9 az9Var = this.b;
        switch (b) {
            case 0:
                if (mn0Var != null) {
                    view = az9Var.L1(mn0Var);
                }
                if (view instanceof v2a) {
                    v2a v2aVar = (v2a) view;
                    v2aVar.A();
                    v2aVar.getEditText().setSelection(Math.min(i, v2aVar.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (mn0Var != null) {
                    view = az9Var.L1(mn0Var);
                }
                if (view instanceof v2a) {
                    v2a v2aVar2 = (v2a) view;
                    v2aVar2.A();
                    v2aVar2.getEditText().setSelection(Math.min(i, v2aVar2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View L1 = az9Var.L1(mn0Var);
                if (L1 instanceof v2a) {
                    v2a v2aVar3 = (v2a) L1;
                    v2aVar3.A();
                    v2aVar3.getEditText().setSelection(Math.max(0, Math.min(i, v2aVar3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View L12 = az9Var.L1(mn0Var);
                if (L12 instanceof v2a) {
                    v2a v2aVar4 = (v2a) L12;
                    v2aVar4.A();
                    v2aVar4.getEditText().setSelection(Math.max(0, Math.min(i, v2aVar4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View L13 = az9Var.L1(mn0Var);
                if (L13 instanceof v2a) {
                    v2a v2aVar5 = (v2a) L13;
                    v2aVar5.A();
                    v2aVar5.getEditText().setSelection(Math.max(0, Math.min(i, v2aVar5.getEditText().length())));
                    return;
                }
                return;
            default:
                View L14 = az9Var.L1(mn0Var);
                if (L14 instanceof v2a) {
                    v2a v2aVar6 = (v2a) L14;
                    v2aVar6.A();
                    v2aVar6.getEditText().setSelection(Math.max(0, Math.min(i, v2aVar6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
