package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class za extends vh2 {
    public final byte d;
    public final ViewGroup e;

    public za(yu4 yu4Var, Context context, f73 f73Var) {
        super(24, f73Var, context);
        this.d = (byte) 2;
        this.e = yu4Var;
    }

    @Override
    public final void invalidate() {
        byte b = this.d;
        ViewGroup viewGroup = this.e;
        switch (b) {
            case 0:
                super.invalidate();
                ((cb) viewGroup).invalidate();
                return;
            case 1:
                super.invalidate();
                ((xg3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((yu4) viewGroup).invalidate();
                return;
        }
    }

    public za(ViewGroup viewGroup, Context context, wqb wqbVar, byte b) {
        super(21, wqbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
