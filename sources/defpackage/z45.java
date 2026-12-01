package defpackage;
public final class z45 implements lhc {
    public final byte a;
    public final lhc b;

    public z45(lhc lhcVar, byte b) {
        this.a = b;
        this.b = lhcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        lhc lhcVar = this.b;
        switch (b) {
            case 0:
                lhcVar.a((s55) obj, (String) obj2);
                return;
            default:
                lhcVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
