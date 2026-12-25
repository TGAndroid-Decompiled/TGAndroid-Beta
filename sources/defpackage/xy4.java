package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class xy4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public y05 c;
    public final fz4 d;

    public xy4(fz4 fz4Var) {
        this.d = fz4Var;
    }

    public final void a() {
        boolean K = fz4.K(3);
        fz4 fz4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + fz4Var);
        }
        if (fz4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + fz4Var.h);
        }
        eg0 eg0Var = fz4Var.h;
        if (eg0Var != null) {
            eg0Var.r = false;
            eg0Var.d();
            eg0 eg0Var2 = fz4Var.h;
            yo4 yo4Var = new yo4(fz4Var, (byte) 15);
            ArrayList arrayList = eg0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                eg0Var2.p = arrayList;
            }
            arrayList.add(yo4Var);
            fz4Var.h.e(false, true);
            fz4Var.i = true;
            fz4Var.A(true);
            fz4Var.E();
            fz4Var.i = false;
            fz4Var.h = null;
        }
    }
}
