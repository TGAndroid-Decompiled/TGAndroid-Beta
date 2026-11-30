package defpackage;
public final class zx7 implements Runnable {
    public final byte a;
    public final ndb b;

    public zx7(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                py7 py7Var = ndbVar.Y1;
                if (py7Var != null) {
                    py7Var.J0();
                    return;
                }
                return;
            default:
                ndbVar.o2.q1.setVisibility(8);
                return;
        }
    }
}
