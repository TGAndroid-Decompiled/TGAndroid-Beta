package defpackage;

import android.view.View;
public final class zl8 implements View.OnClickListener {
    public final byte a;
    public final am8 b;
    public final Runnable c;

    public zl8(am8 am8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = am8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        am8 am8Var = this.b;
        switch (b) {
            case 0:
                gua guaVar = am8Var.d;
                if (guaVar.I) {
                    am8Var.I = runnable;
                    guaVar.a(true);
                    return;
                }
                return;
            default:
                gua guaVar2 = am8Var.d;
                if (guaVar2.I) {
                    am8Var.I = runnable;
                    guaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
