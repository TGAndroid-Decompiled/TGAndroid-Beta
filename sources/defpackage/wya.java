package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class wya extends d01 {
    public rn3 R1;

    public wya(Context context) {
        super(context, (e) null, true, false, (wie) null);
        D();
        this.x1 = true;
        this.w1 = true;
        P0();
        kf9 kf9Var = this.m1;
        int i = this.v0;
        kf9Var.setPadding(i, 0, i, 0);
        this.m1.l(new hsa(this, (byte) 1));
        this.m1.setOnItemClickListener(new i79(this, (byte) 12));
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        rn3 rn3Var = new rn3(kf9Var, getContext(), this.a, 0, true, this.K0);
        this.R1 = rn3Var;
        rn3Var.r = false;
        return rn3Var;
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131745383, null);
    }
}
