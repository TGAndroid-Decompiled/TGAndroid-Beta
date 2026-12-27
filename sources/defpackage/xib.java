package defpackage;
public final class xib implements Runnable {
    public final byte a;
    public final njb b;

    public xib(njb njbVar, byte b) {
        this.a = b;
        this.b = njbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        njb njbVar = this.b;
        switch (b) {
            case 0:
                njbVar.M1 = true;
                njbVar.A0(null);
                an.i3(new xib(njbVar, (byte) 1), 240L);
                return;
            case 1:
                njbVar.dismiss();
                return;
            default:
                cjb cjbVar = njbVar.r1;
                cjbVar.J = false;
                cjbVar.invalidate();
                return;
        }
    }
}
