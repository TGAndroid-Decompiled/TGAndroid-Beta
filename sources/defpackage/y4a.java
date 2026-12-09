package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class y4a extends tm3 {
    public final il3 l0;

    public y4a(il3 il3Var, hf9 hf9Var, Activity activity, int i, int i2) {
        super(hf9Var, activity, i, i2, false, null);
        this.l0 = il3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        x4a x4aVar = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        x4aVar.e(z2, z);
        x4aVar.d.setText(kh6.M0(2131747837, null));
        x4aVar.e.setVisibility(8);
    }
}
