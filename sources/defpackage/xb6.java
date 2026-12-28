package defpackage;

import android.view.View;
public final class xb6 implements View.OnClickListener {
    public final byte a;
    public final fc6 b;

    public xb6(fc6 fc6Var, byte b) {
        this.a = b;
        this.b = fc6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        fc6 fc6Var = this.b;
        switch (b) {
            case 0:
                m8 m8Var = fc6Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                fc6Var.r.c();
                return;
            case 1:
                fc6Var.g();
                return;
            case 2:
                m8 m8Var2 = fc6Var.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                }
                fc6Var.d();
                return;
            default:
                fc6Var.r.i();
                return;
        }
    }
}
