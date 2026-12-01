package defpackage;

import android.view.View;
public final class xw5 implements View.OnClickListener {
    public final byte a;
    public final hx5 b;
    public final Runnable c;

    public xw5(hx5 hx5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = hx5Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        hx5 hx5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (hx5Var.O) {
                    hx5Var.v();
                    return;
                }
                return;
            case 1:
                hx5Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -hx5Var.P;
                    hx5Var.P = i;
                    gl.B3(i, view, null);
                    jx0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (hx5Var.O) {
                    hx5Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (hx5Var.O) {
                    hx5Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (hx5Var.O) {
                    hx5Var.v();
                    return;
                }
                return;
        }
    }
}
