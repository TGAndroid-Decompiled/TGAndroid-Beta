package defpackage;

import android.view.View;
public final class yn4 implements View.OnClickListener {
    public final byte a;
    public final io4 b;

    public yn4(io4 io4Var, byte b) {
        this.a = b;
        this.b = io4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        io4 io4Var = this.b;
        switch (b) {
            case 0:
                io4Var.f();
                return;
            case 1:
                io4Var.f();
                return;
            default:
                io4Var.f();
                return;
        }
    }
}
