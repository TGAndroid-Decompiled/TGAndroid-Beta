package defpackage;

import android.content.Context;
public final class y16 extends fz3 {
    public final j26 C1;

    public y16(j26 j26Var, Context context, k16 k16Var) {
        super(k16Var, context, false, false);
        this.C1 = j26Var;
    }

    @Override
    public final boolean z0(Integer num) {
        if (num.intValue() == 6) {
            hd1 hd1Var = this.C1.E1;
            if (hd1Var != null && hd1Var.c()) {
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
