package defpackage;

import android.util.SparseBooleanArray;
public final class zn8 {
    public static final tn4 b;
    public static final tn4 c;
    public final w41 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            p5f.p(!false);
            sparseBooleanArray.append(i, true);
        }
        p5f.p(!false);
        b = new tn4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            p5f.p(!false);
            sparseBooleanArray2.append(i2, true);
        }
        p5f.p(!false);
        c = new tn4(sparseBooleanArray2);
    }

    public zn8(ao8 ao8Var) {
        w41 w41Var = new w41();
        this.a = w41Var;
        w41Var.e(ao8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final ao8 b() {
        return new ao8(this.a.g());
    }

    public zn8() {
        this.a = new w41();
    }
}
