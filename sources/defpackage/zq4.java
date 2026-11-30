package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class zq4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public ps4 c;
    public final hr4 d;

    public zq4(hr4 hr4Var) {
        this.d = hr4Var;
    }

    public final void a() {
        boolean K = hr4.K(3);
        hr4 hr4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + hr4Var);
        }
        if (hr4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + hr4Var.h);
        }
        kd0 kd0Var = hr4Var.h;
        if (kd0Var != null) {
            kd0Var.r = false;
            kd0Var.d();
            kd0 kd0Var2 = hr4Var.h;
            lm4 lm4Var = new lm4(hr4Var, (byte) 7);
            ArrayList arrayList = kd0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                kd0Var2.p = arrayList;
            }
            arrayList.add(lm4Var);
            hr4Var.h.e(false, true);
            hr4Var.i = true;
            hr4Var.A(true);
            hr4Var.E();
            hr4Var.i = false;
            hr4Var.h = null;
        }
    }
}
