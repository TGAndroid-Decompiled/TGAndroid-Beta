package defpackage;
public final class vub implements fkc {
    public final byte a;
    public final boolean b;
    public final String c;

    public vub(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jvb jvbVar = null;
        gvb gvbVar = null;
        String str = this.c;
        boolean z = this.b;
        c3d c3dVar = (c3d) obj;
        switch (b) {
            case 0:
                if (c3dVar != null && z && lvb.Dm.add(str)) {
                    kvb kvbVar = lvb.I;
                    if (kvbVar != null) {
                        jvbVar = kvbVar.i(false);
                    }
                    if (jvbVar != null && str.equals(jvbVar.o)) {
                        lvb.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (c3dVar != null && z && lvb.Dm.add(str)) {
                    kvb kvbVar2 = lvb.I;
                    if (kvbVar2 != null) {
                        gvbVar = kvbVar2.j0;
                    }
                    if (gvbVar != null && str.equals(gvbVar.c)) {
                        lvb.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
