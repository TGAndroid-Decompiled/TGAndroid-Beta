package defpackage;

import android.content.Context;
public final class wl7 extends o7a {
    public final byte n;

    public wl7(Context context, vsb vsbVar, byte b) {
        super(context, vsbVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return gl.M(48.0f);
                }
                return gl.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return gl.M(48.0f);
                }
                return gl.M(54.0f);
        }
    }
}
