package defpackage;

import android.view.View;
public final class yg6 implements View.OnClickListener {
    public final byte a;
    public final gh6 b;

    public yg6(gh6 gh6Var, byte b) {
        this.a = b;
        this.b = gh6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        gh6 gh6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = gh6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                gh6Var.r.a();
                return;
            case 1:
                gh6Var.g();
                return;
            case 2:
                o8 o8Var2 = gh6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                gh6Var.d();
                return;
            default:
                gh6Var.r.f();
                return;
        }
    }
}
