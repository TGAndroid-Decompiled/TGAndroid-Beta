package defpackage;

import android.view.View;
public final class xt8 implements View.OnClickListener {
    public final byte a;
    public final yt8 b;
    public final Runnable c;

    public xt8(yt8 yt8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = yt8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        yt8 yt8Var = this.b;
        switch (b) {
            case 0:
                e4b e4bVar = yt8Var.d;
                if (e4bVar.L) {
                    yt8Var.L = runnable;
                    e4bVar.a(true);
                    return;
                }
                return;
            default:
                e4b e4bVar2 = yt8Var.d;
                if (e4bVar2.L) {
                    yt8Var.L = runnable;
                    e4bVar2.a(true);
                    return;
                }
                return;
        }
    }
}
