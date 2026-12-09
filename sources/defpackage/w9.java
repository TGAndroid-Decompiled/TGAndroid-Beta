package defpackage;

import android.os.Bundle;
import java.util.HashMap;
public final class w9 implements y86 {
    public final String a;
    public final t9 b;
    public final v9 c;
    public final js2 d;

    public w9(js2 js2Var, String str, t9 t9Var, v9 v9Var) {
        this.d = js2Var;
        this.a = str;
        this.b = t9Var;
        this.c = v9Var;
    }

    @Override
    public final void b(b96 b96Var, r86 r86Var) {
        boolean equals = r86.ON_START.equals(r86Var);
        String str = this.a;
        js2 js2Var = this.d;
        if (equals) {
            HashMap hashMap = js2Var.e;
            Bundle bundle = js2Var.g;
            HashMap hashMap2 = js2Var.f;
            t9 t9Var = this.b;
            v9 v9Var = this.c;
            hashMap.put(str, new y9(t9Var, v9Var));
            if (hashMap2.containsKey(str)) {
                Object obj = hashMap2.get(str);
                hashMap2.remove(str);
                t9Var.q(obj);
            }
            s9 s9Var = (s9) bundle.getParcelable(str);
            if (s9Var != null) {
                bundle.remove(str);
                t9Var.q(v9Var.a(s9Var.b, s9Var.a));
            }
        } else if (r86.ON_STOP.equals(r86Var)) {
            js2Var.e.remove(str);
        } else if (r86.ON_DESTROY.equals(r86Var)) {
            js2Var.e(str);
        }
    }
}
