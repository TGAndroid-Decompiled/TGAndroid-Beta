package defpackage;

import android.content.Context;
public final class y32 extends r5d {
    public final byte x;
    public final zf9 y;

    public y32(uz0 uz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = uz0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        zf9 zf9Var = this.y;
        switch (b) {
            case 0:
                fw2 fw2Var = ((z32) ((uz0) zf9Var).f).O;
                if (fw2Var != null) {
                    fw2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((r6d) zf9Var).d.G0(this, obj, i);
                return;
            default:
                ((s6d) zf9Var).F.presentFragment(new p0c(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((r6d) this.y).d.H0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public y32(zf9 zf9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = zf9Var;
    }
}
