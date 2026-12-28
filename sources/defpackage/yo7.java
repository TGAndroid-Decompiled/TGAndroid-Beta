package defpackage;

import android.content.Context;
public final class yo7 extends zaa {
    public final byte n;

    public yo7(Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return nm.M(48.0f);
                }
                return nm.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return nm.M(48.0f);
                }
                return nm.M(54.0f);
        }
    }
}
