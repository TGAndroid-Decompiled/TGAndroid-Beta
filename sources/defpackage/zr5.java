package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class zr5 extends ns5 {
    public static zr5 g(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? wpVar = new wp(i);
        wpVar.G(entrySet);
        return wpVar.E();
    }

    @Override
    public final ds5 f() {
        se9 se9Var = ((se9) this).n;
        vs5 vs5Var = se9Var.b;
        if (vs5Var == null) {
            we9 d = se9Var.d();
            se9Var.b = d;
            return d;
        }
        return vs5Var;
    }

    @Override
    public final Collection values() {
        se9 se9Var = ((se9) this).n;
        vs5 vs5Var = se9Var.b;
        if (vs5Var == null) {
            we9 d = se9Var.d();
            se9Var.b = d;
            return d;
        }
        return vs5Var;
    }
}
