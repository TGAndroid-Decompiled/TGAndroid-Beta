package defpackage;

import android.app.Dialog;
import android.view.View;
public final class xg3 extends yse {
    public final byte a = 1;
    public final fr4 b;

    public xg3(yg3 yg3Var, xg3 xg3Var) {
        this.b = yg3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        fr4 fr4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((yg3) fr4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + fr4Var + " does not have a view");
        }
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((yg3) this.b).A0;
            default:
                return false;
        }
    }

    public xg3(fr4 fr4Var) {
        this.b = fr4Var;
    }
}
