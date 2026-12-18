package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class wx8 extends bf2 {
    public final byte qe;
    public final int re;
    public final int se;

    public wx8(Context context, int i, f6c f6cVar, int i2, int i3, byte b) {
        super(context, i, false, null, f6cVar);
        this.qe = b;
        this.re = i2;
        this.se = i3;
    }

    @Override
    public final void i1(Canvas canvas) {
        switch (this.qe) {
            case 0:
                this.Y4 = 0;
                this.Z4 = this.W4.size() - 1;
                super.i1(canvas);
                return;
            default:
                this.Y4 = 0;
                this.Z4 = this.W4.size() - 1;
                super.i1(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.qe) {
            case 0:
                setMeasuredDimension(this.re, this.se);
                return;
            default:
                setMeasuredDimension(this.re, this.se);
                return;
        }
    }

    @Override
    public final void setPressed(boolean z) {
        byte b = this.qe;
    }

    private final void p4(boolean z) {
    }

    private final void q4(boolean z) {
    }
}
