package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class yr5 extends ms5 {
    public static yr5 g(HashMap hashMap) {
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
    public final cs5 f() {
        re9 re9Var = ((re9) this).n;
        us5 us5Var = re9Var.b;
        if (us5Var == null) {
            ve9 d = re9Var.d();
            re9Var.b = d;
            return d;
        }
        return us5Var;
    }

    @Override
    public final Collection values() {
        re9 re9Var = ((re9) this).n;
        us5 us5Var = re9Var.b;
        if (us5Var == null) {
            ve9 d = re9Var.d();
            re9Var.b = d;
            return d;
        }
        return us5Var;
    }
}
