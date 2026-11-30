package defpackage;

import android.view.View;
public final class wm4 implements View.OnClickListener {
    public final byte a;
    public final gn4 b;

    public wm4(gn4 gn4Var, byte b) {
        this.a = b;
        this.b = gn4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        gn4 gn4Var = this.b;
        switch (b) {
            case 0:
                gn4Var.f();
                return;
            case 1:
                gn4Var.f();
                return;
            default:
                gn4Var.f();
                return;
        }
    }
}
