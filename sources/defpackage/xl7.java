package defpackage;

import android.content.Context;
public final class xl7 extends t6a {
    public final byte n;

    public xl7(Context context, wue wueVar, byte b) {
        super(context, wueVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return pm.M(48.0f);
                }
                return pm.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return pm.M(48.0f);
                }
                return pm.M(54.0f);
        }
    }
}
