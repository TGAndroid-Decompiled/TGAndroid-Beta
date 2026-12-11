package defpackage;

import android.content.Context;
public final class z36 extends kz3 {
    public final l46 z1;

    public z36(l46 l46Var, Context context, m36 m36Var) {
        super(m36Var, context, false, false);
        this.z1 = l46Var;
    }

    @Override
    public final boolean z0(Integer num) {
        if (num.intValue() == 6) {
            qd1 qd1Var = this.z1.z1;
            if (qd1Var != null && qd1Var.c()) {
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
