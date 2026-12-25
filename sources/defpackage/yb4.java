package defpackage;

import android.content.Context;
public final class yb4 implements md9 {
    public final byte a;
    public final sp4 b;

    public yb4(sp4 sp4Var, byte b) {
        this.a = b;
        this.b = sp4Var;
    }

    @Override
    public final Object mo24get() {
        byte b = this.a;
        sp4 sp4Var = this.b;
        switch (b) {
            case 0:
                return new xb4((od9) sp4Var.b);
            default:
                return new fo6((Context) sp4Var.b);
        }
    }
}
