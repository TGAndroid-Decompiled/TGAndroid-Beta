package defpackage;

import android.view.View;
public final class xu8 implements View.OnClickListener {
    public final byte a;
    public final yu8 b;
    public final Runnable c;

    public xu8(yu8 yu8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = yu8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        yu8 yu8Var = this.b;
        switch (b) {
            case 0:
                e5b e5bVar = yu8Var.d;
                if (e5bVar.L) {
                    yu8Var.L = runnable;
                    e5bVar.a(true);
                    return;
                }
                return;
            default:
                e5b e5bVar2 = yu8Var.d;
                if (e5bVar2.L) {
                    yu8Var.L = runnable;
                    e5bVar2.a(true);
                    return;
                }
                return;
        }
    }
}
