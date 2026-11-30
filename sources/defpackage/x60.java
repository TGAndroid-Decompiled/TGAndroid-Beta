package defpackage;

import android.view.View;
public final class x60 implements View.OnClickListener {
    public final byte a;
    public final hl8 b;

    public x60(hl8 hl8Var, byte b) {
        this.a = b;
        this.b = hl8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hl8 hl8Var = this.b;
        switch (b) {
            case 0:
                hl8Var.b(true);
                return;
            case 1:
                hl8Var.b(true);
                return;
            case 2:
                hl8Var.b(true);
                return;
            default:
                hl8Var.b(true);
                return;
        }
    }
}
