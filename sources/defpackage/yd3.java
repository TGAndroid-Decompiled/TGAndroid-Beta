package defpackage;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class yd3 {
    public final String a;
    public final o15 b;

    public yd3(Set set, o15 o15Var) {
        this.a = b(set);
        this.b = o15Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            aa0 aa0Var = (aa0) it.next();
            sb.append(aa0Var.a);
            sb.append('/');
            sb.append(aa0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        o15 o15Var = this.b;
        synchronized (((HashSet) o15Var.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) o15Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(o15Var.G());
    }
}
