package defpackage;

import android.content.Context;
public final class wa4 extends f8f {
    public final byte T;

    public wa4(ch9 ch9Var, Context context, int i, int i2, boolean z, nbf nbfVar, ule uleVar, byte b) {
        super(ch9Var, context, i, i2, z, nbfVar, uleVar);
        this.T = b;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(ci9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == yle.c5) {
                    return -15921907;
                }
                return yle.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
