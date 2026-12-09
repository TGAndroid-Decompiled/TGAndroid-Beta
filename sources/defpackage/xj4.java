package defpackage;

import android.content.Context;
public final class xj4 extends bo4 {
    public final byte V;
    public final Object W;

    public xj4(byte b, Context context, Object obj) {
        super(context, null);
        this.V = b;
        this.W = obj;
    }

    @Override
    public final int getColumnsCount() {
        byte b = this.V;
        Object obj = this.W;
        switch (b) {
            case 0:
                return ((kk4) obj).s;
            default:
                return ((ik4) obj).d.s;
        }
    }
}
