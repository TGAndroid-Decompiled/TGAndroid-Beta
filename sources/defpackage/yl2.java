package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class yl2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public yl2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            ue6 ue6Var = (ue6) entry.getValue();
            List list = (List) this.a.get(ue6Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(ue6Var, list);
            }
            list.add((zl2) entry.getKey());
        }
    }

    public static void a(List list, ef6 ef6Var, ue6 ue6Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                zl2 zl2Var = (zl2) list.get(size);
                Method method = zl2Var.b;
                try {
                    byte b = zl2Var.a;
                    if (b != 0) {
                        if (b != 1) {
                            if (b == 2) {
                                method.invoke(obj, ef6Var, ue6Var);
                            }
                        } else {
                            method.invoke(obj, ef6Var);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e) {
                    nhc.n(e);
                    return;
                } catch (InvocationTargetException e2) {
                    nhc.k("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
