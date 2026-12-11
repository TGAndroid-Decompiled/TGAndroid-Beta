package defpackage;
public final class y3b implements xkc {
    public final byte a = 1;
    public final o5b b;
    public final int c;
    public final xkc d;
    public final boolean[] e;
    public final xkc f;

    public y3b(o5b o5bVar, int i, xkc xkcVar, boolean[] zArr, xkc xkcVar2) {
        this.b = o5bVar;
        this.c = i;
        this.d = xkcVar;
        this.e = zArr;
        this.f = xkcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        xkc xkcVar = this.f;
        boolean[] zArr = this.e;
        xkc xkcVar2 = this.d;
        int i = this.c;
        o5b o5bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    o5bVar.P();
                }
                if (xkcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    xkcVar2.a(str);
                }
                if (xkcVar != null) {
                    xkcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    o5bVar.P();
                }
                if (xkcVar2 != null) {
                    xkcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (xkcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    xkcVar.a(str);
                    return;
                }
                return;
        }
    }

    public y3b(o5b o5bVar, boolean[] zArr, int i, xkc xkcVar, xkc xkcVar2) {
        this.b = o5bVar;
        this.e = zArr;
        this.c = i;
        this.d = xkcVar;
        this.f = xkcVar2;
    }
}
