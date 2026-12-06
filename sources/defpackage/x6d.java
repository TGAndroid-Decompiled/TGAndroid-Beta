package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class x6d implements RequestTimeDelegate {
    public final z6d a;
    public final y6d b;

    public x6d(z6d z6dVar, y6d y6dVar) {
        this.a = z6dVar;
        this.b = y6dVar;
    }

    @Override
    public final void run(long j) {
        ul.e3(new cdb(this.a, this.b, j, (byte) 15));
    }
}
