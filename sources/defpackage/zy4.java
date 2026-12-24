package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class zy4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public a15 c;
    public final hz4 d;

    public zy4(hz4 hz4Var) {
        this.d = hz4Var;
    }

    public final void a() {
        boolean K = hz4.K(3);
        hz4 hz4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + hz4Var);
        }
        if (hz4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + hz4Var.h);
        }
        eg0 eg0Var = hz4Var.h;
        if (eg0Var != null) {
            eg0Var.r = false;
            eg0Var.d();
            eg0 eg0Var2 = hz4Var.h;
            dp4 dp4Var = new dp4(hz4Var, (byte) 14);
            ArrayList arrayList = eg0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                eg0Var2.p = arrayList;
            }
            arrayList.add(dp4Var);
            hz4Var.h.e(false, true);
            hz4Var.i = true;
            hz4Var.A(true);
            hz4Var.E();
            hz4Var.i = false;
            hz4Var.h = null;
        }
    }
}
