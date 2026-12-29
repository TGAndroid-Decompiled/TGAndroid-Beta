package defpackage;
public final class wnf implements Runnable {
    public final byte a;
    public final bof b;
    public final int c;

    public wnf(bof bofVar, int i, byte b) {
        this.a = b;
        this.b = bofVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        bof bofVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new wnf(bofVar, i, (byte) 2));
                return;
            case 1:
                nm.h3(new wnf(bofVar, i, (byte) 3));
                return;
            case 2:
                bofVar.c(i);
                return;
            default:
                bofVar.a(i);
                return;
        }
    }
}
