package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class yr2 implements ez9 {
    public final byte a;
    public final Object b;

    public yr2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Bundle c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                as2 as2Var = ((gs2) obj).x;
                as2Var.getClass();
                HashMap hashMap = as2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(as2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) as2Var.g.clone());
                return bundle;
            case 1:
                ds4 ds4Var = (ds4) obj;
                do {
                } while (ds4.v(ds4Var.u()));
                ds4Var.L.e(w66.ON_STOP);
                return new Bundle();
            case 2:
                return ((dt4) obj).Y();
            default:
                return yy9.a((yy9) obj);
        }
    }
}
