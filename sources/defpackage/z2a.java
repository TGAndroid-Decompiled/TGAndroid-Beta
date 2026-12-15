package defpackage;

import org.telegram.ui.ActionBar.e;
public final class z2a implements cnc {
    public final byte a;
    public final d3a b;

    public z2a(d3a d3aVar, byte b) {
        this.a = b;
        this.b = d3aVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        d3a d3aVar = this.b;
        switch (b) {
            case 0:
                c3a c3aVar = (c3a) obj;
                d3aVar.I = null;
                d3aVar.F = c3aVar;
                if (c3aVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                d3aVar.E = z;
                d3aVar.a();
                d3aVar.invalidate();
                ikb ikbVar = d3aVar.b;
                if (ikbVar != null) {
                    ikbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                c3a c3aVar2 = d3aVar.F;
                if (c3aVar2 != null || eVar == null) {
                    c3aVar2.c(eVar);
                    return;
                }
                return;
        }
    }
}
