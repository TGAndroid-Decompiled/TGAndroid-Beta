package defpackage;

import android.content.Context;
public final class xma extends ypa {
    public final bqa H;

    public xma(bqa bqaVar, Context context) {
        super(bqaVar, context, 0, true);
        this.H = bqaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        bqa bqaVar = this.H;
        xoa R = bqaVar.R(9);
        if (R != null && R.n.getVisibility() == 0) {
            bqaVar.i0.f();
        }
        if (R != null) {
            tna tnaVar = R.w;
            fdb fdbVar = this.s;
            if (fdbVar != null && (fdbVar.k() || (bqaVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            tnaVar.e(z, true);
        }
    }
}
