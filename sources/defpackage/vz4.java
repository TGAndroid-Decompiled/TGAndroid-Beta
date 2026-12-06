package defpackage;

import android.view.View;
public final class vz4 implements View.OnClickListener {
    public final byte a;
    public final xz4 b;

    public vz4(xz4 xz4Var, byte b) {
        this.a = b;
        this.b = xz4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xz4 xz4Var = this.b;
        switch (b) {
            case 0:
                xz4Var.c(null);
                return;
            default:
                xz4Var.d();
                return;
        }
    }
}
