package defpackage;

import android.view.View;
public final class zn4 implements View.OnClickListener {
    public final byte a;
    public final jo4 b;

    public zn4(jo4 jo4Var, byte b) {
        this.a = b;
        this.b = jo4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jo4 jo4Var = this.b;
        switch (b) {
            case 0:
                jo4Var.f();
                return;
            case 1:
                jo4Var.f();
                return;
            default:
                jo4Var.f();
                return;
        }
    }
}
