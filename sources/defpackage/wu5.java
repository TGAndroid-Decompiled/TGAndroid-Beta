package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class wu5 extends jv5 {
    public static wu5 j(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? wqVar = new wq(i);
        wqVar.F(entrySet);
        return wqVar.D();
    }

    @Override
    public final av5 i() {
        return ((fj9) this).n.keySet();
    }

    @Override
    public final Collection values() {
        return ((fj9) this).n.keySet();
    }
}
