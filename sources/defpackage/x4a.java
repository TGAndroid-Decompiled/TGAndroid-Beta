package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class x4a extends um3 {
    public final am3 g0;
    public final hl3 h0;

    public x4a(hl3 hl3Var, ye9 ye9Var, Activity activity, int i, int i2, am3 am3Var) {
        super(ye9Var, activity, i, i2);
        this.h0 = hl3Var;
        this.g0 = am3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        p4a p4aVar = this.h0.j0;
        if (!this.Z && !this.a0 && (arrayList = this.S) != null && arrayList.isEmpty() && (arrayList2 = this.T) != null && arrayList2.isEmpty() && (arrayList3 = this.V) != null && arrayList3.isEmpty() && (arrayList4 = this.U) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        p4aVar.e(z2, z);
        if (TextUtils.isEmpty(this.e0)) {
            p4aVar.d.setText(jh6.M0(2131747893, null));
            p4aVar.e.setVisibility(0);
            p4aVar.e.setText(jh6.M0(2131747894, null));
            return;
        }
        p4aVar.d.setText(jh6.M0(2131747829, null));
        p4aVar.e.setVisibility(8);
    }
}
