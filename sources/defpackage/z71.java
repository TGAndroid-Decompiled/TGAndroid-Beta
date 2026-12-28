package defpackage;

import org.telegram.messenger.Utilities;
public final class z71 implements Runnable {
    public final byte a;
    public final s81 b;
    public final p c;
    public final h81 d;

    public z71(s81 s81Var, p pVar, h81 h81Var, byte b) {
        this.a = b;
        this.b = s81Var;
        this.c = pVar;
        this.d = h81Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new z71(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.o0(this.c, this.d);
                return;
        }
    }
}
