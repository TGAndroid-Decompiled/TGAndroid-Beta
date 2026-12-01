package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import java.util.Map;
import org.telegram.ui.PhotoViewer;
public final class y18 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public x18 h;
    public boolean n;
    public final g87 r;

    public y18(Context context) {
        super(context);
        this.e = true;
        this.r = new g87(this, (byte) 6);
    }

    public final void a() {
        this.a = null;
        this.d = null;
        setBackground(null);
        HashMap hashMap = this.b;
        if (hashMap != null) {
            hashMap.clear();
        }
        removeAllViews();
    }

    public final void b(java.util.ArrayList r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y18.b(java.util.ArrayList, boolean, boolean, boolean):void");
    }

    public final void c() {
        this.f = false;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setVisibility(0);
        }
        setBackground(this.d);
    }

    public final void d() {
        x18 x18Var;
        long j;
        boolean z;
        if (this.b != null && (x18Var = this.h) != null) {
            PhotoViewer photoViewer = ((pe8) x18Var).a;
            Drawable[] drawableArr = PhotoViewer.e9;
            okc okcVar = photoViewer.G2;
            if (okcVar != null) {
                j = okcVar.S();
            } else {
                j = 0;
            }
            for (Map.Entry entry : this.b.entrySet()) {
                qjc qjcVar = (qjc) entry.getValue();
                if (qjcVar.a == 11) {
                    boolean z2 = true;
                    int i = 0;
                    if (!this.f && j >= qjcVar.V && j < qjcVar.W) {
                        z = true;
                    } else {
                        z = false;
                    }
                    View view = (View) entry.getKey();
                    if (view.getVisibility() != 0) {
                        z2 = false;
                    }
                    if (z2 != z) {
                        if (!z) {
                            i = 4;
                        }
                        view.setVisibility(i);
                    }
                    if (z && (view instanceof vv3)) {
                        ((vv3) view).A(j);
                    }
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!this.e) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    public Bitmap getBitmap() {
        return this.a;
    }

    public Bitmap getThumb() {
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float max = Math.max(measuredWidth / gl.M(120.0f), measuredHeight / gl.M(120.0f));
        Bitmap createBitmap = Bitmap.createBitmap((int) (measuredWidth / max), (int) (measuredHeight / max), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float f = 1.0f / max;
        canvas.scale(f, f);
        draw(canvas);
        return createBitmap;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        g87 g87Var = this.r;
        removeCallbacks(g87Var);
        if (this.n) {
            postOnAnimation(g87Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        removeCallbacks(this.r);
        super.onDetachedFromWindow();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int measuredHeight;
        if (this.b != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight2 = getMeasuredHeight();
            int childCount = getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = getChildAt(i8);
                qjc qjcVar = (qjc) this.b.get(childAt);
                if (qjcVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof vv3) {
                        if (qjcVar.A) {
                            i5 = ((int) (((qjcVar.f / 2.0f) + qjcVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((qjcVar.g / 2.0f) + qjcVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * qjcVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * qjcVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * qjcVar.c);
                        i6 = (int) (measuredHeight2 * qjcVar.d);
                    }
                    childAt.layout(i5, i6, measuredWidth2 + i5, measuredHeight3 + i6);
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        this.c = true;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (this.b != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                qjc qjcVar = (qjc) this.b.get(childAt);
                if (qjcVar != null) {
                    if (childAt instanceof vv3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(qjcVar.q, 1073741824), 0);
                        if (qjcVar.A) {
                            f = (qjcVar.f * getMeasuredWidth()) / qjcVar.q;
                        } else {
                            f = qjcVar.v * ((qjcVar.w * measuredWidth) / qjcVar.q);
                        }
                        childAt.setScaleX(f);
                        childAt.setScaleY(f);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * qjcVar.f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * qjcVar.g), 1073741824));
                    }
                }
            }
        }
        this.c = false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        BitmapDrawable bitmapDrawable = this.d;
        if (bitmapDrawable != null) {
            bitmapDrawable.setAlpha((int) (255.0f * f));
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null && childAt.getParent() == this) {
                childAt.setAlpha(f);
            }
        }
    }

    public void setBitmap(Bitmap bitmap) {
        this.a = bitmap;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
        this.d = bitmapDrawable;
        setBackground(bitmapDrawable);
    }

    public void setVideoPosition(x18 x18Var) {
        this.h = x18Var;
    }
}
