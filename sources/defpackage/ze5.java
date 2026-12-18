package defpackage;

import android.view.View;
public final class ze5 implements View.OnClickListener {
    public final byte a;
    public final dy7 b;

    public ze5(dy7 dy7Var, byte b) {
        this.a = b;
        this.b = dy7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        dy7 dy7Var = this.b;
        switch (b) {
            case 0:
                dy7Var.dismiss();
                return;
            default:
                dy7Var.dismiss();
                return;
        }
    }
}
