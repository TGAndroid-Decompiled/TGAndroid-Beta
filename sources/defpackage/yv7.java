package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
public final class yv7 {
    public final HashMap a = new HashMap();

    public yv7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            xv7 xv7Var = (xv7) it.next();
            xv7Var.getClass();
            if (this.a.containsKey(vy5.class)) {
                Integer num = (Integer) hashMap.get(vy5.class);
                rjf.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(vy5.class, xv7Var.a);
            hashMap.put(vy5.class, 0);
        }
    }
}
