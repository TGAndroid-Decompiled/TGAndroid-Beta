package defpackage;

import android.content.Context;
public final class yz3 extends vb6 {
    public final byte q;
    public final Object r;

    public yz3(byte b, Context context, Object obj) {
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
                ((a04) obj).m3 = true;
                return;
            case 1:
                ((t54) obj).j0 = true;
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((v9a) obj).B1 = true;
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((a04) obj).m3 = false;
                return;
            case 1:
                ((t54) obj).j0 = false;
                return;
            case 2:
                ((m34) obj).R.j0 = false;
                return;
            case 3:
                ((k8a) obj).R.B1 = false;
                return;
            case 4:
                ((v9a) obj).B1 = false;
                return;
            default:
                ((k8a) obj).R.B1 = false;
                return;
        }
    }
}
