package defpackage;
public final class yb1 implements gfc {
    public final byte a;
    public final zdb b;

    public yb1(zdb zdbVar, byte b) {
        this.a = b;
        this.b = zdbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zdb zdbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                zdbVar.setPeriod(num.intValue());
                gfc gfcVar = zdbVar.B1;
                if (gfcVar != null) {
                    gfcVar.a(num);
                    return;
                }
                return;
            default:
                gfc gfcVar2 = zdbVar.C1;
                if (gfcVar2 != null) {
                    gfcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
