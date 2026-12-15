package defpackage;
public final class zfb implements Runnable {
    public final byte a;
    public final bgb b;

    public zfb(bgb bgbVar, byte b) {
        this.a = b;
        this.b = bgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bgb bgbVar = this.b;
        switch (b) {
            case 0:
                bgbVar.e();
                return;
            default:
                bgbVar.b();
                return;
        }
    }
}
