package defpackage;

import android.content.Context;
public final class x46 extends a04 {
    public final j56 z1;

    public x46(j56 j56Var, Context context, k46 k46Var) {
        super(k46Var, context, false, false);
        this.z1 = j56Var;
    }

    @Override
    public final boolean z0(Integer num) {
        if (num.intValue() == 6) {
            td1 td1Var = this.z1.A1;
            if (td1Var != null && td1Var.c()) {
                return true;
            }
            return false;
        } else if (num.intValue() == 2) {
            return true;
        } else {
            return false;
        }
    }
}
