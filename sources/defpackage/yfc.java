package defpackage;
public final class yfc implements Runnable {
    public final byte a;
    public final fgc b;
    public final byte[] c;

    public yfc(fgc fgcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = fgcVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        fgc fgcVar = this.b;
        switch (b) {
            case 0:
                fgcVar.s0(bArr);
                return;
            default:
                fgcVar.B0();
                fgcVar.W = bArr;
                fgcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                fgc fgcVar2 = new fgc(9, fgcVar.V);
                fgcVar2.I = fgcVar.I;
                fgcVar2.H = fgcVar.H;
                fgcVar.presentFragment(fgcVar2, true);
                return;
        }
    }
}
