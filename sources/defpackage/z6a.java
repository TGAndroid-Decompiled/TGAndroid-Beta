package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class z6a extends sn3 {
    public final im3 o0;

    public z6a(im3 im3Var, ch9 ch9Var, Activity activity, int i, int i2) {
        super(ch9Var, activity, i, i2, false, null);
        this.o0 = im3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        y6a y6aVar = this.o0.r0;
        if (!this.f0 && !this.g0 && (arrayList = this.Z) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        y6aVar.e(z2, z);
        y6aVar.d.setText(fj6.M0(2131747703, null));
        y6aVar.e.setVisibility(8);
    }
}
