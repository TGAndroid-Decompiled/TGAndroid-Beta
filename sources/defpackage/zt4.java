package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class zt4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public qv4 c;
    public final hu4 d;

    public zt4(hu4 hu4Var) {
        this.d = hu4Var;
    }

    public final void a() {
        boolean K = hu4.K(3);
        hu4 hu4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + hu4Var);
        }
        if (hu4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + hu4Var.h);
        }
        te0 te0Var = hu4Var.h;
        if (te0Var != null) {
            te0Var.r = false;
            te0Var.d();
            te0 te0Var2 = hu4Var.h;
            kl4 kl4Var = new kl4(hu4Var, (byte) 10);
            ArrayList arrayList = te0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                te0Var2.p = arrayList;
            }
            arrayList.add(kl4Var);
            hu4Var.h.e(false, true);
            hu4Var.i = true;
            hu4Var.A(true);
            hu4Var.E();
            hu4Var.i = false;
            hu4Var.h = null;
        }
    }
}
