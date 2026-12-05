package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class zr2 {
    public final byte a;
    public final gs2 b;

    public zr2(gs2 gs2Var, byte b) {
        this.a = b;
        this.b = gs2Var;
    }

    public final void a() {
        byte b = this.a;
        gs2 gs2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((bp) gs2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    as2 as2Var = gs2Var.x;
                    HashMap hashMap = as2Var.b;
                    HashMap hashMap2 = as2Var.a;
                    Bundle bundle = as2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        as2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        bundle.putAll(c.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
                        for (int i = 0; i < stringArrayList.size(); i++) {
                            String str = stringArrayList.get(i);
                            if (hashMap.containsKey(str)) {
                                Integer num = (Integer) hashMap.remove(str);
                                if (!bundle.containsKey(str)) {
                                    hashMap2.remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i);
                            num2.intValue();
                            String str2 = stringArrayList.get(i);
                            hashMap2.put(num2, str2);
                            as2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ks4 ks4Var = (ks4) ((ls4) gs2Var).K.b;
                ks4Var.d.b(ks4Var, ks4Var, null);
                return;
        }
    }
}
