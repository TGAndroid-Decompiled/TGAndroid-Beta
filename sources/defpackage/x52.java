package defpackage;

import android.content.Context;
public final class x52 extends cjd {
    public final byte x;
    public final to9 y;

    public x52(i11 i11Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = i11Var;
    }

    @Override
    public final void a(int i, Object obj) {
        byte b = this.x;
        to9 to9Var = this.y;
        switch (b) {
            case 0:
                oy2 oy2Var = ((y52) ((i11) to9Var).f).R;
                if (oy2Var != null) {
                    oy2Var.accept(obj);
                    return;
                }
                return;
            case 1:
                ((bkd) to9Var).d.N0(this, obj, i);
                return;
            default:
                ((ckd) to9Var).I.presentFragment(new hbc(obj, null, true));
                return;
        }
    }

    @Override
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((bkd) this.y).d.O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    public x52(to9 to9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = to9Var;
    }
}
