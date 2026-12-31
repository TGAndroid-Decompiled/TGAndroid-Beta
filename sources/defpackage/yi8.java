package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public class yi8 extends FrameLayout {
    public final byte a;

    public yi8(lh5 lh5Var, Activity activity, int i, String str, CharSequence charSequence) {
        super(activity);
        int i2;
        float f;
        float f2;
        float f3;
        int i3;
        float f4;
        int i4;
        int i5;
        this.a = (byte) 9;
        boolean z = rf6.a0;
        ImageView imageView = new ImageView(getContext());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        int i6 = ave.A6;
        bwe.x(this, mutate, i6, lh5Var.K0, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        if (z) {
            f = 0.0f;
            i2 = 5;
        } else {
            i2 = 3;
            f = 27.0f;
        }
        if (z) {
            f2 = 27.0f;
        } else {
            f2 = 0.0f;
        }
        addView(imageView, g2i.d(24, 24.0f, i2, f, 6.0f, f2, 0.0f));
        TextView textView = new TextView(getContext());
        textView.setText(str);
        of4.x(textView, i6, lh5Var.K0, 1, 14.0f);
        if (z) {
            i3 = 5;
            f3 = 27.0f;
        } else {
            f3 = 68.0f;
            i3 = 3;
        }
        if (z) {
            f4 = 68.0f;
        } else {
            f4 = 27.0f;
        }
        addView(textView, g2i.d(-2, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        aa6 aa6Var = new aa6(getContext(), null);
        aa6Var.setText(charSequence);
        aa6Var.setTextSize(1, 14.0f);
        bwe.X(aa6Var, ave.yj, lh5Var.K0);
        bwe.G(aa6Var, ave.Rc, lh5Var.K0);
        aa6Var.setLineSpacing(pm.M(2.0f), 1.0f);
        aa6Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        if (z) {
            i4 = 27;
            i5 = 5;
        } else {
            i4 = 68;
            i5 = 3;
        }
        addView(aa6Var, g2i.d(-2, -2.0f, i5, i4 - 4, 18.0f, (z ? 68 : 27) - 4, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 23:
                ave.c3.setBounds(0, 0, getMeasuredWidth(), ave.c3.getIntrinsicHeight());
                ave.c3.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 24:
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 2:
                return super.drawChild(canvas, view, j);
            case 15:
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 1:
            case 6:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 28:
                super.onAttachedToWindow();
                ((ViewGroup) getParent()).setClipChildren(false);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 3:
                int intrinsicHeight = ave.c3.getIntrinsicHeight();
                ave.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                ave.c3.draw(canvas);
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), ave.d2);
                return;
            case 13:
                canvas.drawLine(0.0f, pm.M(40.0f), getMeasuredWidth(), pm.M(40.0f), ave.h0);
                return;
            case 22:
                super.onDraw(canvas);
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, ave.h0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 18:
                getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 17:
                int childCount = getChildCount();
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < childCount; i7++) {
                    if (getChildAt(i7).getMeasuredWidth() + i5 > getMeasuredWidth()) {
                        i6 += getChildAt(i7).getMeasuredHeight();
                        i5 = 0;
                    }
                    getChildAt(i7).layout(i5, i6, getChildAt(i7).getMeasuredWidth() + i5, getChildAt(i7).getMeasuredHeight() + i6);
                    i5 += getChildAt(i7).getMeasuredWidth();
                }
                return;
            case 18:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 19:
                int childCount2 = getChildCount();
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < childCount2; i10++) {
                    if (getChildAt(i10).getVisibility() != 8) {
                        if (getChildAt(i10).getMeasuredWidth() + i8 > getMeasuredWidth()) {
                            i9 = dd8.v(8.0f, getChildAt(i10).getMeasuredHeight(), i9);
                            i8 = 0;
                        }
                        getChildAt(i10).layout(i8, i9, getChildAt(i10).getMeasuredWidth() + i8, getChildAt(i10).getMeasuredHeight() + i9);
                        i8 = dd8.v(16.0f, getChildAt(i10).getMeasuredWidth(), i8);
                    }
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4 = 0;
        switch (this.a) {
            case 5:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), pm.M(60.0f)), View.MeasureSpec.getMode(i2)));
                return;
            case 6:
            case 7:
            case 8:
            case 9:
            case 15:
            case 16:
            case 18:
            case 22:
            case 23:
            case 24:
            default:
                super.onMeasure(i, i2);
                return;
            case 10:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(36.0f) + View.MeasureSpec.getSize(i2), 1073741824));
                return;
            case 11:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(240.0f), 1073741824));
                return;
            case 12:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(300.0f), View.MeasureSpec.getSize(i) - pm.M(32.0f)), Integer.MIN_VALUE), i2);
                return;
            case 13:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f) + 1, 1073741824));
                return;
            case 14:
                super.onMeasure(i, i2);
                return;
            case 17:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
                int childCount = getChildCount();
                if (childCount > 0) {
                    i3 = getChildAt(0).getMeasuredHeight();
                } else {
                    i3 = 0;
                }
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < childCount; i7++) {
                    if (getChildAt(i7).getMeasuredWidth() + i5 > size) {
                        i6 += getChildAt(i7).getMeasuredHeight();
                        i5 = 0;
                    }
                    i5 += getChildAt(i7).getMeasuredWidth();
                }
                int measuredWidth = getMeasuredWidth();
                if (getChildCount() != 0) {
                    i4 = pm.M(16.0f) + i3 + i6;
                }
                setMeasuredDimension(measuredWidth, i4);
                return;
            case 19:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
                int childCount2 = getChildCount();
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                for (int i11 = 0; i11 < childCount2; i11++) {
                    if (getChildAt(i11).getVisibility() != 8) {
                        if (getChildAt(i11).getMeasuredWidth() + i9 > View.MeasureSpec.getSize(i)) {
                            i10 = dd8.v(8.0f, getChildAt(i11).getMeasuredHeight(), i10);
                            i9 = 0;
                        }
                        i9 = dd8.v(16.0f, getChildAt(i11).getMeasuredWidth(), i9);
                        i8 = getChildAt(i11).getMeasuredHeight() + i10;
                    }
                }
                setMeasuredDimension(getMeasuredWidth(), i8);
                return;
            case 20:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(60.0f), 1073741824));
                return;
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(60.0f), 1073741824));
                return;
            case 25:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
                return;
            case 26:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
                return;
            case 27:
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
                measureChildren(makeMeasureSpec, i2);
                int i12 = 0;
                while (i4 < getChildCount()) {
                    i12 = Math.max(i12, getChildAt(i4).getMeasuredHeight());
                    i4++;
                }
                super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i12, 1073741824));
                return;
            case 28:
                View view = (View) getParent();
                if (view != null) {
                    i4 = view.getPaddingRight() + view.getPaddingLeft();
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - i4, 1073741824), i2);
                return;
        }
    }

    public yi8(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public yi8(lh5 lh5Var, Context context, int i, String str, CharSequence charSequence) {
        super(context);
        float f;
        int i2;
        float f2;
        int i3;
        float f3;
        int i4;
        this.a = (byte) 8;
        boolean z = rf6.a0;
        ImageView imageView = new ImageView(getContext());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        int i5 = ave.A6;
        bwe.x(this, mutate, i5, lh5Var.K0, PorterDuff.Mode.SRC_IN);
        imageView.setImageDrawable(mutate);
        if (z) {
            f = 0.0f;
            i2 = 5;
        } else {
            f = 24.0f;
            i2 = 3;
        }
        addView(imageView, g2i.d(24, 24.0f, i2, f, 8.0f, z ? 24.0f : 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        textView.setText(str);
        of4.x(textView, i5, lh5Var.K0, 1, 15.0f);
        if (z) {
            f2 = 12.0f;
            i3 = 5;
        } else {
            f2 = 66.0f;
            i3 = 3;
        }
        addView(textView, g2i.d(-2, -2.0f, i3, f2, 0.0f, z ? 66.0f : 12.0f, 0.0f));
        aa6 aa6Var = new aa6(getContext(), null);
        aa6Var.setText(charSequence);
        aa6Var.setTextSize(1, 14.0f);
        bwe.X(aa6Var, ave.yj, lh5Var.K0);
        bwe.G(aa6Var, ave.k6, lh5Var.K0);
        aa6Var.setLineSpacing(pm.M(2.0f), 1.0f);
        aa6Var.setBreakStrategy(0);
        if (z) {
            f3 = 12.0f;
            i4 = 5;
        } else {
            f3 = 66.0f;
            i4 = 3;
        }
        addView(aa6Var, g2i.d(-2, -2.0f, i4, f3, 21.0f, z ? 66.0f : 12.0f, 0.0f));
    }

    public yi8(Context context) {
        super(context);
        this.a = (byte) 4;
        setPadding(pm.M(11.0f), pm.M(11.0f), pm.M(11.0f), pm.M(11.0f));
    }
}
