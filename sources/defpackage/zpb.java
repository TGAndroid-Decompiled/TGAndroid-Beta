package defpackage;
public final class zpb implements gfc {
    public final byte a;
    public final boolean b;
    public final String c;

    public zpb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nqb nqbVar = null;
        jqb jqbVar = null;
        String str = this.c;
        boolean z = this.b;
        vxc vxcVar = (vxc) obj;
        switch (b) {
            case 0:
                if (vxcVar != null && z && pqb.Dm.add(str)) {
                    oqb oqbVar = pqb.I;
                    if (oqbVar != null) {
                        nqbVar = oqbVar.i(false);
                    }
                    if (nqbVar != null && str.equals(nqbVar.o)) {
                        pqb.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (vxcVar != null && z && pqb.Dm.add(str)) {
                    oqb oqbVar2 = pqb.I;
                    if (oqbVar2 != null) {
                        jqbVar = oqbVar2.j0;
                    }
                    if (jqbVar != null && str.equals(jqbVar.c)) {
                        pqb.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
