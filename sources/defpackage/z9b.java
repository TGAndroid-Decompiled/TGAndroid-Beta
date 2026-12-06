package defpackage;
public final class z9b implements Runnable {
    public final byte a;
    public final aab b;

    public z9b(aab aabVar, byte b) {
        this.a = b;
        this.b = aabVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aab aabVar = this.b;
        switch (b) {
            case 0:
                aabVar.b();
                return;
            default:
                aabVar.b();
                return;
        }
    }
}
