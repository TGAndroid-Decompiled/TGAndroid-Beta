package defpackage;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
public abstract class xef {
    public static boolean a(Iterable iterable, q09 q09Var) {
        Iterator it = iterable.iterator();
        alf.l(q09Var, "predicate");
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (q09Var.apply(it.next())) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return false;
        }
        return true;
    }

    public static Object b(AbstractCollection abstractCollection, Object obj) {
        Iterator it = abstractCollection.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return obj;
    }

    public static Object c(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (!list.isEmpty()) {
                return ds1.n(1, list);
            }
            ff5.o();
            return null;
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static void d(List list, q09 q09Var, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (q09Var.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }
}
