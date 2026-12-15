package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class x5a extends fn3 {
    public final vl3 l0;

    public x5a(vl3 vl3Var, dg9 dg9Var, Activity activity, int i, int i2) {
        super(dg9Var, activity, i, i2, false, null);
        this.l0 = vl3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        w5a w5aVar = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        w5aVar.e(z2, z);
        w5aVar.d.setText(hi6.M0(2131747813, null));
        w5aVar.e.setVisibility(8);
    }
}
