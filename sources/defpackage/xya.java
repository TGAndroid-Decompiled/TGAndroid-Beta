package defpackage;
public final class xya implements yjf {
    public final byte a = 1;
    public final l0b b;
    public final int c;
    public final yjf d;
    public final boolean[] e;
    public final yjf f;

    public xya(l0b l0bVar, int i, yjf yjfVar, boolean[] zArr, yjf yjfVar2) {
        this.b = l0bVar;
        this.c = i;
        this.d = yjfVar;
        this.e = zArr;
        this.f = yjfVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        yjf yjfVar = this.f;
        boolean[] zArr = this.e;
        yjf yjfVar2 = this.d;
        int i = this.c;
        l0b l0bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    l0bVar.P();
                }
                if (yjfVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    yjfVar2.a(str);
                }
                if (yjfVar != null) {
                    yjfVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    l0bVar.P();
                }
                if (yjfVar2 != null) {
                    yjfVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (yjfVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    yjfVar.a(str);
                    return;
                }
                return;
        }
    }

    public xya(l0b l0bVar, boolean[] zArr, int i, yjf yjfVar, yjf yjfVar2) {
        this.b = l0bVar;
        this.e = zArr;
        this.c = i;
        this.d = yjfVar;
        this.f = yjfVar2;
    }
}
