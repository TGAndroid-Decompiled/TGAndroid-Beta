package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class yda extends vp3 {
    public final bp3 j0;
    public final io3 k0;

    public yda(io3 io3Var, bn9 bn9Var, Activity activity, int i, int i2, bp3 bp3Var) {
        super(bn9Var, activity, i, i2);
        this.k0 = io3Var;
        this.j0 = bp3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        qda qdaVar = this.k0.m0;
        if (!this.c0 && !this.d0 && (arrayList = this.V) != null && arrayList.isEmpty() && (arrayList2 = this.W) != null && arrayList2.isEmpty() && (arrayList3 = this.Y) != null && arrayList3.isEmpty() && (arrayList4 = this.X) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        qdaVar.e(z2, z);
        if (TextUtils.isEmpty(this.h0)) {
            qdaVar.d.setText(on6.M0(2131747841, null));
            qdaVar.e.setVisibility(0);
            qdaVar.e.setText(on6.M0(2131747842, null));
            return;
        }
        qdaVar.d.setText(on6.M0(2131747777, null));
        qdaVar.e.setVisibility(8);
    }
}
