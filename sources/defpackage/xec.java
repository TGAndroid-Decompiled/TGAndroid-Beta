package defpackage;
public final class xec implements Runnable {
    public final byte a;
    public final efc b;
    public final byte[] c;

    public xec(efc efcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = efcVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        efc efcVar = this.b;
        switch (b) {
            case 0:
                efcVar.s0(bArr);
                return;
            default:
                efcVar.B0();
                efcVar.W = bArr;
                efcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                efc efcVar2 = new efc(9, efcVar.V);
                efcVar2.I = efcVar.I;
                efcVar2.H = efcVar.H;
                efcVar.presentFragment(efcVar2, true);
                return;
        }
    }
}
