package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
public final class yr2 {
    public final byte a;
    public final fs2 b;

    public yr2(fs2 fs2Var, byte b) {
        this.a = b;
        this.b = fs2Var;
    }

    public final void a() {
        byte b = this.a;
        fs2 fs2Var = this.b;
        switch (b) {
            case 0:
                Bundle c = ((ap) fs2Var.e.d).c("android:support:activity-result");
                if (c != null) {
                    zr2 zr2Var = fs2Var.x;
                    HashMap hashMap = zr2Var.b;
                    HashMap hashMap2 = zr2Var.a;
                    Bundle bundle = zr2Var.g;
                    ArrayList<Integer> integerArrayList = c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        zr2Var.d = c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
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
                            zr2Var.b.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                bs4 bs4Var = (bs4) ((cs4) fs2Var).K.b;
                bs4Var.d.b(bs4Var, bs4Var, null);
                return;
        }
    }
}
