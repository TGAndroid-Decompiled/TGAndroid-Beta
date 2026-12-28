package defpackage;

import android.util.SparseArray;
public final class wr2 {
    public static final wr2 a;
    public static final wr2[] b;
    wr2 EF0;

    static {
        Enum r0 = new Enum("NOT_SET", 0);
        ?? r1 = new Enum("EVENT_OVERRIDE", 1);
        a = r1;
        b = new wr2[]{r0, r1};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r0);
        sparseArray.put(5, r1);
    }

    public static wr2 valueOf(String str) {
        return (wr2) Enum.valueOf(wr2.class, str);
    }

    public static wr2[] values() {
        return (wr2[]) b.clone();
    }
}
