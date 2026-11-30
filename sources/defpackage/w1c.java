package defpackage;
public final class w1c implements Runnable {
    public final byte a;
    public final x1c b;

    public w1c(x1c x1cVar, byte b) {
        this.a = b;
        this.b = x1cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x1c x1cVar = this.b;
        switch (b) {
            case 0:
                x1cVar.F = null;
                if (x1cVar.G != -1) {
                    x1cVar.H.getNotificationCenter().j(x1cVar.G);
                    x1cVar.G = -1;
                    return;
                }
                return;
            default:
                x1cVar.F = null;
                if (x1cVar.G != -1) {
                    x1cVar.H.getNotificationCenter().j(x1cVar.G);
                    x1cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
