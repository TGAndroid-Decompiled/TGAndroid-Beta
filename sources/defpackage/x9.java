package defpackage;

import android.os.Bundle;
import java.util.HashMap;
public final class x9 implements x96 {
    public final String a;
    public final u9 b;
    public final w9 c;
    public final us2 d;

    public x9(us2 us2Var, String str, u9 u9Var, w9 w9Var) {
        this.d = us2Var;
        this.a = str;
        this.b = u9Var;
        this.c = w9Var;
    }

    @Override
    public final void b(aa6 aa6Var, q96 q96Var) {
        boolean equals = q96.ON_START.equals(q96Var);
        String str = this.a;
        us2 us2Var = this.d;
        if (equals) {
            HashMap hashMap = us2Var.e;
            Bundle bundle = us2Var.g;
            HashMap hashMap2 = us2Var.f;
            u9 u9Var = this.b;
            w9 w9Var = this.c;
            hashMap.put(str, new z9(u9Var, w9Var));
            if (hashMap2.containsKey(str)) {
                Object obj = hashMap2.get(str);
                hashMap2.remove(str);
                u9Var.g(obj);
            }
            t9 t9Var = (t9) bundle.getParcelable(str);
            if (t9Var != null) {
                bundle.remove(str);
                u9Var.g(w9Var.a(t9Var.b, t9Var.a));
            }
        } else if (q96.ON_STOP.equals(q96Var)) {
            us2Var.e.remove(str);
        } else if (q96.ON_DESTROY.equals(q96Var)) {
            us2Var.e(str);
        }
    }
}
