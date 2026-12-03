package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class za extends ei2 {
    public final byte d;
    public final ViewGroup e;

    public za(pw4 pw4Var, Context context, x73 x73Var) {
        super(24, x73Var, context);
        this.d = (byte) 2;
        this.e = pw4Var;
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
                ((nh3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((pw4) viewGroup).invalidate();
                return;
        }
    }

    public za(ViewGroup viewGroup, Context context, stb stbVar, byte b) {
        super(21, stbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
