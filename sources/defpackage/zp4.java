package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class zp4 extends FrameLayout implements hrd {
    public i5b a;
    public ImageView b;
    public kr2 c;
    public int d;
    public int e;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.H6));
        hashSet.add(Integer.valueOf(ord.e7));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        i5b i5bVar = this.a;
        int textHeight = ((i4 - i2) - i5bVar.getTextHeight()) / 2;
        float f = 23.0f;
        if (qo6.a0) {
            int measuredWidth2 = getMeasuredWidth() - i5bVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = measuredWidth2 - an.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = an.M(f);
        }
        i5bVar.layout(M, textHeight, i5bVar.getMeasuredWidth() + M, i5bVar.getMeasuredHeight() + textHeight);
        if (!qo6.a0) {
            measuredWidth = an.M(20.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - an.M(20.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = an.a;
        this.a.measure(g19.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
        setMeasuredDimension(size, an.M(50.0f));
    }

    @Override
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof kr2) {
                    kr2 kr2Var = (kr2) imageView.getDrawable();
                    int v0 = ord.v0(null, ord.H6, false);
                    int v02 = ord.v0(null, ord.e7, false);
                    if (kr2Var != this.c || v0 != this.d || v02 != this.e) {
                        this.c = kr2Var;
                        this.d = v0;
                        this.e = v02;
                        Drawable drawable = kr2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = kr2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                        }
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }
}
