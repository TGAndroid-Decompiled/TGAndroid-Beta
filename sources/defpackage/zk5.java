package defpackage;

import java.util.List;
public final class zk5 extends th0 {
    public final List d;
    public final long e;

    public zk5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((ml5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long h() {
        b();
        ml5 ml5Var = (ml5) this.d.get((int) this.c);
        return this.e + ml5Var.e + ml5Var.c;
    }
}
