package defpackage;

import org.telegram.ui.ActionBar.e;
public final class w1a implements glc {
    public final byte a;
    public final a2a b;

    public w1a(a2a a2aVar, byte b) {
        this.a = b;
        this.b = a2aVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        a2a a2aVar = this.b;
        switch (b) {
            case 0:
                z1a z1aVar = (z1a) obj;
                a2aVar.I = null;
                a2aVar.F = z1aVar;
                if (z1aVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                a2aVar.E = z;
                a2aVar.a();
                a2aVar.invalidate();
                pib pibVar = a2aVar.b;
                if (pibVar != null) {
                    pibVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                z1a z1aVar2 = a2aVar.F;
                if (z1aVar2 != null || eVar == null) {
                    z1aVar2.c(eVar);
                    return;
                }
                return;
        }
    }
}
