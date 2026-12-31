package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class z0a extends bm3 {
    public final sk3 o0;

    public z0a(sk3 sk3Var, rb9 rb9Var, Activity activity, int i, int i2) {
        super(rb9Var, activity, i, i2, false, null);
        this.o0 = sk3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        y0a y0aVar = this.o0.r0;
        if (!this.f0 && !this.g0 && (arrayList = this.Z) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        y0aVar.e(z2, z);
        y0aVar.d.setText(rf6.M0(2131747703, null));
        y0aVar.e.setVisibility(8);
    }
}
