package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class w1a extends ql3 {
    public final fk3 l0;

    public w1a(fk3 fk3Var, tb9 tb9Var, Activity activity, int i, int i2) {
        super(tb9Var, activity, i, i2, false, null);
        this.l0 = fk3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        v1a v1aVar = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        v1aVar.e(z2, z);
        v1aVar.d.setText(ve6.M0(2131747890, null));
        v1aVar.e.setVisibility(8);
    }
}
