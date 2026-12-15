package defpackage;

import org.telegram.ui.ActionBar.e;
public final class x2a implements zmc {
    public final byte a;
    public final b3a b;

    public x2a(b3a b3aVar, byte b) {
        this.a = b;
        this.b = b3aVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        b3a b3aVar = this.b;
        switch (b) {
            case 0:
                a3a a3aVar = (a3a) obj;
                b3aVar.I = null;
                b3aVar.F = a3aVar;
                if (a3aVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                b3aVar.E = z;
                b3aVar.a();
                b3aVar.invalidate();
                gkb gkbVar = b3aVar.b;
                if (gkbVar != null) {
                    gkbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                a3a a3aVar2 = b3aVar.F;
                if (a3aVar2 != null || eVar == null) {
                    a3aVar2.c(eVar);
                    return;
                }
                return;
        }
    }
}
