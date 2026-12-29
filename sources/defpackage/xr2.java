package defpackage;

import android.util.SparseArray;
public final class xr2 {
    public static final xr2 a;
    public static final xr2[] b;
    xr2 EF0;

    static {
        Enum r0 = new Enum("NOT_SET", 0);
        ?? r1 = new Enum("EVENT_OVERRIDE", 1);
        a = r1;
        b = new xr2[]{r0, r1};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r0);
        sparseArray.put(5, r1);
    }

    public static xr2 valueOf(String str) {
        return (xr2) Enum.valueOf(xr2.class, str);
    }

    public static xr2[] values() {
        return (xr2[]) b.clone();
    }
}
