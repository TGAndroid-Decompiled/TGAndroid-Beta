package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class xq1 extends FrameLayout {
    public final byte a;
    public final wu1 b;

    public xq1(wu1 wu1Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
                    this.b.T5(true);
                }
                return super.dispatchKeyEvent(keyEvent);
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        int i5;
        switch (this.a) {
            case 2:
                wu1 wu1Var = this.b;
                if (view == wu1Var.n3) {
                    ImageView imageView = wu1Var.l3;
                    if (imageView != null && imageView.getVisibility() != 8) {
                        i5 = 66;
                    } else {
                        i5 = 18;
                    }
                    ImageView imageView2 = wu1Var.m3;
                    if (imageView2 != null && imageView2.getVisibility() != 8) {
                        i5 += 48;
                    }
                    ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin = pm.M(i5);
                }
                super.measureChildWithMargins(view, i, i2, i3, i4);
                return;
            default:
                super.measureChildWithMargins(view, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                int min = Math.min(View.MeasureSpec.getSize(i2), pm.M(300.0f));
                if (min == 0) {
                    min = pm.M(300.0f);
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 3:
                super.setTranslationY(f);
                this.b.q1.invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        switch (this.a) {
            case 1:
                super.setVisibility(i);
                nti ntiVar = this.b.Sd;
                boolean z2 = false;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (getMeasuredWidth() > 0) {
                    z2 = true;
                }
                ntiVar.s(2, z, z2);
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
