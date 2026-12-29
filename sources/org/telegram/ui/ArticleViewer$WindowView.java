package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Property;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public class ArticleViewer$WindowView extends FrameLayout implements rle {
    public int H;
    public int I;
    public int J;
    public boolean K;
    public final l L;
    public final Paint a;
    public int b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public VelocityTracker s;
    public float w;
    public float x;
    public int y;

    public ArticleViewer$WindowView(l lVar, Activity activity) {
        super(activity);
        this.L = lVar;
        this.a = new Paint();
        this.x = 1.0f;
    }

    public final boolean a(MotionEvent motionEvent) {
        View view;
        float x;
        boolean z;
        boolean z2;
        k kVar;
        l lVar = this.L;
        ay ayVar = lVar.O;
        if (lVar.z0 == null && !lVar.Y0 && lVar.T.getVisibility() != 0 && !lVar.T0.w()) {
            if (motionEvent != null && motionEvent.getAction() == 0 && !this.d && !this.c) {
                this.b = motionEvent.getPointerId(0);
                this.c = true;
                this.n = (int) motionEvent.getX();
                this.r = (int) motionEvent.getY();
                VelocityTracker velocityTracker = this.s;
                if (velocityTracker != null) {
                    velocityTracker.clear();
                }
            } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.b) {
                if (this.s == null) {
                    this.s = VelocityTracker.obtain();
                }
                int max = Math.max(0, (int) (motionEvent.getX() - this.n));
                int abs = Math.abs(((int) motionEvent.getY()) - this.r);
                this.s.addMovement(motionEvent);
                k kVar2 = lVar.y0[0];
                if (kVar2 != null && kVar2.e() && (!lVar.y0[0].e.b(true) || lVar.y0[0].e.c)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                this.K = z2;
                if ((ayVar == null || !ayVar.L) && this.c && !this.d && max >= nm.d1(true, 0.4f) && Math.abs(max) / 3 > abs && this.K) {
                    b(motionEvent);
                } else if (this.d) {
                    lVar.d = null;
                    lVar.f = null;
                    if (this.e && (kVar = lVar.y0[0]) != null) {
                        kVar.setTranslationX(max);
                    } else if (ayVar != null) {
                        ayVar.M = max / getWidth();
                        ayVar.c.invalidate();
                        ayVar.u();
                        ayVar.r();
                    } else {
                        a aVar = lVar.k0;
                        float f = max;
                        aVar.setTranslationX(f);
                        setInnerTranslationX(f);
                    }
                }
            } else if (motionEvent != null && motionEvent.getPointerId(0) == this.b && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6)) {
                VelocityTracker velocityTracker2 = this.s;
                if (velocityTracker2 == null) {
                    velocityTracker2 = VelocityTracker.obtain();
                    this.s = velocityTracker2;
                }
                velocityTracker2.computeCurrentVelocity(1000);
                float xVelocity = this.s.getXVelocity();
                float yVelocity = this.s.getYVelocity();
                if ((ayVar == null || !ayVar.L) && !this.d && xVelocity >= 3500.0f && xVelocity > Math.abs(yVelocity)) {
                    b(motionEvent);
                }
                if (this.d) {
                    boolean z3 = this.e;
                    if (z3) {
                        view = lVar.y0[0];
                    } else {
                        view = lVar.k0;
                    }
                    if (!z3 && ayVar != null) {
                        x = ayVar.M * ayVar.c.getWidth();
                    } else {
                        x = view.getX();
                    }
                    if ((x < view.getMeasuredWidth() * 0.3f && (xVelocity < 2500.0f || xVelocity < yVelocity)) || !this.K) {
                        z = true;
                    } else {
                        z = false;
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    Property property = View.TRANSLATION_X;
                    if (!z) {
                        x = view.getMeasuredWidth() - x;
                        if (this.e) {
                            animatorSet.playTogether(ObjectAnimator.ofFloat(lVar.y0[0], property, view.getMeasuredWidth()));
                        } else if (ayVar != null) {
                            animatorSet.playTogether(ayVar.l(1.0f));
                        } else {
                            animatorSet.playTogether(ObjectAnimator.ofFloat(lVar.k0, property, view.getMeasuredWidth()), ObjectAnimator.ofFloat(this, l.i1, view.getMeasuredWidth()));
                        }
                    } else if (this.e) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(lVar.y0[0], property, 0.0f));
                    } else if (ayVar != null) {
                        animatorSet.playTogether(ayVar.l(0.0f));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(lVar.k0, property, 0.0f), ObjectAnimator.ofFloat(this, l.i1, 0.0f));
                    }
                    animatorSet.setDuration(Math.max((int) ((420.0f / view.getMeasuredWidth()) * x), 250));
                    animatorSet.setInterpolator(i63.h);
                    animatorSet.addListener(new c(this, z));
                    animatorSet.start();
                    lVar.Y0 = true;
                } else {
                    this.c = false;
                    this.d = false;
                    this.e = false;
                }
                VelocityTracker velocityTracker3 = this.s;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.s = null;
                }
            } else if (motionEvent == null) {
                this.c = false;
                this.d = false;
                this.e = false;
                VelocityTracker velocityTracker4 = this.s;
                if (velocityTracker4 != null) {
                    velocityTracker4.recycle();
                    this.s = null;
                }
                yje yjeVar = lVar.T0;
                if (yjeVar != null && !yjeVar.w()) {
                    lVar.T0.e(false);
                }
            }
            if (this.d && this.K) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.yl));
        hashSet.add(Integer.valueOf(yle.X5));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.E6));
        hashSet.add(Integer.valueOf(yle.e6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.G6));
        hashSet.add(Integer.valueOf(yle.Fd));
    }

    public final void b(MotionEvent motionEvent) {
        fv fvVar;
        int color;
        this.c = false;
        this.d = true;
        this.n = (int) motionEvent.getX();
        l lVar = this.L;
        ArrayList arrayList = lVar.h0;
        if (arrayList.size() > 1 && ((fvVar = lVar.l0) == null || (!fvVar.a0 && !fvVar.d0))) {
            this.e = true;
            this.h = lVar.N0;
            lVar.y0[1].setVisibility(0);
            lVar.y0[1].setAlpha(1.0f);
            lVar.y0[1].setTranslationX(0.0f);
            k kVar = lVar.y0[0];
            if (lVar.O == null) {
                color = 0;
            } else {
                color = lVar.p0.getColor();
            }
            kVar.setBackgroundColor(color);
            lVar.c0(-1, arrayList.get(arrayList.size() - 2), true);
            if (lVar.k0.indexOfChild(lVar.y0[0]) < lVar.k0.indexOfChild(lVar.y0[1])) {
                int indexOfChild = lVar.k0.indexOfChild(lVar.y0[0]);
                lVar.k0.removeView(lVar.y0[1]);
                lVar.k0.addView(lVar.y0[1], indexOfChild);
            }
        } else {
            this.e = false;
        }
        lVar.h();
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        ArticleViewer$WindowView articleViewer$WindowView;
        Activity activity;
        DisplayCutout displayCutout;
        List<Rect> boundingRects;
        l lVar = this.L;
        if (lVar.O != null) {
            return super.dispatchApplyWindowInsets(windowInsets);
        }
        WindowInsets windowInsets2 = lVar.X;
        lVar.X = windowInsets;
        if ((windowInsets2 == null || !windowInsets2.toString().equals(windowInsets.toString())) && (articleViewer$WindowView = lVar.j0) != null) {
            articleViewer$WindowView.requestLayout();
        }
        if (Build.VERSION.SDK_INT >= 28 && (activity = lVar.P) != null && (displayCutout = activity.getWindow().getDecorView().getRootWindowInsets().getDisplayCutout()) != null && (boundingRects = displayCutout.getBoundingRects()) != null && !boundingRects.isEmpty()) {
            boolean z = false;
            if (boundingRects.get(0).height() != 0) {
                z = true;
            }
            lVar.Y = z;
        }
        return super.dispatchApplyWindowInsets(windowInsets);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        l lVar = this.L;
        if (lVar.X == null && this.H != 0 && this.J != 0) {
            Paint paint = this.a;
            paint.setAlpha((int) (lVar.j0.getAlpha() * 255.0f));
            int i2 = this.y;
            if (i2 == 0 && (i = this.I) == 0) {
                canvas.drawRect(i2, i, i2 + this.H, i + this.J, paint);
            } else {
                canvas.drawRect(i2 - getTranslationX(), this.I, (this.y + this.H) - getTranslationX(), this.I + this.J, paint);
            }
        }
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            l lVar = this.L;
            boolean isFocused = lVar.l0.c0.isFocused();
            fv fvVar = lVar.l0;
            if (isFocused) {
                fvVar.c0.clearFocus();
                nm.x1(lVar.l0.c0);
                return true;
            } else if (fvVar.f0.isFocused()) {
                lVar.l0.f0.clearFocus();
                nm.x1(lVar.l0.f0);
                return true;
            } else if (lVar.s0) {
                nm.x1(this);
                return true;
            } else {
                k kVar = lVar.y0[0];
                if (kVar != null && kVar.e() && lVar.y0[0].getWebView() != null && lVar.y0[0].getWebView().canGoBack()) {
                    lVar.y0[0].getWebView().goBack();
                    return true;
                }
                lVar.l(true, false);
                return true;
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k kVar;
        ArrayList arrayList;
        l lVar = this.L;
        if (lVar.V0.n) {
            motionEvent.offsetLocation(-lVar.k0.getX(), -lVar.k0.getY());
            return lVar.V0.h(motionEvent);
        }
        jke m = lVar.T0.m(getContext());
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(-lVar.k0.getX(), -lVar.k0.getY());
        if (!lVar.T0.w() || !lVar.T0.m(getContext()).onTouchEvent(obtain)) {
            if (m.b(motionEvent)) {
                k[] kVarArr = lVar.y0;
                if (kVarArr != null && (kVar = kVarArr[0]) != null && kVar.e() && (arrayList = lVar.h0) != null && arrayList.size() <= 1) {
                    motionEvent.setAction(1);
                } else {
                    motionEvent.setAction(3);
                }
            }
            if (motionEvent.getAction() == 0 && lVar.T0.w() && (motionEvent.getY() < lVar.k0.getTop() || motionEvent.getY() > lVar.k0.getBottom())) {
                if (lVar.T0.m(getContext()).onTouchEvent(obtain)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            } else {
                return super.dispatchTouchEvent(motionEvent);
            }
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int measuredWidth = getMeasuredWidth();
        int i = (int) this.w;
        int save = canvas.save();
        canvas.clipRect(i, 0, measuredWidth, getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        if (i != 0) {
            l lVar = this.L;
            if (view == lVar.k0) {
                float f = measuredWidth - i;
                float min = Math.min(0.8f, f / measuredWidth);
                if (min < 0.0f) {
                    min = 0.0f;
                }
                lVar.r0.setColor(((int) (min * 153.0f)) << 24);
                canvas.drawRect(0.0f, 0.0f, i, getHeight(), lVar.r0);
                float max = Math.max(0.0f, Math.min(f / nm.M(20.0f), 1.0f));
                Drawable drawable = lVar.q0;
                drawable.setBounds(i - drawable.getIntrinsicWidth(), view.getTop(), i, view.getBottom());
                lVar.q0.setAlpha((int) (max * 255.0f));
                lVar.q0.draw(canvas);
            }
        }
        return drawChild;
    }

    @Override
    public float getAlpha() {
        return this.x;
    }

    public float getInnerTranslationX() {
        return this.w;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.L.a0 = true;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l lVar = this.L;
        lVar.a0 = false;
        VideoPlayerHolderBase videoPlayerHolderBase = lVar.x;
        if (videoPlayerHolderBase != null) {
            videoPlayerHolderBase.release(null);
            lVar.x = null;
        }
        lVar.y = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int measuredHeight;
        float f;
        int systemWindowInsetRight;
        l lVar = this.L;
        Paint paint = lVar.B0;
        if (lVar.O == null) {
            int measuredWidth = getMeasuredWidth();
            float f2 = measuredWidth;
            float measuredHeight2 = getMeasuredHeight();
            canvas.drawRect(this.w, 0.0f, f2, measuredHeight2, lVar.p0);
            WindowInsets windowInsets = lVar.X;
            if (windowInsets != null) {
                canvas.drawRect(this.w, 0.0f, f2, windowInsets.getSystemWindowInsetTop(), paint);
                if (lVar.Y) {
                    int systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
                    if (systemWindowInsetLeft != 0) {
                        canvas.drawRect(0.0f, 0.0f, systemWindowInsetLeft, measuredHeight2, paint);
                    }
                    if (windowInsets.getSystemWindowInsetRight() != 0) {
                        f = f2;
                        canvas.drawRect(measuredWidth - systemWindowInsetRight, 0.0f, f, measuredHeight2, paint);
                        canvas.drawRect(0.0f, measuredHeight - windowInsets.getStableInsetBottom(), f, measuredHeight2, lVar.C0);
                    }
                }
                f = f2;
                canvas.drawRect(0.0f, measuredHeight - windowInsets.getStableInsetBottom(), f, measuredHeight2, lVar.C0);
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!a(motionEvent) && !super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        l lVar = this.L;
        int i7 = 0;
        if (lVar.S0 != i6) {
            int i8 = 0;
            while (true) {
                k[] kVarArr = lVar.y0;
                if (i8 >= kVarArr.length) {
                    break;
                }
                for (Map.Entry entry : kVarArr[i8].c.n.entrySet()) {
                    entry.setValue(-1);
                }
                i8++;
            }
            lVar.S0 = i6;
        }
        WindowInsets windowInsets = lVar.X;
        if (windowInsets != null) {
            int systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
            if (windowInsets.getSystemWindowInsetRight() != 0) {
                this.y = i6 - this.H;
                this.I = 0;
            } else if (windowInsets.getSystemWindowInsetLeft() != 0) {
                this.y = 0;
                this.I = 0;
            } else {
                this.y = 0;
                this.I = (i4 - i2) - this.J;
            }
            i5 = windowInsets.getSystemWindowInsetTop();
            i7 = systemWindowInsetLeft;
        } else {
            i5 = 0;
        }
        a aVar = lVar.k0;
        aVar.layout(i7, i5, aVar.getMeasuredWidth() + i7, lVar.k0.getMeasuredHeight() + i5);
        FrameLayout frameLayout = lVar.T;
        frameLayout.layout(i7, i5, frameLayout.getMeasuredWidth() + i7, lVar.T.getMeasuredHeight() + i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        l lVar = this.L;
        if (lVar.X != null) {
            setMeasuredDimension(size, size2);
            WindowInsets windowInsets = lVar.X;
            if (nm.y) {
                int i3 = nm.q.y;
                if (size2 > i3) {
                    size2 = i3;
                }
                size2 += nm.m;
            }
            int systemWindowInsetBottom = size2 - windowInsets.getSystemWindowInsetBottom();
            size -= windowInsets.getSystemWindowInsetLeft() + windowInsets.getSystemWindowInsetRight();
            if (windowInsets.getSystemWindowInsetRight() != 0) {
                this.H = windowInsets.getSystemWindowInsetRight();
                this.J = systemWindowInsetBottom;
            } else if (windowInsets.getSystemWindowInsetLeft() != 0) {
                this.H = windowInsets.getSystemWindowInsetLeft();
                this.J = systemWindowInsetBottom;
            } else {
                this.H = size;
                this.J = windowInsets.getStableInsetBottom();
            }
            size2 = systemWindowInsetBottom - windowInsets.getSystemWindowInsetTop();
        } else {
            setMeasuredDimension(size, size2);
        }
        if (lVar.O == null) {
            if (size2 < nm.q.y - nm.M(100.0f)) {
                z = true;
            } else {
                z = false;
            }
            lVar.s0 = z;
        }
        lVar.k0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        lVar.T.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!a(motionEvent) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        a(null);
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override
    public void setAlpha(float f) {
        boolean z;
        l lVar = this.L;
        int i = (int) (255.0f * f);
        lVar.p0.setAlpha(i);
        lVar.B0.setAlpha(i);
        this.x = f;
        d96 d96Var = lVar.Z0;
        if (d96Var != null) {
            if (lVar.Z && f == 1.0f && this.w == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            d96Var.b(z);
        }
        invalidate();
    }

    public void setInnerTranslationX(float f) {
        boolean z;
        this.w = f;
        l lVar = this.L;
        d96 d96Var = lVar.Z0;
        if (d96Var != null) {
            if (lVar.Z && this.x == 1.0f && f == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            d96Var.b(z);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        qx qxVar;
        iz0 iz0Var;
        hz0 hz0Var;
        Paint paint;
        int v0;
        int i;
        int i2;
        k kVar;
        k kVar2;
        k[] kVarArr;
        int i3;
        lx lxVar;
        boolean z;
        HashSet hashSet = l.g1;
        l lVar = this.L;
        ay ayVar = lVar.O;
        try {
            int v02 = yle.v0(null, yle.yl, false);
            k[] kVarArr2 = lVar.y0;
            if (kVarArr2 != null) {
                int i4 = 0;
                while (true) {
                    kVarArr = lVar.y0;
                    if (i4 >= kVarArr.length) {
                        break;
                    }
                    k kVar3 = kVarArr[i4];
                    if (kVar3 != null && (i3 = kVar3.H) != v02) {
                        if (kVar3.x == i3) {
                            kVar3.x = v02;
                        }
                        if (kVar3.y == i3) {
                            kVar3.y = v02;
                        }
                        kVar3.H = v02;
                        if (kVar3.n && (lxVar = kVar3.r) != null) {
                            if (nm.B(v02) <= 0.721f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            lxVar.b(z, false);
                        }
                    }
                    i4++;
                }
                kVarArr2 = kVarArr;
            }
            fv fvVar = lVar.l0;
            if (fvVar != null) {
                if (kVarArr2 != null && (kVar2 = kVarArr2[0]) != null && apa.q0) {
                    i = kVar2.getBackgroundColor();
                } else {
                    i = v02;
                }
                fvVar.setMenuColors(i);
                fv fvVar2 = lVar.l0;
                k[] kVarArr3 = lVar.y0;
                if (kVarArr3 != null && (kVar = kVarArr3[0]) != null && apa.q0) {
                    i2 = kVar.getActionBarColor();
                } else {
                    i2 = v02;
                }
                fvVar2.d(i2, false);
            }
            Paint paint2 = lVar.p0;
            if (paint2 != null) {
                paint2.setColor(v02);
            }
            if (lVar.D0 && (paint = lVar.C0) != null) {
                if (ayVar == null) {
                    v0 = yle.v0(null, yle.U6, true);
                } else {
                    v0 = yle.v0(null, yle.U6, false);
                }
                paint.setColor(v0);
            }
            if (ayVar != null && (iz0Var = ayVar.e) != null && (hz0Var = iz0Var.b) != null) {
                nm.r3(hz0Var, ayVar.f());
            }
            if (lVar.p0 != null && l.v1 != null) {
                l.e0(lVar);
            }
            if (lVar.y0 != null) {
                int i5 = 0;
                while (true) {
                    k[] kVarArr4 = lVar.y0;
                    if (i5 >= kVarArr4.length) {
                        break;
                    }
                    k kVar4 = kVarArr4[i5];
                    if (kVar4 != null && (qxVar = kVar4.b) != null) {
                        for (int i6 = 0; i6 < qxVar.getChildCount(); i6++) {
                            View childAt = qxVar.getChildAt(i6);
                            if ((childAt instanceof dx) && ((dx) childAt).e != null) {
                                ((dx) childAt).e.invalidate();
                            }
                            childAt.invalidate();
                        }
                    }
                    i5++;
                }
            }
            ArticleViewer$WindowView articleViewer$WindowView = lVar.j0;
            if (articleViewer$WindowView != null) {
                articleViewer$WindowView.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
