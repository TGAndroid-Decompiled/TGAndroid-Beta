package defpackage;

import org.telegram.messenger.Utilities;
public final class xe7 implements Runnable {
    public final byte a;
    public final gg7 b;
    public final g8d c;
    public final boolean d;

    public xe7(gg7 gg7Var, g8d g8dVar, boolean z, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = g8dVar;
        this.d = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.d.b(new xe7(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.d4(this.c, this.d);
                return;
        }
    }
}
