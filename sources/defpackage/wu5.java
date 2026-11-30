package defpackage;

import android.view.View;
public final class wu5 implements View.OnClickListener {
    public final byte a;
    public final gv5 b;
    public final Runnable c;

    public wu5(gv5 gv5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = gv5Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        gv5 gv5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (gv5Var.O) {
                    gv5Var.v();
                    return;
                }
                return;
            case 1:
                gv5Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -gv5Var.P;
                    gv5Var.P = i;
                    gl.B3(i, view, null);
                    yw0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (gv5Var.O) {
                    gv5Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (gv5Var.O) {
                    gv5Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (gv5Var.O) {
                    gv5Var.v();
                    return;
                }
                return;
        }
    }
}
