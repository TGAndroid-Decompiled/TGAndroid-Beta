package defpackage;

import android.os.Bundle;
import java.util.HashMap;
public final class x9 implements kg6 {
    public final String a;
    public final u9 b;
    public final w9 c;
    public final cv2 d;

    public x9(cv2 cv2Var, String str, u9 u9Var, w9 w9Var) {
        this.d = cv2Var;
        this.a = str;
        this.b = u9Var;
        this.c = w9Var;
    }

    @Override
    public final void b(ng6 ng6Var, dg6 dg6Var) {
        boolean equals = dg6.ON_START.equals(dg6Var);
        String str = this.a;
        cv2 cv2Var = this.d;
        if (equals) {
            HashMap hashMap = cv2Var.e;
            Bundle bundle = cv2Var.g;
            HashMap hashMap2 = cv2Var.f;
            u9 u9Var = this.b;
            w9 w9Var = this.c;
            hashMap.put(str, new z9(u9Var, w9Var));
            if (hashMap2.containsKey(str)) {
                Object obj = hashMap2.get(str);
                hashMap2.remove(str);
                u9Var.q(obj);
            }
            t9 t9Var = (t9) bundle.getParcelable(str);
            if (t9Var != null) {
                bundle.remove(str);
                u9Var.q(w9Var.a(t9Var.b, t9Var.a));
            }
        } else if (dg6.ON_STOP.equals(dg6Var)) {
            cv2Var.e.remove(str);
        } else if (dg6.ON_DESTROY.equals(dg6Var)) {
            cv2Var.e(str);
        }
    }
}
