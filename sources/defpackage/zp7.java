package defpackage;

import android.view.View;
public final class zp7 implements View.OnClickListener {
    public final byte a;
    public final xq7 b;

    public zp7(xq7 xq7Var, byte b) {
        this.a = b;
        this.b = xq7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xq7 xq7Var = this.b;
        switch (b) {
            case 0:
                xq7Var.g1();
                return;
            default:
                xq7Var.finishPreviewFragment();
                return;
        }
    }
}
