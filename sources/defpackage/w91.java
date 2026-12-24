package defpackage;

import android.util.SparseArray;
public final class w91 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public w91(long j) {
        this.a = j;
    }

    public final void a(ga1 ga1Var, int i) {
        SparseArray sparseArray = this.d;
        x91 x91Var = (x91) sparseArray.get(i, null);
        if (x91Var == null) {
            x91Var = new x91();
            sparseArray.put(i, x91Var);
        }
        long j = ga1Var.c;
        x91Var.a += j;
        this.c += j;
        this.b++;
        x91Var.b.add(ga1Var);
    }

    public final void b(ga1 ga1Var) {
        x91 x91Var = (x91) this.d.get(ga1Var.d, null);
        if (x91Var != null && x91Var.b.remove(ga1Var)) {
            long j = x91Var.a;
            long j2 = ga1Var.c;
            x91Var.a = j - j2;
            this.c -= j2;
            this.b--;
        }
    }
}
