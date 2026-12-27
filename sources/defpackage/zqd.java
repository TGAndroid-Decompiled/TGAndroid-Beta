package defpackage;
public final class zqd implements qhe {
    public final byte a;
    public final boolean b;
    public final String c;

    public zqd(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mrd mrdVar = null;
        jrd jrdVar = null;
        String str = this.c;
        boolean z = this.b;
        f2f f2fVar = (f2f) obj;
        switch (b) {
            case 0:
                if (f2fVar != null && z && ord.vm.add(str)) {
                    nrd nrdVar = ord.I;
                    if (nrdVar != null) {
                        mrdVar = nrdVar.i(false);
                    }
                    if (mrdVar != null && str.equals(mrdVar.o)) {
                        ord.t1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (f2fVar != null && z && ord.vm.add(str)) {
                    nrd nrdVar2 = ord.I;
                    if (nrdVar2 != null) {
                        jrdVar = nrdVar2.m0;
                    }
                    if (jrdVar != null && str.equals(jrdVar.c)) {
                        ord.t1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
