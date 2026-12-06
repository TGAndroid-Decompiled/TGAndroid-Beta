package defpackage;

import android.util.SparseArray;
public final class x71 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public x71(long j) {
        this.a = j;
    }

    public final void a(g81 g81Var, int i) {
        SparseArray sparseArray = this.d;
        y71 y71Var = (y71) sparseArray.get(i, null);
        if (y71Var == null) {
            y71Var = new y71();
            sparseArray.put(i, y71Var);
        }
        long j = g81Var.c;
        y71Var.a += j;
        this.c += j;
        this.b++;
        y71Var.b.add(g81Var);
    }

    public final void b(g81 g81Var) {
        y71 y71Var = (y71) this.d.get(g81Var.d, null);
        if (y71Var != null && y71Var.b.remove(g81Var)) {
            long j = y71Var.a;
            long j2 = g81Var.c;
            y71Var.a = j - j2;
            this.c -= j2;
            this.b--;
        }
    }
}
