package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class vx4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public vz4 c;
    public final dy4 d;

    public vx4(dy4 dy4Var) {
        this.d = dy4Var;
    }

    public final void a() {
        boolean K = dy4.K(3);
        dy4 dy4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + dy4Var);
        }
        if (dy4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + dy4Var.h);
        }
        ef0 ef0Var = dy4Var.h;
        if (ef0Var != null) {
            ef0Var.r = false;
            ef0Var.d();
            ef0 ef0Var2 = dy4Var.h;
            cp4 cp4Var = new cp4(dy4Var, (byte) 10);
            ArrayList arrayList = ef0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                ef0Var2.p = arrayList;
            }
            arrayList.add(cp4Var);
            dy4Var.h.e(false, true);
            dy4Var.i = true;
            dy4Var.A(true);
            dy4Var.E();
            dy4Var.i = false;
            dy4Var.h = null;
        }
    }
}
