package defpackage;
public final class zo1 implements Runnable {
    public final byte a;
    public final ica b;

    public zo1(ica icaVar, byte b) {
        this.a = b;
        this.b = icaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ica icaVar = this.b;
        switch (b) {
            case 0:
                if (!icaVar.Q) {
                    icaVar.Q = true;
                    icaVar.a(new zo1(icaVar, (byte) 2), false);
                    icaVar.s.invalidate();
                    return;
                }
                return;
            case 1:
                icaVar.dismiss();
                return;
            case 2:
                icaVar.getClass();
                an.h3(new zo1(icaVar, (byte) 4));
                return;
            case 3:
                an.h3(new zo1(icaVar, (byte) 5));
                return;
            case 4:
                icaVar.c();
                return;
            default:
                icaVar.b();
                return;
        }
    }
}
