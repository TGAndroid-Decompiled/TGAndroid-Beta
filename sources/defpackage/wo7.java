package defpackage;

import android.content.Context;
public final class wo7 extends uba {
    public final byte n;

    public wo7(Context context, yxb yxbVar, byte b) {
        super(context, yxbVar);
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
