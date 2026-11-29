package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class vz9 extends tl3 {
    public final hk3 l0;

    public vz9(hk3 hk3Var, u99 u99Var, Activity activity, int i, int i2) {
        super(u99Var, activity, i, i2, false, null);
        this.l0 = hk3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        uz9 uz9Var = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        uz9Var.e(z2, z);
        uz9Var.d.setText(nd6.M0(2131747866, null));
        uz9Var.e.setVisibility(8);
    }
}
