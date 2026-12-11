package defpackage;

import android.content.Context;
public final class xn7 extends maa {
    public final byte n;

    public xn7(Context context, ewb ewbVar, byte b) {
        super(context, ewbVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return am.M(48.0f);
                }
                return am.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return am.M(48.0f);
                }
                return am.M(54.0f);
        }
    }
}
