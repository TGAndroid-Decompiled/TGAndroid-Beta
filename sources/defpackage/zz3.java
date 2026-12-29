package defpackage;

import android.content.Context;
public final class zz3 extends zb6 {
    public final byte q;
    public final Object r;

    public zz3(byte b, Context context, Object obj) {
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
                ((b04) obj).m3 = true;
                return;
            case 1:
                ((u54) obj).j0 = true;
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((qba) obj).B1 = true;
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((b04) obj).m3 = false;
                return;
            case 1:
                ((u54) obj).j0 = false;
                return;
            case 2:
                ((n34) obj).R.j0 = false;
                return;
            case 3:
                ((faa) obj).R.B1 = false;
                return;
            case 4:
                ((qba) obj).B1 = false;
                return;
            default:
                ((faa) obj).R.B1 = false;
                return;
        }
    }
}
