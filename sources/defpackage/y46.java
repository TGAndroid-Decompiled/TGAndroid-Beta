package defpackage;

import android.content.Context;
public final class y46 extends b04 {
    public final k56 z1;

    public y46(k56 k56Var, Context context, l46 l46Var) {
        super(l46Var, context, false, false);
        this.z1 = k56Var;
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
