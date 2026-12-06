package defpackage;

import android.content.Context;
public final class y32 extends n3d {
    public final byte x;
    public final be9 y;

    public y32(pz0 pz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = pz0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        be9 be9Var = this.y;
        switch (b) {
            case 0:
                pv2 pv2Var = ((z32) ((pz0) be9Var).f).O;
                if (pv2Var != null) {
                    pv2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((m4d) be9Var).d.F0(this, obj, i);
                return;
            default:
                ((o4d) be9Var).F.presentFragment(new jyb(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((m4d) this.y).d.G0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public y32(be9 be9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = be9Var;
    }
}
