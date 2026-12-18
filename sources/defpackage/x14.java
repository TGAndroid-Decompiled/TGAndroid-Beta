package defpackage;

import android.content.Context;
public final class x14 extends wg6 {
    public final byte q;
    public final Object r;

    public x14(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((z14) obj).n3 = true;
                return;
            case 1:
                ((i84) obj).j0 = true;
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((iia) obj).B1 = true;
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((z14) obj).n3 = false;
                return;
            case 1:
                ((i84) obj).j0 = false;
                return;
            case 2:
                ((k64) obj).Q.j0 = false;
                return;
            case 3:
                ((wga) obj).R.B1 = false;
                return;
            case 4:
                ((iia) obj).B1 = false;
                return;
            default:
                ((wga) obj).R.B1 = false;
                return;
        }
    }
}
