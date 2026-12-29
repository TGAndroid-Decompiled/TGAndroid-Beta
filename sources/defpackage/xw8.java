package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class xw8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(ww8.a, 0);
        hashMap.put(ww8.b, 1);
        hashMap.put(ww8.c, 2);
        for (ww8 ww8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(ww8Var)).intValue(), ww8Var);
        }
    }

    public static int a(ww8 ww8Var) {
        Integer num = (Integer) b.get(ww8Var);
        if (num != null) {
            return num.intValue();
        }
        gn4.g(ww8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static ww8 b(int i) {
        ww8 ww8Var = (ww8) a.get(i);
        if (ww8Var != null) {
            return ww8Var;
        }
        ej6.j(mob.j(i, "Unknown Priority for value "));
        return null;
    }
}
