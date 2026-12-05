package defpackage;

import android.content.Context;
public final class ym7 extends o9a {
    public final byte n;

    public ym7(Context context, hvb hvbVar, byte b) {
        super(context, hvbVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return pl.M(48.0f);
                }
                return pl.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return pl.M(48.0f);
                }
                return pl.M(54.0f);
        }
    }
}
