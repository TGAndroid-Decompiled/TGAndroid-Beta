package defpackage;

import android.view.View;
public final class wz7 implements View.OnClickListener {
    public final byte a;
    public final y08 b;

    public wz7(y08 y08Var, byte b) {
        this.a = b;
        this.b = y08Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.k1();
                return;
            default:
                y08Var.finishPreviewFragment();
                return;
        }
    }
}
