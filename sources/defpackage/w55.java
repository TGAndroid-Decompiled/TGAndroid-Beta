package defpackage;

import android.view.View;
public final class w55 implements View.OnClickListener {
    public final byte a;
    public final pn7 b;

    public w55(pn7 pn7Var, byte b) {
        this.a = b;
        this.b = pn7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        pn7 pn7Var = this.b;
        switch (b) {
            case 0:
                pn7Var.dismiss();
                return;
            default:
                pn7Var.dismiss();
                return;
        }
    }
}
