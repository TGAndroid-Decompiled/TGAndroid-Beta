package defpackage;

import android.view.View;
public final class zv5 implements View.OnClickListener {
    public final byte a;
    public final jw5 b;
    public final Runnable c;

    public zv5(jw5 jw5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = jw5Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        jw5 jw5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (jw5Var.O) {
                    jw5Var.v();
                    return;
                }
                return;
            case 1:
                jw5Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -jw5Var.P;
                    jw5Var.P = i;
                    hl.B3(i, view, null);
                    yw0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                runnable.run();
                if (jw5Var.O) {
                    jw5Var.v();
                    return;
                }
                return;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (jw5Var.O) {
                    jw5Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (jw5Var.O) {
                    jw5Var.v();
                    return;
                }
                return;
        }
    }
}
