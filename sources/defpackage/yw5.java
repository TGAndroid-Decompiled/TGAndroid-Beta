package defpackage;

import android.view.View;
public final class yw5 implements View.OnClickListener {
    public final byte a;
    public final ix5 b;
    public final Runnable c;

    public yw5(ix5 ix5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ix5Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ix5 ix5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (ix5Var.O) {
                    ix5Var.v();
                    return;
                }
                return;
            case 1:
                ix5Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -ix5Var.P;
                    ix5Var.P = i;
                    gl.B3(i, view, null);
                    jx0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (ix5Var.O) {
                    ix5Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (ix5Var.O) {
                    ix5Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (ix5Var.O) {
                    ix5Var.v();
                    return;
                }
                return;
        }
    }
}
