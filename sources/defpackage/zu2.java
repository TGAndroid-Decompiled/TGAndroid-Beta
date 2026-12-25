package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class zu2 {
    public final byte a;
    public final gv2 b;

    public zu2(gv2 gv2Var, byte b) {
        this.a = b;
        this.b = gv2Var;
    }

    public final void a() {
        byte b = this.a;
        gv2 gv2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((pq) gv2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    av2 av2Var = gv2Var.x;
                    HashMap hashMap = av2Var.b;
                    HashMap hashMap2 = av2Var.a;
                    Bundle bundle = av2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        av2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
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
                            av2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ey4 ey4Var = (ey4) ((fy4) gv2Var).N.a;
                ey4Var.d.b(ey4Var, ey4Var, null);
                return;
        }
    }
}
