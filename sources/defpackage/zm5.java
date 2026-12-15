package defpackage;

import java.util.List;
public final class zm5 extends ai0 {
    public final List d;
    public final long e;

    public zm5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((mn5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long d() {
        b();
        mn5 mn5Var = (mn5) this.d.get((int) this.c);
        return this.e + mn5Var.e + mn5Var.c;
    }
}
