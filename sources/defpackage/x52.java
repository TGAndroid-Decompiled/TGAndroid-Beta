package defpackage;

import android.location.Location;
public final class x52 implements mv2 {
    public final byte a;
    public final d62 b;

    public x52(d62 d62Var, byte b) {
        this.a = b;
        this.b = d62Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        d62 d62Var = this.b;
        switch (b) {
            case 0:
                d62Var.h0((i45) obj);
                return;
            default:
                d62Var.o0((Location) obj);
                return;
        }
    }
}
