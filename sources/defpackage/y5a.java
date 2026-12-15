package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class y5a extends fn3 {
    public final vl3 l0;

    public y5a(vl3 vl3Var, eg9 eg9Var, Activity activity, int i, int i2) {
        super(eg9Var, activity, i, i2, false, null);
        this.l0 = vl3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        x5a x5aVar = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        x5aVar.e(z2, z);
        x5aVar.d.setText(ii6.M0(2131747813, null));
        x5aVar.e.setVisibility(8);
    }
}
