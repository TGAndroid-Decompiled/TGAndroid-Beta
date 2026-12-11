package defpackage;

import android.os.Bundle;
import java.util.HashMap;
public final class w9 implements w86 {
    public final String a;
    public final t9 b;
    public final v9 c;
    public final is2 d;

    public w9(is2 is2Var, String str, t9 t9Var, v9 v9Var) {
        this.d = is2Var;
        this.a = str;
        this.b = t9Var;
        this.c = v9Var;
    }

    @Override
    public final void b(z86 z86Var, p86 p86Var) {
        boolean equals = p86.ON_START.equals(p86Var);
        String str = this.a;
        is2 is2Var = this.d;
        if (equals) {
            HashMap hashMap = is2Var.e;
            Bundle bundle = is2Var.g;
            HashMap hashMap2 = is2Var.f;
            t9 t9Var = this.b;
            v9 v9Var = this.c;
            hashMap.put(str, new y9(t9Var, v9Var));
            if (hashMap2.containsKey(str)) {
                Object obj = hashMap2.get(str);
                hashMap2.remove(str);
                t9Var.n(obj);
            }
            s9 s9Var = (s9) bundle.getParcelable(str);
            if (s9Var != null) {
                bundle.remove(str);
                t9Var.n(v9Var.a(s9Var.b, s9Var.a));
            }
        } else if (p86.ON_STOP.equals(p86Var)) {
            is2Var.e.remove(str);
        } else if (p86.ON_DESTROY.equals(p86Var)) {
            is2Var.e(str);
        }
    }
}
