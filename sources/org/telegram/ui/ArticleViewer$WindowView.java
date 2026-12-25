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
public class ArticleViewer$WindowView extends FrameLayout implements w6c {
    public int H;
    public int I;
    public int J;
    public boolean K;
    public final o L;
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

    public ArticleViewer$WindowView(o oVar, Activity activity) {
        super(activity);
        this.L = oVar;
        this.a = new Paint();
        this.x = 1.0f;
    }

    public final boolean a(MotionEvent motionEvent) {
        View view;
        float x;
        boolean z;
        boolean z2;
        m mVar;
        o oVar = this.L;
        sy syVar = oVar.O;
        if (oVar.z0 == null && !oVar.Y0 && oVar.T.getVisibility() != 0 && !oVar.T0.w()) {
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
                m mVar2 = oVar.y0[0];
                if (mVar2 != null && mVar2.e() && (!oVar.y0[0].e.b(true) || oVar.y0[0].e.c)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                this.K = z2;
                if ((syVar == null || !syVar.L) && this.c && !this.d && max >= cn.d1(true, 0.4f) && Math.abs(max) / 3 > abs && this.K) {
                    b(motionEvent);
                } else if (this.d) {
                    oVar.d = null;
                    oVar.f = null;
                    if (this.e && (mVar = oVar.y0[0]) != null) {
                        mVar.setTranslationX(max);
                    } else if (syVar != null) {
                        syVar.M = max / getWidth();
                        syVar.c.invalidate();
                        syVar.u();
                        syVar.r();
                    } else {
                        a aVar = oVar.k0;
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
                if ((syVar == null || !syVar.L) && !this.d && xVelocity >= 3500.0f && xVelocity > Math.abs(yVelocity)) {
                    b(motionEvent);
                }
                if (this.d) {
                    boolean z3 = this.e;
                    if (z3) {
                        view = oVar.y0[0];
                    } else {
                        view = oVar.k0;
                    }
                    if (!z3 && syVar != null) {
                        x = syVar.M * syVar.c.getWidth();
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
                            animatorSet.playTogether(ObjectAnimator.ofFloat(oVar.y0[0], property, view.getMeasuredWidth()));
                        } else if (syVar != null) {
                            animatorSet.playTogether(syVar.l(1.0f));
                        } else {
                            animatorSet.playTogether(ObjectAnimator.ofFloat(oVar.k0, property, view.getMeasuredWidth()), ObjectAnimator.ofFloat(this, o.i1, view.getMeasuredWidth()));
                        }
                    } else if (this.e) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(oVar.y0[0], property, 0.0f));
                    } else if (syVar != null) {
                        animatorSet.playTogether(syVar.l(0.0f));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(oVar.k0, property, 0.0f), ObjectAnimator.ofFloat(this, o.i1, 0.0f));
                    }
                    animatorSet.setDuration(Math.max((int) ((420.0f / view.getMeasuredWidth()) * x), 250));
                    animatorSet.setInterpolator(k93.h);
                    animatorSet.addListener(new n(this, z));
                    animatorSet.start();
                    oVar.Y0 = true;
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
                f5c f5cVar = oVar.T0;
                if (f5cVar != null && !f5cVar.w()) {
                    oVar.T0.e(false);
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
        hashSet.add(Integer.valueOf(d7c.yl));
        hashSet.add(Integer.valueOf(d7c.X5));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.D6));
        hashSet.add(Integer.valueOf(d7c.E6));
        hashSet.add(Integer.valueOf(d7c.e6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.G6));
        hashSet.add(Integer.valueOf(d7c.Fd));
    }

