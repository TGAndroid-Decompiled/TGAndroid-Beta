package defpackage;

import android.content.Context;
public final class y32 extends f6d {
    public final byte x;
    public final fg9 y;

    public y32(uz0 uz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = uz0Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        fg9 fg9Var = this.y;
        switch (b) {
            case 0:
                fw2 fw2Var = ((z32) ((uz0) fg9Var).f).O;
                if (fw2Var != null) {
                    fw2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((f7d) fg9Var).d.G0(this, obj, i);
                return;
            default:
                ((g7d) fg9Var).F.presentFragment(new a1c(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((f7d) this.y).d.H0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public y32(fg9 fg9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = fg9Var;
    }
}
