package defpackage;

import android.content.Context;
public final class xl7 extends r7a {
    public final byte n;

    public xl7(Context context, ysb ysbVar, byte b) {
        super(context, ysbVar);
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
