package defpackage;

import android.view.View;
public final class yp7 implements View.OnClickListener {
    public final byte a;
    public final wq7 b;

    public yp7(wq7 wq7Var, byte b) {
        this.a = b;
        this.b = wq7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wq7 wq7Var = this.b;
        switch (b) {
            case 0:
                wq7Var.g1();
                return;
            default:
                wq7Var.finishPreviewFragment();
                return;
        }
    }
}
