package defpackage;

import org.telegram.messenger.Utilities;
public final class xh7 implements Runnable {
    public final byte a;
    public final gj7 b;
    public final ezc c;
    public final boolean d;

    public xh7(gj7 gj7Var, ezc ezcVar, boolean z, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = ezcVar;
        this.d = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.d.b(new xh7(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.f4(this.c, this.d);
                return;
        }
    }
}