    public final void b(MotionEvent motionEvent) {
        vv vvVar;
        int color;
        this.c = false;
        this.d = true;
        this.n = (int) motionEvent.getX();
        o oVar = this.L;
        ArrayList arrayList = oVar.h0;
        if (arrayList.size() > 1 && ((vvVar = oVar.l0) == null || (!vvVar.a0 && !vvVar.d0))) {
            this.e = true;
            this.h = oVar.N0;
            oVar.y0[1].setVisibility(0);
            oVar.y0[1].setAlpha(1.0f);
            oVar.y0[1].setTranslationX(0.0f);
            m mVar = oVar.y0[0];
            if (oVar.O == null) {
                color = 0;
            } else {
                color = oVar.p0.getColor();
            }
            mVar.setBackgroundColor(color);
            oVar.c0(-1, arrayList.get(arrayList.size() - 2), true);
            if (oVar.k0.indexOfChild(oVar.y0[0]) < oVar.k0.indexOfChild(oVar.y0[1])) {
                int indexOfChild = oVar.k0.indexOfChild(oVar.y0[0]);
                oVar.k0.removeView(oVar.y0[1]);
                oVar.k0.addView(oVar.y0[1], indexOfChild);
            }
        } else {
            this.e = false;
        }
        oVar.h();
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        ArticleViewer$WindowView articleViewer$WindowView;
        Activity activity;
        DisplayCutout displayCutout;
        List<Rect> boundingRects;
        o oVar = this.L;
        if (oVar.O != null) {
            return super.dispatchApplyWindowInsets(windowInsets);
        }
        WindowInsets windowInsets2 = oVar.X;
        oVar.X = windowInsets;
        if ((windowInsets2 == null || !windowInsets2.toString().equals(windowInsets.toString())) && (articleViewer$WindowView = oVar.j0) != null) {
            articleViewer$WindowView.requestLayout();
        }
        if (Build.VERSION.SDK_INT >= 28 && (activity = oVar.P) != null && (displayCutout = activity.getWindow().getDecorView().getRootWindowInsets().getDisplayCutout()) != null && (boundingRects = displayCutout.getBoundingRects()) != null && !boundingRects.isEmpty()) {
            boolean z = false;
            if (boundingRects.get(0).height() != 0) {
                z = true;
            }
            oVar.Y = z;
        }
        return super.dispatchApplyWindowInsets(windowInsets);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        o oVar = this.L;
        if (oVar.X == null && this.H != 0 && this.J != 0) {
            Paint paint = this.a;
            paint.setAlpha((int) (oVar.j0.getAlpha() * 255.0f));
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
            o oVar = this.L;
            boolean isFocused = oVar.l0.c0.isFocused();
            vv vvVar = oVar.l0;
            if (isFocused) {
                vvVar.c0.clearFocus();
                cn.x1(oVar.l0.c0);
                return true;
            } else if (vvVar.f0.isFocused()) {
                oVar.l0.f0.clearFocus();
                cn.x1(oVar.l0.f0);
                return true;
            } else if (oVar.s0) {
                cn.x1(this);
                return true;
            } else {
                m mVar = oVar.y0[0];
                if (mVar != null && mVar.e() && oVar.y0[0].getWebView() != null && oVar.y0[0].getWebView().canGoBack()) {
                    oVar.y0[0].getWebView().goBack();
                    return true;
                }
                oVar.l(true, false);
                return true;
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        m mVar;
        ArrayList arrayList;
        o oVar = this.L;
        if (oVar.V0.n) {
            motionEvent.offsetLocation(-oVar.k0.getX(), -oVar.k0.getY());
            return oVar.V0.h(motionEvent);
        }
        q5c m = oVar.T0.m(getContext());
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(-oVar.k0.getX(), -oVar.k0.getY());
        if (!oVar.T0.w() || !oVar.T0.m(getContext()).onTouchEvent(obtain)) {
            if (m.b(motionEvent)) {
                m[] mVarArr = oVar.y0;
                if (mVarArr != null && (mVar = mVarArr[0]) != null && mVar.e() && (arrayList = oVar.h0) != null && arrayList.size() <= 1) {
                    motionEvent.setAction(1);
                } else {
                    motionEvent.setAction(3);
                }
            }
            if (motionEvent.getAction() == 0 && oVar.T0.w() && (motionEvent.getY() < oVar.k0.getTop() || motionEvent.getY() > oVar.k0.getBottom())) {
                if (oVar.T0.m(getContext()).onTouchEvent(obtain)) {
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
            o oVar = this.L;
            if (view == oVar.k0) {
                float f = measuredWidth - i;
                float min = Math.min(0.8f, f / measuredWidth);
                if (min < 0.0f) {
                    min = 0.0f;
                }
                oVar.r0.setColor(((int) (min * 153.0f)) << 24);
                canvas.drawRect(0.0f, 0.0f, i, getHeight(), oVar.r0);
                float max = Math.max(0.0f, Math.min(f / cn.M(20.0f), 1.0f));
                Drawable drawable = oVar.q0;
                drawable.setBounds(i - drawable.getIntrinsicWidth(), view.getTop(), i, view.getBottom());
                oVar.q0.setAlpha((int) (max * 255.0f));
                oVar.q0.draw(canvas);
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
        o oVar = this.L;
        oVar.a0 = false;
        VideoPlayerHolderBase videoPlayerHolderBase = oVar.x;
        if (videoPlayerHolderBase != null) {
            videoPlayerHolderBase.release(null);
            oVar.x = null;
        }
        oVar.y = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int measuredHeight;
        float f;
        int systemWindowInsetRight;
        o oVar = this.L;
        Paint paint = oVar.B0;
        if (oVar.O == null) {
            int measuredWidth = getMeasuredWidth();
            float f2 = measuredWidth;
            float measuredHeight2 = getMeasuredHeight();
            canvas.drawRect(this.w, 0.0f, f2, measuredHeight2, oVar.p0);
            WindowInsets windowInsets = oVar.X;
            if (windowInsets != null) {
                canvas.drawRect(this.w, 0.0f, f2, windowInsets.getSystemWindowInsetTop(), paint);
                if (oVar.Y) {
                    int systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
                    if (systemWindowInsetLeft != 0) {
                        canvas.drawRect(0.0f, 0.0f, systemWindowInsetLeft, measuredHeight2, paint);
                    }
                    if (windowInsets.getSystemWindowInsetRight() != 0) {
                        f = f2;
                        canvas.drawRect(measuredWidth - systemWindowInsetRight, 0.0f, f, measuredHeight2, paint);
                        canvas.drawRect(0.0f, measuredHeight - windowInsets.getStableInsetBottom(), f, measuredHeight2, oVar.C0);
                    }
                }
                f = f2;
                canvas.drawRect(0.0f, measuredHeight - windowInsets.getStableInsetBottom(), f, measuredHeight2, oVar.C0);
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
        o oVar = this.L;
        int i7 = 0;
        if (oVar.S0 != i6) {
            int i8 = 0;
            while (true) {
                m[] mVarArr = oVar.y0;
                if (i8 >= mVarArr.length) {
                    break;
                }
                for (Map.Entry entry : mVarArr[i8].c.n.entrySet()) {
                    entry.setValue(-1);
                }
                i8++;
            }
            oVar.S0 = i6;
        }
        WindowInsets windowInsets = oVar.X;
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
        a aVar = oVar.k0;
        aVar.layout(i7, i5, aVar.getMeasuredWidth() + i7, oVar.k0.getMeasuredHeight() + i5);
        FrameLayout frameLayout = oVar.T;
        frameLayout.layout(i7, i5, frameLayout.getMeasuredWidth() + i7, oVar.T.getMeasuredHeight() + i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        o oVar = this.L;
        if (oVar.X != null) {
            setMeasuredDimension(size, size2);
            WindowInsets windowInsets = oVar.X;
            if (cn.y) {
                int i3 = cn.q.y;
                if (size2 > i3) {
                    size2 = i3;
                }
                size2 += cn.m;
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
        if (oVar.O == null) {
            if (size2 < cn.q.y - cn.M(100.0f)) {
                z = true;
            } else {
                z = false;
            }
            oVar.s0 = z;
        }
        oVar.k0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        oVar.T.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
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
        o oVar = this.L;
        int i = (int) (255.0f * f);
        oVar.p0.setAlpha(i);
        oVar.B0.setAlpha(i);
        this.x = f;
        gf6 gf6Var = oVar.Z0;
        if (gf6Var != null) {
            if (oVar.Z && f == 1.0f && this.w == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            gf6Var.b(z);
        }
        invalidate();
    }

    public void setInnerTranslationX(float f) {
        boolean z;
        this.w = f;
        o oVar = this.L;
        gf6 gf6Var = oVar.Z0;
        if (gf6Var != null) {
            if (oVar.Z && this.x == 1.0f && f == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            gf6Var.b(z);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        hy hyVar;
        n01 n01Var;
        m01 m01Var;
        Paint paint;
        int v0;
        int i;
        int i2;
        m mVar;
        m mVar2;
        m[] mVarArr;
        int i3;
        cy cyVar;
        boolean z;
        HashSet hashSet = o.g1;
        o oVar = this.L;
        sy syVar = oVar.O;
        try {
            int v02 = d7c.v0(null, d7c.yl, false);
            m[] mVarArr2 = oVar.y0;
            if (mVarArr2 != null) {
                int i4 = 0;
                while (true) {
                    mVarArr = oVar.y0;
                    if (i4 >= mVarArr.length) {
                        break;
                    }
                    m mVar3 = mVarArr[i4];
                    if (mVar3 != null && (i3 = mVar3.H) != v02) {
                        if (mVar3.x == i3) {
                            mVar3.x = v02;
                        }
                        if (mVar3.y == i3) {
                            mVar3.y = v02;
                        }
                        mVar3.H = v02;
                        if (mVar3.n && (cyVar = mVar3.r) != null) {
                            if (cn.B(v02) <= 0.721f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            cyVar.b(z, false);
                        }
                    }
                    i4++;
                }
                mVarArr2 = mVarArr;
            }
            vv vvVar = oVar.l0;
            if (vvVar != null) {
                if (mVarArr2 != null && (mVar2 = mVarArr2[0]) != null && xwa.q0) {
                    i = mVar2.getBackgroundColor();
                } else {
                    i = v02;
                }
                vvVar.setMenuColors(i);
                vv vvVar2 = oVar.l0;
                m[] mVarArr3 = oVar.y0;
                if (mVarArr3 != null && (mVar = mVarArr3[0]) != null && xwa.q0) {
                    i2 = mVar.getActionBarColor();
                } else {
                    i2 = v02;
                }
                vvVar2.d(i2, false);
            }
            Paint paint2 = oVar.p0;
            if (paint2 != null) {
                paint2.setColor(v02);
            }
            if (oVar.D0 && (paint = oVar.C0) != null) {
                if (syVar == null) {
                    v0 = d7c.v0(null, d7c.U6, true);
                } else {
                    v0 = d7c.v0(null, d7c.U6, false);
                }
                paint.setColor(v0);
            }
            if (syVar != null && (n01Var = syVar.e) != null && (m01Var = n01Var.b) != null) {
                cn.q3(m01Var, syVar.f());
            }
            if (oVar.p0 != null && o.v1 != null) {
                o.e0(oVar);
            }
            if (oVar.y0 != null) {
                int i5 = 0;
                while (true) {
                    m[] mVarArr4 = oVar.y0;
                    if (i5 >= mVarArr4.length) {
                        break;
                    }
                    m mVar4 = mVarArr4[i5];
                    if (mVar4 != null && (hyVar = mVar4.b) != null) {
                        for (int i6 = 0; i6 < hyVar.getChildCount(); i6++) {
                            View childAt = hyVar.getChildAt(i6);
                            if ((childAt instanceof tx) && ((tx) childAt).e != null) {
                                ((tx) childAt).e.invalidate();
                            }
                            childAt.invalidate();
                        }
                    }
                    i5++;
                }
            }
            ArticleViewer$WindowView articleViewer$WindowView = oVar.j0;
            if (articleViewer$WindowView != null) {
                articleViewer$WindowView.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
