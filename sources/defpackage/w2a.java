package defpackage;

import org.telegram.ui.ActionBar.e;
public final class w2a implements xmc {
    public final byte a;
    public final a3a b;

    public w2a(a3a a3aVar, byte b) {
        this.a = b;
        this.b = a3aVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        a3a a3aVar = this.b;
        switch (b) {
            case 0:
                z2a z2aVar = (z2a) obj;
                a3aVar.I = null;
                a3aVar.F = z2aVar;
                if (z2aVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                a3aVar.E = z;
                a3aVar.a();
                a3aVar.invalidate();
                dkb dkbVar = a3aVar.b;
                if (dkbVar != null) {
                    dkbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                z2a z2aVar2 = a3aVar.F;
                if (z2aVar2 != null || eVar == null) {
                    z2aVar2.c(eVar);
                    return;
                }
                return;
        }
    }
}
