package defpackage;
public final class y45 implements ohc {
    public final byte a;
    public final ohc b;

    public y45(ohc ohcVar, byte b) {
        this.a = b;
        this.b = ohcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ohc ohcVar = this.b;
        switch (b) {
            case 0:
                ohcVar.a((r55) obj, (String) obj2);
                return;
            default:
                ohcVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
