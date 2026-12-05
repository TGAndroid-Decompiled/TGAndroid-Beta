package defpackage;

import android.content.Context;
public final class zpa extends ypa {
    public final aqa H;

    public zpa(aqa aqaVar, Context context, int i) {
        super(aqaVar.e, context, i, false);
        this.H = aqaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        aqa aqaVar = this.H;
        bqa bqaVar = aqaVar.e;
        int i = aqaVar.a;
        int[] iArr = bqa.v2;
        xoa R = bqaVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            aqaVar.d.f();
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
