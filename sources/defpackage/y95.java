package defpackage;
public final class y95 implements nbf {
    public final byte a;
    public final nbf b;

    public y95(nbf nbfVar, byte b) {
        this.a = b;
        this.b = nbfVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        nbf nbfVar = this.b;
        switch (b) {
            case 0:
                nbfVar.a((pa5) obj, (String) obj2);
                return;
            default:
                nbfVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
