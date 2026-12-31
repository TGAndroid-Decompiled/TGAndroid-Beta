package defpackage;

import android.view.View;
public final class zz4 implements View.OnClickListener {
    public final byte a;
    public final d05 b;
    public final Runnable c;

    public zz4(d05 d05Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = d05Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        d05 d05Var = this.b;
        switch (b) {
            case 0:
                d05Var.c(runnable);
                return;
            default:
                d05Var.c(runnable);
                return;
        }
    }
}
