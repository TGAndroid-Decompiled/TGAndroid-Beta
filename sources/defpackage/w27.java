package defpackage;

import android.view.View;
public final class w27 implements View.OnClickListener {
    public final byte a;
    public final g37 b;

    public w27(g37 g37Var, byte b) {
        this.a = b;
        this.b = g37Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        g37 g37Var = this.b;
        switch (b) {
            case 0:
                g37Var.dismiss();
                return;
            default:
                if (g37Var.r.g()) {
                    g37Var.f.getClass();
                    u37.j(2);
                }
                g37Var.dismiss();
                return;
        }
    }
}
