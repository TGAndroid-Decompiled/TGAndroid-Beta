package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class wk4 extends FrameLayout implements fwb {
    public qua a;
    public ImageView b;
    public zo2 c;
    public int d;
    public int e;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.N6));
        hashSet.add(Integer.valueOf(nwb.k7));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        qua quaVar = this.a;
        int textHeight = ((i4 - i2) - quaVar.getTextHeight()) / 2;
        float f = 23.0f;
        if (kh6.a0) {
            int measuredWidth2 = getMeasuredWidth() - quaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = measuredWidth2 - bm.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = bm.M(f);
        }
        quaVar.layout(M, textHeight, quaVar.getMeasuredWidth() + M, quaVar.getMeasuredHeight() + textHeight);
        if (!kh6.a0) {
            measuredWidth = bm.M(20.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - bm.M(20.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = bm.a;
        this.a.measure(js8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
        setMeasuredDimension(size, bm.M(50.0f));
    }

    @Override
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof zo2) {
                    zo2 zo2Var = (zo2) imageView.getDrawable();
                    int x0 = nwb.x0(null, nwb.N6, false);
                    int x02 = nwb.x0(null, nwb.k7, false);
                    if (zo2Var != this.c || x0 != this.d || x02 != this.e) {
                        this.c = zo2Var;
                        this.d = x0;
                        this.e = x02;
                        Drawable drawable = zo2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = zo2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(x02, PorterDuff.Mode.MULTIPLY));
                        }
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }
}
