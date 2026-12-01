package defpackage;

import android.content.Context;
public final class vva extends zy0 {
    public ql3 O1;

    public vva(Context context) {
        super(context, null, true, false, null);
        G();
        this.u1 = true;
        this.t1 = true;
        O0();
        ub9 ub9Var = this.j1;
        int i = this.s0;
        ub9Var.setPadding(i, 0, i, 0);
        this.j1.j(new wt7(this, (byte) 25));
        this.j1.setOnItemClickListener(new l89(this, (byte) 10));
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        ql3 ql3Var = new ql3(ub9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = ql3Var;
        ql3Var.r = false;
        return ql3Var;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131745539, null);
    }
}
