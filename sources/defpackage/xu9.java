package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class xu9 implements Iterable {
    public uu9 a;
    public uu9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu9.equals(java.lang.Object):boolean");
    }

    public uu9 h(Object obj) {
        uu9 uu9Var = this.a;
        while (uu9Var != null && !uu9Var.a.equals(obj)) {
            uu9Var = uu9Var.c;
        }
        return uu9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            tu9 tu9Var = (tu9) it;
            if (tu9Var.hasNext()) {
                i += ((Map.Entry) tu9Var.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        uu9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (wu9 wu9Var : weakHashMap.keySet()) {
                wu9Var.a(h);
            }
        }
        uu9 uu9Var = h.d;
        uu9 uu9Var2 = h.c;
        if (uu9Var != null) {
            uu9Var.c = uu9Var2;
        } else {
            this.a = uu9Var2;
        }
        uu9 uu9Var3 = h.c;
        if (uu9Var3 != null) {
            uu9Var3.d = uu9Var;
        } else {
            this.b = uu9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        tu9 tu9Var = new tu9(this.a, this.b, (byte) 0);
        this.c.put(tu9Var, Boolean.FALSE);
        return tu9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            tu9 tu9Var = (tu9) it;
            if (tu9Var.hasNext()) {
                sb.append(((Map.Entry) tu9Var.next()).toString());
                if (tu9Var.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
