package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class za extends yg2 {
    public final byte d;
    public final ViewGroup e;

    public za(yu4 yu4Var, Context context, j63 j63Var) {
        super(24, j63Var, context);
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
                ((ag3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((yu4) viewGroup).invalidate();
                return;
        }
    }

    public za(ViewGroup viewGroup, Context context, trb trbVar, byte b) {
        super(21, trbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
