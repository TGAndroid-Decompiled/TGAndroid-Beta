package defpackage;
public final class xvb implements glc {
    public final byte a;
    public final boolean b;
    public final String c;

    public xvb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        lwb lwbVar = null;
        hwb hwbVar = null;
        String str = this.c;
        boolean z = this.b;
        e4d e4dVar = (e4d) obj;
        switch (b) {
            case 0:
                if (e4dVar != null && z && nwb.Bm.add(str)) {
                    mwb mwbVar = nwb.I;
                    if (mwbVar != null) {
                        lwbVar = mwbVar.i(false);
                    }
                    if (lwbVar != null && str.equals(lwbVar.o)) {
                        nwb.u1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (e4dVar != null && z && nwb.Bm.add(str)) {
                    mwb mwbVar2 = nwb.I;
                    if (mwbVar2 != null) {
                        hwbVar = mwbVar2.j0;
                    }
                    if (hwbVar != null && str.equals(hwbVar.c)) {
                        nwb.u1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
