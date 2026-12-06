package defpackage;
public final class w0c implements Runnable {
    public final byte a;
    public final f1c b;

    public w0c(f1c f1cVar, byte b) {
        this.a = b;
        this.b = f1cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f1c f1cVar = this.b;
        switch (b) {
            case 0:
                f1cVar.b(false);
                return;
            case 1:
                f1cVar.c();
                return;
            default:
                f1cVar.b(false);
                return;
        }
    }
}
