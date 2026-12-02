package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class xr2 implements ez9 {
    public final byte a;
    public final Object b;

    public xr2(Object obj, byte b) {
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
                zr2 zr2Var = ((fs2) obj).x;
                zr2Var.getClass();
                HashMap hashMap = zr2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(zr2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) zr2Var.g.clone());
                return bundle;
            case 1:
                cs4 cs4Var = (cs4) obj;
                do {
                } while (cs4.v(cs4Var.u()));
                cs4Var.L.e(v66.ON_STOP);
                return new Bundle();
            case 2:
                return ((ct4) obj).Y();
            default:
                return yy9.a((yy9) obj);
        }
    }
}
