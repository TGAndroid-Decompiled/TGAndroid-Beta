package defpackage;

import android.content.Context;
public final class xk7 extends o6a {
    public final byte n;

    public xk7(Context context, trb trbVar, byte b) {
        super(context, trbVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return hl.M(48.0f);
                }
                return hl.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return hl.M(48.0f);
                }
                return hl.M(54.0f);
        }
    }
}
