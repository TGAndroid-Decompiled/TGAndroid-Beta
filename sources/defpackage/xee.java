package defpackage;

import android.content.Context;
import androidx.core.widget.NestedScrollView;
public final class xee extends NestedScrollView {
    public boolean c0;
    public final yee d0;

    public xee(yee yeeVar, Context context) {
        super(context);
        this.d0 = yeeVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d0.A0();
    }

    @Override
    public final void onMeasure(int r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xee.onMeasure(int, int):void");
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.d0.A0();
    }

    @Override
    public final void requestLayout() {
        if (this.c0) {
            return;
        }
        super.requestLayout();
    }
}
