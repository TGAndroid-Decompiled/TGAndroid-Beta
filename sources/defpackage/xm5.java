package defpackage;

import java.util.List;
public final class xm5 extends ai0 {
    public final List d;
    public final long e;

    public xm5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((kn5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long d() {
        b();
        kn5 kn5Var = (kn5) this.d.get((int) this.c);
        return this.e + kn5Var.e + kn5Var.c;
    }
}
