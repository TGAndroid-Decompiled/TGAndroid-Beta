package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class w29 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(v29.a, 0);
        hashMap.put(v29.b, 1);
        hashMap.put(v29.c, 2);
        for (v29 v29Var : hashMap.keySet()) {
            a.append(((Integer) b.get(v29Var)).intValue(), v29Var);
        }
    }

    public static int a(v29 v29Var) {
        Integer num = (Integer) b.get(v29Var);
        if (num != null) {
            return num.intValue();
        }
        hr4.f(v29Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static v29 b(int i) {
        v29 v29Var = (v29) a.get(i);
        if (v29Var != null) {
            return v29Var;
        }
        to6.k(bxb.i(i, "Unknown Priority for value "));
        return null;
    }
}
