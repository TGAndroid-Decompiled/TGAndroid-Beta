package defpackage;

import java.util.List;
public final class xs5 extends mj0 {
    public final List d;
    public final long e;

    public xs5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long B() {
        a();
        return this.e + ((kt5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long t0() {
        a();
        kt5 kt5Var = (kt5) this.d.get((int) this.c);
        return this.e + kt5Var.e + kt5Var.c;
    }
}
