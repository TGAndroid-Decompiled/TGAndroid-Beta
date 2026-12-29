package defpackage;

import android.view.View;
public final class yb5 implements View.OnClickListener {
    public final byte a;
    public final kt7 b;

    public yb5(kt7 kt7Var, byte b) {
        this.a = b;
        this.b = kt7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        kt7 kt7Var = this.b;
        switch (b) {
            case 0:
                kt7Var.dismiss();
                return;
            default:
                kt7Var.dismiss();
                return;
        }
    }
}
