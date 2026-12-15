package defpackage;
public final class ws7 implements Runnable {
    public final byte a;
    public final mt7 b;
    public final nt7 c;

    public ws7(mt7 mt7Var, nt7 nt7Var, byte b) {
        this.a = b;
        this.b = mt7Var;
        this.c = nt7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nt7 nt7Var = this.c;
        mt7 mt7Var = this.b;
        switch (b) {
            case 0:
                mt7Var.z0(nt7Var.g);
                return;
            case 1:
                mt7Var.z0(nt7Var.h);
                return;
            case 2:
                mt7Var.z0(nt7Var.d);
                return;
            default:
                mt7Var.getClass();
                if (!nt7Var.j) {
                    nt7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        ht7 ht7Var = mt7Var.b[i].g;
                        if (ht7Var != null) {
                            ht7Var.h3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
