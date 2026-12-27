package defpackage;
public final class w8b implements Runnable {
    public final byte a;
    public final x8b b;
    public final int c;

    public w8b(x8b x8bVar, int i, byte b) {
        this.a = b;
        this.b = x8bVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        x8b x8bVar = this.b;
        switch (b) {
            case 0:
                x8bVar.post(new w8b(x8bVar, i, (byte) 1));
                return;
            default:
                if (i == x8bVar.h) {
                    x8bVar.f = false;
                    x8bVar.d = true;
                    x8bVar.b();
                    return;
                }
                return;
        }
    }
}
