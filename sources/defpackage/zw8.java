package defpackage;

import android.util.SparseBooleanArray;
public final class zw8 {
    public static final ht4 b;
    public static final ht4 c;
    public final n61 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            alf.q(!false);
            sparseBooleanArray.append(i, true);
        }
        alf.q(!false);
        b = new ht4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            alf.q(!false);
            sparseBooleanArray2.append(i2, true);
        }
        alf.q(!false);
        c = new ht4(sparseBooleanArray2);
    }

    public zw8(ax8 ax8Var) {
        n61 n61Var = new n61();
        this.a = n61Var;
        n61Var.c(ax8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final ax8 b() {
        return new ax8(this.a.f());
    }

    public zw8() {
        this.a = new n61();
    }
}
