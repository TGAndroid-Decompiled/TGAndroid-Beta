package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class zp8 extends td2 {
    public final byte Yd;
    public final int Zd;
    public final int ae;

    public zp8(Context context, int i, ewb ewbVar, int i2, int i3, byte b) {
        super(context, i, false, null, ewbVar);
        this.Yd = b;
        this.Zd = i2;
        this.ae = i3;
    }

    @Override
    public final void k1(Canvas canvas) {
        switch (this.Yd) {
            case 0:
                this.U4 = 0;
                this.V4 = this.S4.size() - 1;
                super.k1(canvas);
                return;
            default:
                this.U4 = 0;
                this.V4 = this.S4.size() - 1;
                super.k1(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.Yd) {
            case 0:
                setMeasuredDimension(this.Zd, this.ae);
                return;
            default:
                setMeasuredDimension(this.Zd, this.ae);
                return;
        }
    }

    @Override
    public final void setPressed(boolean z) {
        byte b = this.Yd;
    }

    private final void j4(boolean z) {
    }

    private final void k4(boolean z) {
    }
}
