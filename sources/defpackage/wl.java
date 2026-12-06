package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class wl extends FrameLayout {
    public boolean a;
    public int b;
    public ao c;
    public ao d;

    public ao getSubtitleTextView() {
        return this.d;
    }

    public ao getTitle() {
        return this.c;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ao aoVar = this.d;
        ao aoVar2 = this.c;
        int E = er8.E(42.0f, a.getCurrentActionBarHeight(), 2);
        if (this.a) {
            i5 = ul.m;
        } else {
            i5 = 0;
        }
        int i6 = E + i5;
        int i7 = this.b;
        if (aoVar.getVisibility() != 8) {
            aoVar2.layout(i7, (ul.M(1.0f) + i6) - aoVar2.getPaddingTop(), aoVar2.getMeasuredWidth() + i7, aoVar2.getPaddingBottom() + ((ul.M(1.3f) + (aoVar2.getTextHeight() + i6)) - aoVar2.getPaddingTop()));
        } else {
            aoVar2.layout(i7, (ul.M(11.0f) + i6) - aoVar2.getPaddingTop(), aoVar2.getMeasuredWidth() + i7, aoVar2.getPaddingBottom() + ((ul.M(11.0f) + (aoVar2.getTextHeight() + i6)) - aoVar2.getPaddingTop()));
        }
        aoVar.layout(i7, ul.M(20.0f) + i6, aoVar.getMeasuredWidth() + i7, ul.M(24.0f) + aoVar.getTextHeight() + i6);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        ao aoVar = this.c;
        int paddingRight = aoVar.getPaddingRight() + size;
        int M = paddingRight - ul.M(16.0f);
        aoVar.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(aoVar.getPaddingRight() + ul.M(32.0f), Integer.MIN_VALUE));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), Integer.MIN_VALUE));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}
