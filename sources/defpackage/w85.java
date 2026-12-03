package defpackage;

import android.view.View;
public final class w85 implements View.OnClickListener {
    public final byte a;
    public final g95 b;

    public w85(g95 g95Var, byte b) {
        this.a = b;
        this.b = g95Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        g95 g95Var = this.b;
        switch (b) {
            case 0:
                if (!g95Var.a() && !g95Var.d) {
                    g95Var.d = false;
                    if (!g95Var.f) {
                        g95Var.f = true;
                        g95Var.b.c();
                    }
                    if (!g95Var.e) {
                        g95Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!g95Var.a() && !g95Var.d) {
                    g95Var.d = false;
                    if (!g95Var.f) {
                        g95Var.f = true;
                        g95Var.b.c();
                    }
                    if (!g95Var.e) {
                        g95Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
