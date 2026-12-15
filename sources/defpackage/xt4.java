package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class xt4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public ov4 c;
    public final fu4 d;

    public xt4(fu4 fu4Var) {
        this.d = fu4Var;
    }

    public final void a() {
        boolean K = fu4.K(3);
        fu4 fu4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + fu4Var);
        }
        if (fu4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + fu4Var.h);
        }
        te0 te0Var = fu4Var.h;
        if (te0Var != null) {
            te0Var.r = false;
            te0Var.d();
            te0 te0Var2 = fu4Var.h;
            il4 il4Var = new il4(fu4Var, (byte) 10);
            ArrayList arrayList = te0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                te0Var2.p = arrayList;
            }
            arrayList.add(il4Var);
            fu4Var.h.e(false, true);
            fu4Var.i = true;
            fu4Var.A(true);
            fu4Var.E();
            fu4Var.i = false;
            fu4Var.h = null;
        }
    }
}
