package defpackage;
public final class y45 implements ihc {
    public final byte a;
    public final ihc b;

    public y45(ihc ihcVar, byte b) {
        this.a = b;
        this.b = ihcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ihc ihcVar = this.b;
        switch (b) {
            case 0:
                ihcVar.a((r55) obj, (String) obj2);
                return;
            default:
                ihcVar.a((Long) obj, (Boolean) obj2);
                return;
        }
    }
}
