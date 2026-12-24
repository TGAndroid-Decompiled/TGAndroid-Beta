package defpackage;

import android.view.View;
public final class w87 implements View.OnClickListener {
    public final byte a;
    public final g97 b;

    public w87(g97 g97Var, byte b) {
        this.a = b;
        this.b = g97Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        g97 g97Var = this.b;
        switch (b) {
            case 0:
                g97Var.dismiss();
                return;
            default:
                if (g97Var.r.g()) {
                    g97Var.f.getClass();
                    v97.j(2);
                }
                g97Var.dismiss();
                return;
        }
    }
}
