package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class y3d implements RequestTimeDelegate {
    public final a4d a;
    public final z3d b;

    public y3d(a4d a4dVar, z3d z3dVar) {
        this.a = a4dVar;
        this.b = z3dVar;
    }

    @Override
    public final void run(long j) {
        gl.d3(new hab(this.a, this.b, j, (byte) 15));
    }
}
