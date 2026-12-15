package defpackage;

import java.util.Arrays;
import java.util.Set;
import java.util.SortedSet;
public abstract class z9f {
    public static boolean a(Set set, Object obj) {
        if (set != obj) {
            if (obj instanceof Set) {
                Set set2 = (Set) obj;
                try {
                    if (set.size() == set2.size()) {
                        if (set.containsAll(set2)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public static jka b(Set set, js8 js8Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof jka) {
                jka jkaVar = (jka) sortedSet;
                js8 js8Var2 = jkaVar.b;
                js8Var2.getClass();
                return new jka((SortedSet) jkaVar.a, new ks8(Arrays.asList(js8Var2, js8Var)));
            }
            return new jka(sortedSet, js8Var);
        } else if (set instanceof jka) {
            jka jkaVar2 = (jka) set;
            js8 js8Var3 = jkaVar2.b;
            js8Var3.getClass();
            return new jka(jkaVar2.a, new ks8(Arrays.asList(js8Var3, js8Var)));
        } else {
            set.getClass();
            return new jka(set, js8Var);
        }
    }

    public static int c(Set set) {
        int i;
        int i2 = 0;
        for (Object obj : set) {
            if (obj != null) {
                i = obj.hashCode();
            } else {
                i = 0;
            }
            i2 = ~(~(i2 + i));
        }
        return i2;
    }

    public static ika d(kv5 kv5Var, kv5 kv5Var2) {
        k7f.l(kv5Var, "set1");
        k7f.l(kv5Var2, "set2");
        return new ika(kv5Var, kv5Var2);
    }
}
