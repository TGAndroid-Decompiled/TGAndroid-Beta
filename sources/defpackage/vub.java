package defpackage;
public final class vub implements Runnable {
    public final byte a;
    public final yub b;
    public final xub c;

    public vub(yub yubVar, xub xubVar, byte b) {
        this.a = b;
        this.b = yubVar;
        this.c = xubVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xub xubVar = this.c;
        yub yubVar = this.b;
        switch (b) {
            case 0:
                yubVar.a(xubVar);
                return;
            case 1:
                yubVar.a(xubVar);
                return;
            default:
                yubVar.a(xubVar);
                return;
        }
    }
}
