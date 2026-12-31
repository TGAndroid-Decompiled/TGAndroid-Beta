package defpackage;
public final class xsa implements Runnable {
    public final byte a;
    public final ysa b;
    public final int c;

    public xsa(ysa ysaVar, int i, byte b) {
        this.a = b;
        this.b = ysaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ysa ysaVar = this.b;
        switch (b) {
            case 0:
                ysaVar.post(new xsa(ysaVar, i, (byte) 1));
                return;
            default:
                if (i == ysaVar.h) {
                    ysaVar.f = false;
                    ysaVar.d = true;
                    ysaVar.b();
                    return;
                }
                return;
        }
    }
}
