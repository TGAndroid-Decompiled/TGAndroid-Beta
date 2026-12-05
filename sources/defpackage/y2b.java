package defpackage;
public final class y2b implements fkc {
    public final byte a = 1;
    public final o4b b;
    public final int c;
    public final fkc d;
    public final boolean[] e;
    public final fkc f;

    public y2b(o4b o4bVar, int i, fkc fkcVar, boolean[] zArr, fkc fkcVar2) {
        this.b = o4bVar;
        this.c = i;
        this.d = fkcVar;
        this.e = zArr;
        this.f = fkcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        fkc fkcVar = this.f;
        boolean[] zArr = this.e;
        fkc fkcVar2 = this.d;
        int i = this.c;
        o4b o4bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    o4bVar.P();
                }
                if (fkcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    fkcVar2.a(str);
                }
                if (fkcVar != null) {
                    fkcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    o4bVar.P();
                }
                if (fkcVar2 != null) {
                    fkcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (fkcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    fkcVar.a(str);
                    return;
                }
                return;
        }
    }

    public y2b(o4b o4bVar, boolean[] zArr, int i, fkc fkcVar, fkc fkcVar2) {
        this.b = o4bVar;
        this.e = zArr;
        this.c = i;
        this.d = fkcVar;
        this.f = fkcVar2;
    }
}
