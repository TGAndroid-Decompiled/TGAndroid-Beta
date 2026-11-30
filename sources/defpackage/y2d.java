package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class y2d implements RequestTimeDelegate {
    public final a3d a;
    public final z2d b;

    public y2d(a3d a3dVar, z2d z2dVar) {
        this.a = a3dVar;
        this.b = z2dVar;
    }

    @Override
    public final void run(long j) {
        hl.d3(new g9b(this.a, this.b, j, (byte) 15));
    }
}
