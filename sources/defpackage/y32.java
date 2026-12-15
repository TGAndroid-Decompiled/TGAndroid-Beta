package defpackage;

import android.content.Context;
public final class y32 extends d6d {
    public final byte x;
    public final dg9 y;

    public y32(uz0 uz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = uz0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        dg9 dg9Var = this.y;
        switch (b) {
            case 0:
                fw2 fw2Var = ((z32) ((uz0) dg9Var).f).O;
                if (fw2Var != null) {
                    fw2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((d7d) dg9Var).d.G0(this, obj, i);
                return;
            default:
                ((e7d) dg9Var).F.presentFragment(new y0c(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((d7d) this.y).d.H0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public y32(dg9 dg9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = dg9Var;
    }
}
