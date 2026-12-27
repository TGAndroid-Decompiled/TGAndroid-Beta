package defpackage;

import android.view.View;
public final class zy9 implements Runnable {
    public final byte a;
    public final uz9 b;
    public final jn0 c;

    public zy9(uz9 uz9Var, jn0 jn0Var, byte b) {
        this.a = b;
        this.b = uz9Var;
        this.c = jn0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jn0 jn0Var = this.c;
        uz9 uz9Var = this.b;
        switch (b) {
            case 0:
                View L1 = uz9Var.L1(jn0Var);
                if (L1 instanceof p3a) {
                    p3a p3aVar = (p3a) L1;
                    p3aVar.A();
                    p3aVar.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                uz9Var.i3(jn0Var);
                return;
            case 2:
                uz9Var.i3(jn0Var);
                return;
            case 3:
                uz9Var.j3(jn0Var);
                return;
            case 4:
                uz9Var.i3(jn0Var);
                return;
            default:
                uz9Var.i3(jn0Var);
                return;
        }
    }
}
