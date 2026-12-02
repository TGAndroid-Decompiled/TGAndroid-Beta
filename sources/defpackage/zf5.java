package defpackage;

import android.view.View;
public final class zf5 implements kt4, md, lw7 {
    public final byte a;
    public final mg5 b;

    public zf5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override
    public final void a(int i) {
        mg5 mg5Var = this.b;
        mg5Var.b.a(Math.min(i, mg5Var.d0));
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 1:
                mg5Var.s0();
                return;
            default:
                mg5Var.finishFragment();
                return;
        }
    }

    @Override
    public final e9d p0(View view, e9d e9dVar) {
        int i = ol.I0(e9dVar, false).d;
        mg5 mg5Var = this.b;
        mg5Var.n0 = i;
        a91 a91Var = mg5Var.G;
        if (a91Var != null) {
            a91Var.setPadding(0, 0, 0, i);
        }
        mg5Var.l0();
        mg5Var.j0();
        return e9d.b;
    }
}
