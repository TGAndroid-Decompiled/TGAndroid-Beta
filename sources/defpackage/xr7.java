package defpackage;

import android.view.View;
public final class xr7 implements View.OnClickListener {
    public final byte a;
    public final zs7 b;

    public xr7(zs7 zs7Var, byte b) {
        this.a = b;
        this.b = zs7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zs7 zs7Var = this.b;
        switch (b) {
            case 0:
                zs7Var.f1();
                return;
            default:
                zs7Var.finishPreviewFragment();
                return;
        }
    }
}
