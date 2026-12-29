package defpackage;

import android.view.View;
public final class w06 implements View.OnClickListener {
    public final byte a;
    public final h16 b;
    public final Runnable c;

    public w06(h16 h16Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = h16Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        h16 h16Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (h16Var.Q) {
                    h16Var.v();
                    return;
                }
                return;
            case 1:
                h16Var.v();
                runnable.run();
                return;
            case 2:
                if (runnable != null) {
                    int i = -h16Var.R;
                    h16Var.R = i;
                    nm.F3(i, view, null);
                    oy0.APP_ERROR.a();
                    runnable.run();
                    return;
                }
                return;
            case 3:
                if (runnable != null) {
                    runnable.run();
                }
                if (h16Var.Q) {
                    h16Var.v();
                    return;
                }
                return;
            case 4:
                runnable.run();
                if (h16Var.Q) {
                    h16Var.v();
                    return;
                }
                return;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (h16Var.Q) {
                    h16Var.v();
                    return;
                }
                return;
        }
    }
}
