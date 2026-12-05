package defpackage;
public final class wc1 implements fkc {
    public final byte a;
    public final rib b;

    public wc1(rib ribVar, byte b) {
        this.a = b;
        this.b = ribVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rib ribVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ribVar.setPeriod(num.intValue());
                fkc fkcVar = ribVar.B1;
                if (fkcVar != null) {
                    fkcVar.a(num);
                    return;
                }
                return;
            default:
                fkc fkcVar2 = ribVar.C1;
                if (fkcVar2 != null) {
                    fkcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
