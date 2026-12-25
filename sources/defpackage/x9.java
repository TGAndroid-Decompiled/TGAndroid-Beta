package defpackage;

import android.os.Bundle;
import java.util.HashMap;
public final class x9 implements hg6 {
    public final String a;
    public final u9 b;
    public final w9 c;
    public final av2 d;

    public x9(av2 av2Var, String str, u9 u9Var, w9 w9Var) {
        this.d = av2Var;
        this.a = str;
        this.b = u9Var;
        this.c = w9Var;
    }

    @Override
    public final void b(kg6 kg6Var, ag6 ag6Var) {
        boolean equals = ag6.ON_START.equals(ag6Var);
        String str = this.a;
        av2 av2Var = this.d;
        if (equals) {
            HashMap hashMap = av2Var.e;
            Bundle bundle = av2Var.g;
            HashMap hashMap2 = av2Var.f;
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
        } else if (ag6.ON_STOP.equals(ag6Var)) {
            av2Var.e.remove(str);
        } else if (ag6.ON_DESTROY.equals(ag6Var)) {
            av2Var.e(str);
        }
    }
}
