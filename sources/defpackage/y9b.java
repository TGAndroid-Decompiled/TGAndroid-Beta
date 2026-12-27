package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class y9b extends e11 {
    public rq3 R1;

    public y9b(Context context) {
        super(context, (e) null, true, false, (krd) null);
        D();
        this.x1 = true;
        this.w1 = true;
        P0();
        oo9 oo9Var = this.m1;
        int i = this.v0;
        oo9Var.setPadding(i, 0, i, 0);
        this.m1.l(new bk7(this, (byte) 28));
        this.m1.setOnItemClickListener(new ig9(this, (byte) 12));
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        rq3 rq3Var = new rq3(oo9Var, getContext(), this.a, 0, true, this.K0);
        this.R1 = rq3Var;
        rq3Var.r = false;
        return rq3Var;
    }

    @Override
    public final CharSequence F0() {
        return qo6.M0(2131745383, null);
    }
}
