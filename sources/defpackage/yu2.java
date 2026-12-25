package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class yu2 implements xaa {
    public final byte a;
    public final Object b;

    public yu2(Object obj, byte b) {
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
                av2 av2Var = ((gv2) obj).x;
                av2Var.getClass();
                HashMap hashMap = av2Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(av2Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) av2Var.g.clone());
                return bundle;
            case 1:
                fy4 fy4Var = (fy4) obj;
                do {
                } while (fy4.u(fy4Var.s()));
                fy4Var.O.e(ag6.ON_STOP);
                return new Bundle();
            case 2:
                return ((fz4) obj).Y();
            default:
                return raa.a((raa) obj);
        }
    }
}
