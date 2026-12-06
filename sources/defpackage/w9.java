package defpackage;

import android.os.Bundle;
import java.util.HashMap;
public final class w9 implements r76 {
    public final String a;
    public final t9 b;
    public final v9 c;
    public final es2 d;

    public w9(es2 es2Var, String str, t9 t9Var, v9 v9Var) {
        this.d = es2Var;
        this.a = str;
        this.b = t9Var;
        this.c = v9Var;
    }

    @Override
    public final void b(u76 u76Var, k76 k76Var) {
        boolean equals = k76.ON_START.equals(k76Var);
        String str = this.a;
        es2 es2Var = this.d;
        if (equals) {
            HashMap hashMap = es2Var.e;
            Bundle bundle = es2Var.g;
            HashMap hashMap2 = es2Var.f;
            t9 t9Var = this.b;
            v9 v9Var = this.c;
            hashMap.put(str, new y9(t9Var, v9Var));
            if (hashMap2.containsKey(str)) {
                Object obj = hashMap2.get(str);
                hashMap2.remove(str);
                t9Var.j(obj);
            }
            s9 s9Var = (s9) bundle.getParcelable(str);
            if (s9Var != null) {
                bundle.remove(str);
                t9Var.j(v9Var.a(s9Var.b, s9Var.a));
            }
        } else if (k76.ON_STOP.equals(k76Var)) {
            es2Var.e.remove(str);
        } else if (k76.ON_DESTROY.equals(k76Var)) {
            es2Var.e(str);
        }
    }
}
