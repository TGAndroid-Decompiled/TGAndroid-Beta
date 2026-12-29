package defpackage;
public final class xp8 implements Runnable {
    public final byte a;
    public final wgf b;

    public xp8(wgf wgfVar, byte b) {
        this.a = b;
        this.b = wgfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wgf wgfVar = this.b;
        switch (b) {
            case 0:
                wgfVar.E0();
                return;
            case 1:
                wgfVar.p0();
                return;
            default:
                wgfVar.onFirstFrameRendered();
                return;
        }
    }
}
