package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class za extends di2 {
    public final byte d;
    public final ViewGroup e;

    public za(yw4 yw4Var, Context context, w73 w73Var) {
        super(24, w73Var, context);
        this.d = (byte) 2;
        this.e = yw4Var;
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
                ((mh3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((yw4) viewGroup).invalidate();
                return;
        }
    }

    public za(ViewGroup viewGroup, Context context, hvb hvbVar, byte b) {
        super(21, hvbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
