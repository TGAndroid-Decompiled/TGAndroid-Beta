package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class yr8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(xr8.a, 0);
        hashMap.put(xr8.b, 1);
        hashMap.put(xr8.c, 2);
        for (xr8 xr8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(xr8Var)).intValue(), xr8Var);
        }
    }

    public static int a(xr8 xr8Var) {
        Integer num = (Integer) b.get(xr8Var);
        if (num != null) {
            return num.intValue();
        }
        tk4.g(xr8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static xr8 b(int i) {
        xr8 xr8Var = (xr8) a.get(i);
        if (xr8Var != null) {
            return xr8Var;
        }
        qf6.j(loa.k(i, "Unknown Priority for value "));
        return null;
    }
}
