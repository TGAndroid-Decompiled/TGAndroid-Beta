package defpackage;

import android.view.View;
public final class w15 implements View.OnClickListener {
    public final byte a;
    public final y15 b;

    public w15(y15 y15Var, byte b) {
        this.a = b;
        this.b = y15Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        y15 y15Var = this.b;
        switch (b) {
            case 0:
                y15Var.c(null);
                return;
            default:
                y15Var.d();
                return;
        }
    }
}
