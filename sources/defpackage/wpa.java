package defpackage;

import android.content.Context;
public final class wpa extends qd2 {
    public final byte Nd = 1;

    public wpa(Context context, int i) {
        super(context, i);
    }

    @Override
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Nd) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = ul.M(24.0f);
                } else {
                    i = ul.q.x;
                    M = ul.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override
    public final boolean isPressed() {
        byte b = this.Nd;
        return false;
    }

    public wpa(Context context, int i, boolean z, f27 f27Var, nvb nvbVar) {
        super(context, i, z, f27Var, nvbVar);
    }
}
