package defpackage;
public final class z7b implements Runnable {
    public final byte a;
    public final p8b b;

    public z7b(p8b p8bVar, byte b) {
        this.a = b;
        this.b = p8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p8b p8bVar = this.b;
        switch (b) {
            case 0:
                p8bVar.J1 = true;
                p8bVar.z0(null);
                bm.g3(new z7b(p8bVar, (byte) 1), 240L);
                return;
            case 1:
                p8bVar.dismiss();
                return;
            default:
                e8b e8bVar = p8bVar.o1;
                e8bVar.G = false;
                e8bVar.invalidate();
                return;
        }
    }
}
