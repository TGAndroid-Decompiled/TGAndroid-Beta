package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class w7a extends fn3 {
    public final ul3 l0;

    public w7a(ul3 ul3Var, bi9 bi9Var, Activity activity, int i, int i2) {
        super(bi9Var, activity, i, i2, false, null);
        this.l0 = ul3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        v7a v7aVar = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        v7aVar.e(z2, z);
        v7aVar.d.setText(wi6.M0(2131747764, null));
        v7aVar.e.setVisibility(8);
    }
}
