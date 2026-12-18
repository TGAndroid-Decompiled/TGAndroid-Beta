package defpackage;
public final class yy0 implements Runnable {
    public final byte a;
    public final i3b b;

    public yy0(i3b i3bVar, byte b) {
        this.a = b;
        this.b = i3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i3b i3bVar = this.b;
        switch (b) {
            case 0:
                i3bVar.a(true);
                return;
            case 1:
                i3bVar.a(true);
                return;
            case 2:
                i3bVar.a(true);
                return;
            case 3:
                if (!i3bVar.L && i3bVar.c0) {
                    i3bVar.c();
                    return;
                }
                return;
            default:
                i3bVar.a(true);
                return;
        }
    }
}
