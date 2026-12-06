package defpackage;

import android.content.Context;
public final class w26 extends iz3 {
    public final i36 z1;

    public w26(i36 i36Var, Context context, j26 j26Var) {
        super(j26Var, context, false, false);
        this.z1 = i36Var;
    }

    @Override
    public final boolean z0(Integer num) {
        if (num.intValue() == 6) {
            ld1 ld1Var = this.z1.z1;
            if (ld1Var != null && ld1Var.c()) {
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
