package defpackage;

import android.location.Location;
public final class z72 implements my2 {
    public final byte a;
    public final f82 b;

    public z72(f82 f82Var, byte b) {
        this.a = b;
        this.b = f82Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        f82 f82Var = this.b;
        switch (b) {
            case 0:
                f82Var.h0((pc5) obj);
                return;
            default:
                f82Var.o0((Location) obj);
                return;
        }
    }
}
