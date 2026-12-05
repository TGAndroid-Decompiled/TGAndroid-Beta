package defpackage;
public final class xwa implements Runnable {
    public final byte a;
    public final ywa b;
    public final int c;

    public xwa(ywa ywaVar, int i, byte b) {
        this.a = b;
        this.b = ywaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ywa ywaVar = this.b;
        switch (b) {
            case 0:
                ywaVar.post(new xwa(ywaVar, i, (byte) 1));
                return;
            default:
                if (i == ywaVar.h) {
                    ywaVar.f = false;
                    ywaVar.d = true;
                    ywaVar.b();
                    return;
                }
                return;
        }
    }
}
