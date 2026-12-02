package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class xr8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(wr8.a, 0);
        hashMap.put(wr8.b, 1);
        hashMap.put(wr8.c, 2);
        for (wr8 wr8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(wr8Var)).intValue(), wr8Var);
        }
    }

    public static int a(wr8 wr8Var) {
        Integer num = (Integer) b.get(wr8Var);
        if (num != null) {
            return num.intValue();
        }
        el4.h(wr8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static wr8 b(int i) {
        wr8 wr8Var = (wr8) a.get(i);
        if (wr8Var != null) {
            return wr8Var;
        }
        of6.i(dn9.k(i, "Unknown Priority for value "));
        return null;
    }
}
