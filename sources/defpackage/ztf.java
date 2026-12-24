package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public abstract class ztf {
    public static boolean a(cua cuaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof e6e) {
            collection = ((e6e) collection).zza();
        }
        boolean z = false;
        if ((collection instanceof Set) && collection.size() > cuaVar.size()) {
            Iterator<E> it = cuaVar.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }
        for (Object obj : collection) {
            z |= cuaVar.remove(obj);
        }
        return z;
    }
}
