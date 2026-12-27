package defpackage;

import android.os.Bundle;
import java.util.HashMap;
public final class x9 implements cg6 {
    public final String a;
    public final u9 b;
    public final w9 c;
    public final uu2 d;

    public x9(uu2 uu2Var, String str, u9 u9Var, w9 w9Var) {
        this.d = uu2Var;
        this.a = str;
        this.b = u9Var;
        this.c = w9Var;
    }

    @Override
    public final void b(fg6 fg6Var, vf6 vf6Var) {
        boolean equals = vf6.ON_START.equals(vf6Var);
        String str = this.a;
        uu2 uu2Var = this.d;
        if (equals) {
            HashMap hashMap = uu2Var.e;
            Bundle bundle = uu2Var.g;
            HashMap hashMap2 = uu2Var.f;
            u9 u9Var = this.b;
            w9 w9Var = this.c;
            hashMap.put(str, new z9(u9Var, w9Var));
            if (hashMap2.containsKey(str)) {
                Object obj = hashMap2.get(str);
                hashMap2.remove(str);
                u9Var.j(obj);
            }
            t9 t9Var = (t9) bundle.getParcelable(str);
            if (t9Var != null) {
                bundle.remove(str);
                u9Var.j(w9Var.a(t9Var.b, t9Var.a));
            }
        } else if (vf6.ON_STOP.equals(vf6Var)) {
            uu2Var.e.remove(str);
        } else if (vf6.ON_DESTROY.equals(vf6Var)) {
            uu2Var.e(str);
        }
    }
}
