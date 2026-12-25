package defpackage;
public final class xe1 implements cxc {
    public final byte a;
    public final kub b;

    public xe1(kub kubVar, byte b) {
        this.a = b;
        this.b = kubVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kub kubVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                kubVar.setPeriod(num.intValue());
                cxc cxcVar = kubVar.E1;
                if (cxcVar != null) {
                    cxcVar.a(num);
                    return;
                }
                return;
            default:
                cxc cxcVar2 = kubVar.F1;
                if (cxcVar2 != null) {
                    cxcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
