package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class xx9 implements Iterable {
    public ux9 a;
    public ux9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx9.equals(java.lang.Object):boolean");
    }

    public ux9 h(Object obj) {
        ux9 ux9Var = this.a;
        while (ux9Var != null && !ux9Var.a.equals(obj)) {
            ux9Var = ux9Var.c;
        }
        return ux9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            tx9 tx9Var = (tx9) it;
            if (tx9Var.hasNext()) {
                i += ((Map.Entry) tx9Var.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        ux9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (wx9 wx9Var : weakHashMap.keySet()) {
                wx9Var.a(h);
            }
        }
        ux9 ux9Var = h.d;
        ux9 ux9Var2 = h.c;
        if (ux9Var != null) {
            ux9Var.c = ux9Var2;
        } else {
            this.a = ux9Var2;
        }
        ux9 ux9Var3 = h.c;
        if (ux9Var3 != null) {
            ux9Var3.d = ux9Var;
        } else {
            this.b = ux9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        tx9 tx9Var = new tx9(this.a, this.b, (byte) 0);
        this.c.put(tx9Var, Boolean.FALSE);
        return tx9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            tx9 tx9Var = (tx9) it;
            if (tx9Var.hasNext()) {
                sb.append(((Map.Entry) tx9Var.next()).toString());
                if (tx9Var.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
