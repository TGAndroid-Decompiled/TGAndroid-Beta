package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class yx9 implements Iterable {
    public vx9 a;
    public vx9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx9.equals(java.lang.Object):boolean");
    }

    public vx9 h(Object obj) {
        vx9 vx9Var = this.a;
        while (vx9Var != null && !vx9Var.a.equals(obj)) {
            vx9Var = vx9Var.c;
        }
        return vx9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            ux9 ux9Var = (ux9) it;
            if (ux9Var.hasNext()) {
                i += ((Map.Entry) ux9Var.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        vx9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (xx9 xx9Var : weakHashMap.keySet()) {
                xx9Var.a(h);
            }
        }
        vx9 vx9Var = h.d;
        vx9 vx9Var2 = h.c;
        if (vx9Var != null) {
            vx9Var.c = vx9Var2;
        } else {
            this.a = vx9Var2;
        }
        vx9 vx9Var3 = h.c;
        if (vx9Var3 != null) {
            vx9Var3.d = vx9Var;
        } else {
            this.b = vx9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        ux9 ux9Var = new ux9(this.a, this.b, (byte) 0);
        this.c.put(ux9Var, Boolean.FALSE);
        return ux9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            ux9 ux9Var = (ux9) it;
            if (ux9Var.hasNext()) {
                sb.append(((Map.Entry) ux9Var.next()).toString());
                if (ux9Var.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
