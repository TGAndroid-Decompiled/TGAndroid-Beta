package defpackage;

import android.util.SparseArray;
public final class w81 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public w81(long j) {
        this.a = j;
    }

    public final void a(f91 f91Var, int i) {
        SparseArray sparseArray = this.d;
        x81 x81Var = (x81) sparseArray.get(i, null);
        if (x81Var == null) {
            x81Var = new x81();
            sparseArray.put(i, x81Var);
        }
        long j = f91Var.c;
        x81Var.a += j;
        this.c += j;
        this.b++;
        x81Var.b.add(f91Var);
    }

    public final void b(f91 f91Var) {
        x81 x81Var = (x81) this.d.get(f91Var.d, null);
        if (x81Var != null && x81Var.b.remove(f91Var)) {
            long j = x81Var.a;
            long j2 = f91Var.c;
            x81Var.a = j - j2;
            this.c -= j2;
            this.b--;
        }
    }
}
