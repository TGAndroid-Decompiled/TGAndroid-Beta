package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class ya extends qh2 {
    public final byte d;
    public final ViewGroup e;

    public ya(vv4 vv4Var, Context context, d73 d73Var) {
        super(24, d73Var, context);
        this.d = (byte) 2;
        this.e = vv4Var;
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
                ((tg3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((vv4) viewGroup).invalidate();
                return;
        }
    }

    public ya(ViewGroup viewGroup, Context context, ysb ysbVar, byte b) {
        super(21, ysbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
