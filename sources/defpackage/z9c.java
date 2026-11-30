package defpackage;
public final class z9c implements Runnable {
    public final byte a;
    public final gac b;
    public final byte[] c;

    public z9c(gac gacVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = gacVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        gac gacVar = this.b;
        switch (b) {
            case 0:
                gacVar.q0(bArr);
                return;
            default:
                gacVar.A0();
                gacVar.W = bArr;
                gacVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                gac gacVar2 = new gac(9, gacVar.V);
                gacVar2.I = gacVar.I;
                gacVar2.H = gacVar.H;
                gacVar.presentFragment(gacVar2, true);
                return;
        }
    }
}
