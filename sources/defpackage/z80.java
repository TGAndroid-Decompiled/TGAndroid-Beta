package defpackage;

import android.view.View;
public final class z80 implements View.OnClickListener {
    public final byte a;
    public final tr8 b;

    public z80(tr8 tr8Var, byte b) {
        this.a = b;
        this.b = tr8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tr8 tr8Var = this.b;
        switch (b) {
            case 0:
                tr8Var.b(true);
                return;
            case 1:
                tr8Var.b(true);
                return;
            case 2:
                tr8Var.b(true);
                return;
            default:
                tr8Var.b(true);
                return;
        }
    }
}
