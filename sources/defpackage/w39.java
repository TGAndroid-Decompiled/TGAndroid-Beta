package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class w39 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(v39.a, 0);
        hashMap.put(v39.b, 1);
        hashMap.put(v39.c, 2);
        for (v39 v39Var : hashMap.keySet()) {
            a.append(((Integer) b.get(v39Var)).intValue(), v39Var);
        }
    }

    public static int a(v39 v39Var) {
        Integer num = (Integer) b.get(v39Var);
        if (num != null) {
            return num.intValue();
        }
        jr4.g(v39Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static v39 b(int i) {
        v39 v39Var = (v39) a.get(i);
        if (v39Var != null) {
            return v39Var;
        }
        wo6.j(dg9.m(i, "Unknown Priority for value "));
        return null;
    }
}
