package defpackage;
public final class ysf implements Runnable {
    public final byte a;
    public final btf b;

    public ysf(btf btfVar, byte b) {
        this.a = b;
        this.b = btfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        btf btfVar = this.b;
        switch (b) {
            case 0:
                btfVar.i();
                return;
            default:
                Runnable runnable = btfVar.g0;
                btfVar.g0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
