package defpackage;
public final class xcd implements Runnable {
    public final byte a;
    public final add b;

    public xcd(add addVar, byte b) {
        this.a = b;
        this.b = addVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        add addVar = this.b;
        switch (b) {
            case 0:
                addVar.i();
                return;
            default:
                Runnable runnable = addVar.g0;
                addVar.g0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
