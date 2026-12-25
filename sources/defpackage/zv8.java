package defpackage;

import android.util.SparseBooleanArray;
public final class zv8 {
    public static final ft4 b;
    public static final ft4 c;
    public final l61 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            tjf.q(!false);
            sparseBooleanArray.append(i, true);
        }
        tjf.q(!false);
        b = new ft4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            tjf.q(!false);
            sparseBooleanArray2.append(i2, true);
        }
        tjf.q(!false);
        c = new ft4(sparseBooleanArray2);
    }

    public zv8(aw8 aw8Var) {
        l61 l61Var = new l61();
        this.a = l61Var;
        l61Var.c(aw8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final aw8 b() {
        return new aw8(this.a.f());
    }

    public zv8() {
        this.a = new l61();
    }
}
