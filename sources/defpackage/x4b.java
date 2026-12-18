package defpackage;
public final class x4b implements Runnable {
    public final byte a;
    public final z4b b;

    public x4b(z4b z4bVar, byte b) {
        this.a = b;
        this.b = z4bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z4b z4bVar = this.b;
        switch (b) {
            case 0:
                z4bVar.X0 = false;
                if (!z4bVar.a1 && z4bVar.Y0) {
                    z4bVar.y(true);
                    return;
                }
                return;
            case 1:
                z4bVar.X0 = false;
                return;
            case 2:
                z4bVar.a1 = false;
                if (!z4bVar.X0 && z4bVar.Y0) {
                    z4bVar.y(true);
                    return;
                }
                return;
            default:
                z4bVar.a1 = false;
                return;
        }
    }
}
