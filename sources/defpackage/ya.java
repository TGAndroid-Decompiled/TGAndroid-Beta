package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class ya extends xg2 {
    public final byte d;
    public final ViewGroup e;

    public ya(pu4 pu4Var, Context context, g63 g63Var) {
        super(24, g63Var, context);
        this.d = (byte) 2;
        this.e = pu4Var;
    }

    @Override
    public final void invalidate() {
        byte b = this.d;
        ViewGroup viewGroup = this.e;
        switch (b) {
            case 0:
                super.invalidate();
                ((bb) viewGroup).invalidate();
                return;
            case 1:
                super.invalidate();
                ((xf3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((pu4) viewGroup).invalidate();
                return;
        }
    }

    public ya(ViewGroup viewGroup, Context context, kqb kqbVar, byte b) {
        super(21, kqbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
