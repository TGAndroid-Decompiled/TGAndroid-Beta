package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class ya extends qh2 {
    public final byte d;
    public final ViewGroup e;

    public ya(uv4 uv4Var, Context context, d73 d73Var) {
        super(24, d73Var, context);
        this.d = (byte) 2;
        this.e = uv4Var;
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
                ((uv4) viewGroup).invalidate();
                return;
        }
    }

    public ya(ViewGroup viewGroup, Context context, vsb vsbVar, byte b) {
        super(21, vsbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
