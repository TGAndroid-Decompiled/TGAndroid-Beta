package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class x3d implements Runnable {
    public final byte a;
    public final a4d b;
    public final z3d c;

    public x3d(a4d a4dVar, z3d z3dVar, byte b) {
        this.a = b;
        this.b = a4dVar;
        this.c = z3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z3d z3dVar = this.c;
        a4d a4dVar = this.b;
        switch (b) {
            case 0:
                if (((z3d) a4dVar.c) == z3dVar) {
                    a4dVar.d = null;
                    a4dVar.p(z3dVar);
                    return;
                }
                return;
            case 1:
                if (((z3d) a4dVar.c) == z3dVar) {
                    x3d x3dVar = (x3d) a4dVar.d;
                    if (x3dVar != null) {
                        gl.r(x3dVar);
                        a4dVar.d = null;
                    }
                    int i = z3dVar.d;
                    if (i == 0) {
                        a4dVar.p(z3dVar);
                        return;
                    }
                    x3d x3dVar2 = new x3d(a4dVar, z3dVar, (byte) 2);
                    a4dVar.e = x3dVar2;
                    gl.e3(x3dVar2, 20000L);
                    ku2 ku2Var = z3dVar.a;
                    ((ConnectionsManager) ku2Var.b).checkWebProxyInternal(z3dVar.b, i, new y3d(a4dVar, z3dVar));
                    return;
                }
                return;
            default:
                if (((z3d) a4dVar.c) == z3dVar) {
                    a4dVar.e = null;
                    a4dVar.p(z3dVar);
                    return;
                }
                return;
        }
    }
}
