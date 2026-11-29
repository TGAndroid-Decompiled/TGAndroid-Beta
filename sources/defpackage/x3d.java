package defpackage;

import org.telegram.utils.twidget.z;
public final class x3d implements Runnable {
    public final byte a;
    public final y3d b;

    public x3d(y3d y3dVar, byte b) {
        this.a = b;
        this.b = y3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y3d y3dVar = this.b;
        switch (b) {
            case 0:
                z zVar = y3dVar.e;
                if (zVar != null) {
                    zVar.f(y3dVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = y3dVar.e;
                if (zVar2 != null) {
                    zVar2.f(y3dVar.w);
                    return;
                }
                return;
        }
    }
}
