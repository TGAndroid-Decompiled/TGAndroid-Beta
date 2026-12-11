package defpackage;

import android.util.SparseArray;
public final class zr2 {
    public static final zr2 a;
    public static final zr2[] b;
    zr2 EF0;

    static {
        Enum r0 = new Enum("NOT_SET", 0);
        ?? r1 = new Enum("EVENT_OVERRIDE", 1);
        a = r1;
        b = new zr2[]{r0, r1};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r0);
        sparseArray.put(5, r1);
    }

    public static zr2 valueOf(String str) {
        return (zr2) Enum.valueOf(zr2.class, str);
    }

    public static zr2[] values() {
        return (zr2[]) b.clone();
    }
}
