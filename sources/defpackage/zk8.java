package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class zk8 extends iva {
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public ArrayList d0;
    public final PhotoViewer e0;

    public zk8(PhotoViewer photoViewer, Activity activity, Activity activity2) {
        super(activity, activity2);
        this.e0 = photoViewer;
        Paint paint = new Paint();
        this.a0 = paint;
        setWillNotDraw(false);
        paint.setColor(855638016);
        setLayerType(2, null);
    }

    @Override
    public final void K() {
        float f;
        super.K();
        PhotoViewer photoViewer = this.e0;
        if (photoViewer.s1) {
            gj8 gj8Var = photoViewer.X0[0];
            if (getKeyboardHeight() <= bm.M(20.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            gj8Var.e(2, f, true);
        }
    }

    public final void R() {
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.d0;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d0 = arrayList;
            }
            arrayList.clear();
            PhotoViewer photoViewer = this.e0;
            if (photoViewer.t4 == 1 || photoViewer.n6 == 1) {
                int measuredHeight = getMeasuredHeight();
                int measuredWidth = getMeasuredWidth();
                this.d0.add(new Rect(0, js8.E(200.0f, measuredHeight, 2), bm.M(100.0f), (bm.M(200.0f) + measuredHeight) / 2));
                this.d0.add(new Rect(measuredWidth - bm.M(100.0f), js8.E(200.0f, measuredHeight, 2), measuredWidth, (bm.M(200.0f) + measuredHeight) / 2));
            }
            setSystemGestureExclusionRects(this.d0);
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        PhotoViewer photoViewer = this.e0;
        photoViewer.R.m(photoViewer.h0.getContext()).draw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        PhotoViewer photoViewer = this.e0;
        avb m = photoViewer.R.m(getContext());
        bvb bvbVar = m.r;
        if (motionEvent.getAction() == 0) {
            m.h = motionEvent.getX();
            m.n = motionEvent.getY();
            bvbVar.e = bvbVar.w();
        } else if (bvbVar.e && Math.abs(motionEvent.getX() - m.h) < bm.e && Math.abs(motionEvent.getY() - m.n) < bm.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1)) {
            motionEvent.getX();
            motionEvent.getY();
            if (!bvbVar.i && bvbVar.e) {
                bvbVar.e(false);
            }
        }
        if (photoViewer.R.w()) {
            photoViewer.R.m(getContext()).onTouchEvent(motionEvent);
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        PhotoViewer photoViewer = this.e0;
        lk8 lk8Var = photoViewer.g0;
        if (lk8Var != null && lk8Var.y) {
            int measuredHeight = ((int) ((photoViewer.Z5 - 1.0f) * lk8Var.getWebView().getMeasuredHeight())) / 2;
            knc kncVar = photoViewer.A1;
            if (kncVar != null && kncVar.j) {
                kncVar.setBounds(photoViewer.g0.getLeft(), (photoViewer.g0.getWebView().getTop() - measuredHeight) + ((int) (photoViewer.X5 / photoViewer.Z5)), photoViewer.g0.getRight(), photoViewer.g0.getWebView().getBottom() + measuredHeight + ((int) (photoViewer.X5 / photoViewer.Z5)));
                photoViewer.A1.draw(canvas);
            }
            z6a z6aVar = photoViewer.B1;
            if (z6aVar != null && z6aVar.a()) {
                photoViewer.B1.setBounds(photoViewer.g0.getLeft(), (int) ((photoViewer.G.getAlpha() * bm.M(90.0f)) + bm.m), photoViewer.g0.getRight(), photoViewer.g0.getWebView().getBottom() + measuredHeight + ((int) (photoViewer.X5 / photoViewer.Z5)));
                photoViewer.B1.draw(canvas);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        PhotoViewer photoViewer = this.e0;
        if (view != photoViewer.R.m(photoViewer.h0.getContext()) && view != photoViewer.r5 && view != photoViewer.y4 && view != photoViewer.z4 && view != photoViewer.Y0) {
            FrameLayout frameLayout = photoViewer.Y7;
            if (view == frameLayout && frameLayout.getTranslationY() > 0.0f && photoViewer.Q0.getTranslationY() == 0.0f) {
                canvas.save();
                canvas.clipRect(photoViewer.Y7.getX(), photoViewer.Y7.getY(), photoViewer.Y7.getX() + photoViewer.Y7.getMeasuredWidth(), photoViewer.Y7.getBottom());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            try {
                if (view != photoViewer.z2 && view != photoViewer.x4) {
                    if (super.drawChild(canvas, view, j)) {
                        return true;
                    }
                    return false;
                }
                return false;
            } catch (Throwable unused) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int getBottomPadding() {
        return this.e0.Q0.getHeight();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new ez(this, (byte) 15));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        f30 f30Var;
        Canvas canvas2;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.e0;
        photoViewer.Z0(canvas);
        if (bm.m != 0 && (f30Var = photoViewer.G) != null) {
            Paint paint = this.a0;
            paint.setAlpha((int) (f30Var.getAlpha() * 255.0f * 0.498f));
            if (getPaddingRight() > 0) {
                canvas2 = canvas;
                canvas2.drawRect(getMeasuredWidth() - getPaddingRight(), 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
            } else {
                canvas2 = canvas;
            }
            if (getPaddingLeft() > 0) {
                canvas2.drawRect(0.0f, 0.0f, getPaddingLeft(), getMeasuredHeight(), paint);
            }
            if (getPaddingBottom() > 0) {
                float alpha = (1.0f - photoViewer.G.getAlpha()) * bm.O(24.0f);
                canvas2.drawRect(0.0f, (getMeasuredHeight() - getPaddingBottom()) + alpha, getMeasuredWidth(), getMeasuredHeight() + alpha, paint);
            }
        }
    }

    @Override
    public final void onLayout(boolean r22, int r23, int r24, int r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int q;
        int o;
        View view;
        int i7;
        zk8 zk8Var = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (zk8Var.getLayoutParams().height > 0) {
            size2 = zk8Var.getLayoutParams().height;
        }
        int i8 = size2;
        zk8Var.setMeasuredDimension(size, i8);
        PhotoViewer photoViewer = zk8Var.e0;
        boolean z = true;
        if (!photoViewer.s1) {
            zk8Var.b0 = true;
            if (photoViewer.j2) {
                Point point = bm.q;
                if (point.x > point.y) {
                    i7 = 5;
                } else {
                    i7 = 10;
                }
                photoViewer.R1.getCurrentView().setMaxLines(i7);
                photoViewer.R1.getNextView().setMaxLines(i7);
            } else {
                photoViewer.R1.getCurrentView().setMaxLines(Integer.MAX_VALUE);
                photoViewer.R1.getNextView().setMaxLines(Integer.MAX_VALUE);
            }
            zk8Var.b0 = false;
        }
        if (photoViewer.j0.getVisibility() != 8) {
            i3 = bm.M(48.0f);
        } else {
            i3 = 0;
        }
        jj5 jj5Var = photoViewer.m1;
        if (jj5Var != null && jj5Var.getVisibility() != 8) {
            ((ViewGroup.MarginLayoutParams) photoViewer.m1.getLayoutParams()).bottomMargin = i3;
            i4 = i;
            zk8Var.measureChildWithMargins(photoViewer.m1, i4, 0, i2, 0);
            int measuredHeight = photoViewer.m1.getMeasuredHeight();
            zk8Var.b0 = true;
            if (!bm.R1() && i8 < size) {
                if (photoViewer.m1.getVisibility() != 4) {
                    photoViewer.m1.setVisibility(4);
                }
            } else if (photoViewer.m1.getVisibility() != 0) {
                photoViewer.m1.setVisibility(0);
            }
            zk8Var.b0 = false;
            i5 = measuredHeight;
        } else {
            i4 = i;
            i5 = 0;
        }
        jl8 jl8Var = photoViewer.i3;
        if (jl8Var != null) {
            jl8Var.e = size;
            jl8Var.f = i8;
        }
        int paddingLeft = size - (zk8Var.getPaddingLeft() + zk8Var.getPaddingRight());
        int paddingBottom = i8 - zk8Var.getPaddingBottom();
        int childCount = zk8Var.getChildCount();
        int i9 = 0;
        while (i9 < childCount) {
            View childAt = zk8Var.getChildAt(i9);
            if (childAt.getVisibility() != 8 && childAt != photoViewer.m1) {
                ak8 ak8Var = photoViewer.z2;
                if (childAt == ak8Var) {
                    childAt.measure(i4, View.MeasureSpec.makeMeasureSpec(zk8Var.getMeasuredHeight(), 1073741824));
                } else if (childAt == photoViewer.x4) {
                    if (ak8Var != null && ak8Var.getVisibility() == 0) {
                        if (photoViewer.E2) {
                            view = photoViewer.D2;
                        } else {
                            view = photoViewer.C2;
                        }
                        q = view.getMeasuredWidth();
                        o = view.getMeasuredHeight();
                    } else {
                        q = photoViewer.B4.q();
                        o = photoViewer.B4.o();
                    }
                    if (q == 0 || o == 0) {
                        q = paddingLeft;
                        o = paddingBottom;
                    }
                    photoViewer.x4.measure(View.MeasureSpec.makeMeasureSpec(q, 1073741824), View.MeasureSpec.makeMeasureSpec(o, 1073741824));
                } else if (!photoViewer.V1.f.n(childAt) && !photoViewer.W1.f.n(childAt)) {
                    if (childAt == photoViewer.U1) {
                        if (photoViewer.n2) {
                            if (zk8Var.c0) {
                                i6 = i3 + i5;
                                int currentActionBarHeight = (paddingBottom - (a.getCurrentActionBarHeight() + bm.m)) - i6;
                                ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i6;
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight, 1073741824));
                            }
                            i6 = i3;
                            int currentActionBarHeight2 = (paddingBottom - (a.getCurrentActionBarHeight() + bm.m)) - i6;
                            ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i6;
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight2, 1073741824));
                        } else if (photoViewer.m1.c() && (bm.R1() || paddingBottom > paddingLeft)) {
                            i6 = i3 + i5;
                            zk8Var.c0 = z;
                            int currentActionBarHeight22 = (paddingBottom - (a.getCurrentActionBarHeight() + bm.m)) - i6;
                            ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i6;
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight22, 1073741824));
                        } else {
                            zk8Var.c0 = false;
                            i6 = i3;
                            int currentActionBarHeight222 = (paddingBottom - (a.getCurrentActionBarHeight() + bm.m)) - i6;
                            ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i6;
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight222, 1073741824));
                        }
                    } else if (childAt != photoViewer.Z1 && childAt != photoViewer.R0) {
                        if (childAt == photoViewer.W1.N) {
                            childAt.measure(i4, View.MeasureSpec.makeMeasureSpec(paddingBottom - (a.getCurrentActionBarHeight() + bm.m), 1073741824));
                        } else {
                            zk8Var.measureChildWithMargins(childAt, i4, 0, i2, 0);
                        }
                    } else {
                        childAt.measure(i4, View.MeasureSpec.makeMeasureSpec(paddingBottom - (a.getCurrentActionBarHeight() + bm.m), 1073741824));
                    }
                } else if (photoViewer.s) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
                } else if (bm.E) {
                    if (bm.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(320.0f), paddingBottom - bm.m), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom - bm.m, 1073741824));
                    }
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height + bm.n, 1073741824));
                }
            }
            i9++;
            z = true;
            zk8Var = this;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.b0) {
            return;
        }
        super.requestLayout();
    }
}
