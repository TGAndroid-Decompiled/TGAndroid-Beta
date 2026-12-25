package defpackage;
public final class zt4 implements Runnable {
    public final byte a;
    public final c7c b;

    public zt4(c7c c7cVar, byte b) {
        this.a = b;
        this.b = c7cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c7c c7cVar = this.b;
        switch (b) {
            case 0:
                v28.e().k(280, c7cVar, Boolean.TRUE, null, -1);
                return;
            default:
                c7cVar.r();
                return;
        }
    }
}
