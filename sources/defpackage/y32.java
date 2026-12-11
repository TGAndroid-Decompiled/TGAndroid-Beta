package defpackage;

import android.content.Context;
public final class y32 extends y3d {
    public final byte x;
    public final xe9 y;

    public y32(uz0 uz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = uz0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        xe9 xe9Var = this.y;
        switch (b) {
            case 0:
                tv2 tv2Var = ((z32) ((uz0) xe9Var).f).O;
                if (tv2Var != null) {
                    tv2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((y4d) xe9Var).d.G0(this, obj, i);
                return;
            default:
                ((z4d) xe9Var).F.presentFragment(new zyb(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((y4d) this.y).d.H0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public y32(xe9 xe9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = xe9Var;
    }
}
