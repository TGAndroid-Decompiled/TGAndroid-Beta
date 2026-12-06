package defpackage;
public final class z6c implements Runnable {
    public final byte a;
    public final a7c b;

    public z6c(a7c a7cVar, byte b) {
        this.a = b;
        this.b = a7cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a7c a7cVar = this.b;
        switch (b) {
            case 0:
                a7cVar.F = null;
                if (a7cVar.G != -1) {
                    a7cVar.H.getNotificationCenter().j(a7cVar.G);
                    a7cVar.G = -1;
                    return;
                }
                return;
            default:
                a7cVar.F = null;
                if (a7cVar.G != -1) {
                    a7cVar.H.getNotificationCenter().j(a7cVar.G);
                    a7cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
