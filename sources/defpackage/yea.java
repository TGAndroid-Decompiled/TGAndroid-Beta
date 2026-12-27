package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class yea extends rq3 {
    public final gp3 o0;

    public yea(gp3 gp3Var, oo9 oo9Var, Activity activity, int i, int i2) {
        super(oo9Var, activity, i, i2, false, null);
        this.o0 = gp3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        xea xeaVar = this.o0.r0;
        if (!this.f0 && !this.g0 && (arrayList = this.Z) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        xeaVar.e(z2, z);
        xeaVar.d.setText(qo6.M0(2131747736, null));
        xeaVar.e.setVisibility(8);
    }
}
