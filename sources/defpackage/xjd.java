package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class xjd implements RequestTimeDelegate {
    public final zjd a;
    public final yjd b;

    public xjd(zjd zjdVar, yjd yjdVar) {
        this.a = zjdVar;
        this.b = yjdVar;
    }

    @Override
    public final void run(long j) {
        cm.f3(new exa(this.a, this.b, j, (byte) 20));
    }
}
