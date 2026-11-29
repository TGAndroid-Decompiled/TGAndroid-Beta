package defpackage;
public final class xc1 implements rfc {
    public final byte a;
    public final ieb b;

    public xc1(ieb iebVar, byte b) {
        this.a = b;
        this.b = iebVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ieb iebVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                iebVar.setPeriod(num.intValue());
                rfc rfcVar = iebVar.B1;
                if (rfcVar != null) {
                    rfcVar.a(num);
                    return;
                }
                return;
            default:
                rfc rfcVar2 = iebVar.C1;
                if (rfcVar2 != null) {
                    rfcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
