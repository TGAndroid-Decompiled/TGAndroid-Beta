package defpackage;

import android.view.View;
public final class xc5 implements View.OnClickListener {
    public final byte a;
    public final hd5 b;

    public xc5(hd5 hd5Var, byte b) {
        this.a = b;
        this.b = hd5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hd5 hd5Var = this.b;
        switch (b) {
            case 0:
                if (!hd5Var.a() && !hd5Var.d) {
                    hd5Var.d = false;
                    if (!hd5Var.f) {
                        hd5Var.f = true;
                        hd5Var.b.c();
                    }
                    if (!hd5Var.e) {
                        hd5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!hd5Var.a() && !hd5Var.d) {
                    hd5Var.d = false;
                    if (!hd5Var.f) {
                        hd5Var.f = true;
                        hd5Var.b.c();
                    }
                    if (!hd5Var.e) {
                        hd5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
