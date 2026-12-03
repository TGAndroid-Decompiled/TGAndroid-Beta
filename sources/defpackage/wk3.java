package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class wk3 implements pj, jt4 {
    public final sl3 a;

    public wk3(sl3 sl3Var) {
        this.a = sl3Var;
    }

    public final void a(kk4 kk4Var) {
        sl3 sl3Var = this.a;
        if (!sl3Var.s3) {
            return;
        }
        zk3 zk3Var = sl3Var.D0;
        if (zk3Var != null) {
            zk3Var.D0.remove(kk4Var);
            zk3 zk3Var2 = sl3Var.D0;
            String obj = sl3Var.k0.getSearchField().getText().toString();
            View currentView = zk3Var2.getCurrentView();
            boolean z = true;
            boolean z2 = !zk3Var2.h0;
            if (!TextUtils.isEmpty(zk3Var2.N0)) {
                z = z2;
            }
            zk3Var2.N0 = obj;
            zk3Var2.O(currentView, zk3Var2.getCurrentPosition(), obj, z);
        }
        sl3Var.t5(true, null, null, false, true);
        sl3Var.Z.a.l(sl3Var.Y.r);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        sl3 sl3Var = this.a;
        ArrayList arrayList = sl3Var.K2;
        sl3Var.M2 = i;
        sl3Var.N2 = i2;
        sl3Var.O2 = false;
        if (sl3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(oj7.a(((Long) sl3Var.K2.get(i3)).longValue(), 0L));
            }
            sl3Var.E2.r(sl3Var, arrayList2, sl3Var.D1.getFieldText(), false, z, i, i2, null);
        }
    }
}
