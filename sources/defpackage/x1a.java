package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class x1a extends ql3 {
    public final fk3 l0;

    public x1a(fk3 fk3Var, ub9 ub9Var, Activity activity, int i, int i2) {
        super(ub9Var, activity, i, i2, false, null);
        this.l0 = fk3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        w1a w1aVar = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        w1aVar.e(z2, z);
        w1aVar.d.setText(ue6.M0(2131747885, null));
        w1aVar.e.setVisibility(8);
    }
}
