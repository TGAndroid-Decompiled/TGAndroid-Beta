package defpackage;

import android.view.View;
public final class wb5 implements View.OnClickListener {
    public final byte a;
    public final fs7 b;

    public wb5(fs7 fs7Var, byte b) {
        this.a = b;
        this.b = fs7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        fs7 fs7Var = this.b;
        switch (b) {
            case 0:
                fs7Var.dismiss();
                return;
            default:
                fs7Var.dismiss();
                return;
        }
    }
}
