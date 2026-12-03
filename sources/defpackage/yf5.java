package defpackage;

import android.view.View;
public final class yf5 implements jt4, md, kw7 {
    public final byte a;
    public final lg5 b;

    public yf5(lg5 lg5Var, byte b) {
        this.a = b;
        this.b = lg5Var;
    }

    @Override
    public final void a(int i) {
        lg5 lg5Var = this.b;
        lg5Var.b.a(Math.min(i, lg5Var.d0));
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        lg5 lg5Var = this.b;
        switch (b) {
            case 1:
                lg5Var.s0();
                return;
            default:
                lg5Var.finishFragment();
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        int i = ol.I0(d9dVar, false).d;
        lg5 lg5Var = this.b;
        lg5Var.n0 = i;
        a91 a91Var = lg5Var.G;
        if (a91Var != null) {
            a91Var.setPadding(0, 0, 0, i);
        }
        lg5Var.l0();
        lg5Var.j0();
        return d9d.b;
    }
}
