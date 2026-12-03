package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class wr8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(vr8.a, 0);
        hashMap.put(vr8.b, 1);
        hashMap.put(vr8.c, 2);
        for (vr8 vr8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(vr8Var)).intValue(), vr8Var);
        }
    }

    public static int a(vr8 vr8Var) {
        Integer num = (Integer) b.get(vr8Var);
        if (num != null) {
            return num.intValue();
        }
        dl4.h(vr8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static vr8 b(int i) {
        vr8 vr8Var = (vr8) a.get(i);
        if (vr8Var != null) {
            return vr8Var;
        }
        nf6.i(cn9.k(i, "Unknown Priority for value "));
        return null;
    }
}
