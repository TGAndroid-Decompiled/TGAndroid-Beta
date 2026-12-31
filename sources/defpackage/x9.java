package defpackage;

import android.os.Bundle;
import java.util.HashMap;
public final class x9 implements t66 {
    public final String a;
    public final u9 b;
    public final w9 c;
    public final qq2 d;

    public x9(qq2 qq2Var, String str, u9 u9Var, w9 w9Var) {
        this.d = qq2Var;
        this.a = str;
        this.b = u9Var;
        this.c = w9Var;
    }

    @Override
    public final void b(w66 w66Var, m66 m66Var) {
        boolean equals = m66.ON_START.equals(m66Var);
        String str = this.a;
        qq2 qq2Var = this.d;
        if (equals) {
            HashMap hashMap = qq2Var.e;
            Bundle bundle = qq2Var.g;
            HashMap hashMap2 = qq2Var.f;
            u9 u9Var = this.b;
            w9 w9Var = this.c;
            hashMap.put(str, new z9(u9Var, w9Var));
            if (hashMap2.containsKey(str)) {
                Object obj = hashMap2.get(str);
                hashMap2.remove(str);
                u9Var.v(obj);
            }
            t9 t9Var = (t9) bundle.getParcelable(str);
            if (t9Var != null) {
                bundle.remove(str);
                u9Var.v(w9Var.a(t9Var.b, t9Var.a));
            }
        } else if (m66.ON_STOP.equals(m66Var)) {
            qq2Var.e.remove(str);
        } else if (m66.ON_DESTROY.equals(m66Var)) {
            qq2Var.e(str);
        }
    }
}
