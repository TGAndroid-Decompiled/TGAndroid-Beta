package defpackage;

import android.view.View;
public final class x60 implements View.OnClickListener {
    public final byte a;
    public final rm8 b;

    public x60(rm8 rm8Var, byte b) {
        this.a = b;
        this.b = rm8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rm8 rm8Var = this.b;
        switch (b) {
            case 0:
                rm8Var.b(true);
                return;
            case 1:
                rm8Var.b(true);
                return;
            case 2:
                rm8Var.b(true);
                return;
            default:
                rm8Var.b(true);
                return;
        }
    }
}
