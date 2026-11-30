package defpackage;
public final class yb1 implements ngc {
    public final byte a;
    public final gfb b;

    public yb1(gfb gfbVar, byte b) {
        this.a = b;
        this.b = gfbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        gfb gfbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                gfbVar.setPeriod(num.intValue());
                ngc ngcVar = gfbVar.B1;
                if (ngcVar != null) {
                    ngcVar.a(num);
                    return;
                }
                return;
            default:
                ngc ngcVar2 = gfbVar.C1;
                if (ngcVar2 != null) {
                    ngcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
