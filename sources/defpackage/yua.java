package defpackage;
public final class yua implements qjf {
    public final byte a;
    public final zxa b;

    public yua(zxa zxaVar, byte b) {
        this.a = b;
        this.b = zxaVar;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                if (!zxaVar.L) {
                    return zxaVar.U0();
                }
                return null;
            default:
                return zxaVar.j();
        }
    }
}
