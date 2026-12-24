package defpackage;
public final class ze1 implements kyc {
    public final byte a;
    public final jvb b;

    public ze1(jvb jvbVar, byte b) {
        this.a = b;
        this.b = jvbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jvb jvbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                jvbVar.setPeriod(num.intValue());
                kyc kycVar = jvbVar.E1;
                if (kycVar != null) {
                    kycVar.a(num);
                    return;
                }
                return;
            default:
                kyc kycVar2 = jvbVar.F1;
                if (kycVar2 != null) {
                    kycVar2.a(num);
                    return;
                }
                return;
        }
    }
}
