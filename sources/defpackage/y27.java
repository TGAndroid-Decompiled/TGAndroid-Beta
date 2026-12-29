package defpackage;

import android.view.View;
public final class y27 implements View.OnClickListener {
    public final byte a;
    public final i37 b;

    public y27(i37 i37Var, byte b) {
        this.a = b;
        this.b = i37Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        i37 i37Var = this.b;
        switch (b) {
            case 0:
                i37Var.dismiss();
                return;
            default:
                if (i37Var.r.g()) {
                    i37Var.f.getClass();
                    x37.j(2);
                }
                i37Var.dismiss();
                return;
        }
    }
}
