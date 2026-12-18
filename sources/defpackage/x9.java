package defpackage;

import android.os.Bundle;
import java.util.HashMap;
public final class x9 implements bf6 {
    public final String a;
    public final u9 b;
    public final w9 c;
    public final zt2 d;

    public x9(zt2 zt2Var, String str, u9 u9Var, w9 w9Var) {
        this.d = zt2Var;
        this.a = str;
        this.b = u9Var;
        this.c = w9Var;
    }

    @Override
    public final void b(ef6 ef6Var, ue6 ue6Var) {
        boolean equals = ue6.ON_START.equals(ue6Var);
        String str = this.a;
        zt2 zt2Var = this.d;
        if (equals) {
            HashMap hashMap = zt2Var.e;
            Bundle bundle = zt2Var.g;
            HashMap hashMap2 = zt2Var.f;
            u9 u9Var = this.b;
            w9 w9Var = this.c;
            hashMap.put(str, new z9(u9Var, w9Var));
            if (hashMap2.containsKey(str)) {
                Object obj = hashMap2.get(str);
                hashMap2.remove(str);
                u9Var.s(obj);
            }
            t9 t9Var = (t9) bundle.getParcelable(str);
            if (t9Var != null) {
                bundle.remove(str);
                u9Var.s(w9Var.a(t9Var.b, t9Var.a));
            }
        } else if (ue6.ON_STOP.equals(ue6Var)) {
            zt2Var.e.remove(str);
        } else if (ue6.ON_DESTROY.equals(ue6Var)) {
            zt2Var.e(str);
        }
    }
}
