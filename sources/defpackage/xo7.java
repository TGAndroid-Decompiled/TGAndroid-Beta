package defpackage;

import android.content.Context;
public final class xo7 extends vba {
    public final byte n;

    public xo7(Context context, ayb aybVar, byte b) {
        super(context, aybVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return bm.M(48.0f);
                }
                return bm.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return bm.M(48.0f);
                }
                return bm.M(54.0f);
        }
    }
}
