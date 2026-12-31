package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.HashMap;
import java.util.Map;
public abstract class yy9 extends HorizontalScrollView {
    public static final int x0 = 0;
    public int H;
    public final un I;
    public final RectF J;
    public final float K;
    public final Paint L;
    public int M;
    public int N;
    public final GradientDrawable O;
    public final int P;
    public int Q;
    public int R;
    public final wue S;
    public final boolean T;
    public final SparseArray U;
    public final SparseArray V;
    public boolean W;
    public int a;
    public int a0;
    public xy9 b;
    public int b0;
    public final LinearLayout.LayoutParams c;
    public float c0;
    public final LinearLayout.LayoutParams d;
    public float d0;
    public final nve e;
    public float e0;
    public wy9 f;
    public boolean f0;
    public float g0;
    public HashMap h;
    public float h0;
    public final vy9 i0;
    public boolean j0;
    public boolean k0;
    public ValueAnimator l0;
    public float m0;
    public HashMap n;
    public final float n0;
    public final float o0;
    public float p0;
    public int q0;
    public final SparseArray r;
    public final Paint r0;
    public View s;
    public boolean s0;
    public final un t0;
    public boolean u0;
    public long v0;
    public float w;
    public final vy9 w0;
    public boolean x;
    public int y;

    public yy9(wue wueVar, Context context, boolean z) {
        super(context);
        this.a = 1;
        this.b = xy9.a;
        this.h = new HashMap();
        this.n = new HashMap();
        this.r = new SparseArray();
        t43 t43Var = t43.h;
        this.I = new un(350L, this, t43Var);
        this.J = new RectF();
        this.M = 436207616;
        this.O = new GradientDrawable();
        this.P = pm.M(33.0f);
        this.Q = pm.M(2.0f);
        this.R = 0;
        this.U = new SparseArray();
        this.V = new SparseArray();
        this.i0 = new vy9(this, (byte) 0);
        this.j0 = false;
        this.n0 = pm.M(64.0f);
        this.o0 = pm.M(33.0f);
        this.q0 = -1;
        this.r0 = new Paint();
        this.s0 = true;
        this.t0 = new un(350L, this, t43Var);
        this.w0 = new vy9(this, (byte) 1);
        this.S = wueVar;
        this.T = z;
        this.K = ViewConfiguration.get(context).getScaledTouchSlop();
        setFillViewport(true);
        setWillNotDraw(false);
        setHorizontalScrollBarEnabled(false);
        nve nveVar = new nve((byte) 16, context, this);
        this.e = nveVar;
        nveVar.setOrientation(0);
        nveVar.setPadding(pm.M(9.5f), 0, pm.M(9.5f), 0);
        addView(nveVar, new FrameLayout.LayoutParams(-1, -1, 16));
        Paint paint = new Paint();
        this.L = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.c = new LinearLayout.LayoutParams(pm.M(33.0f), -1);
        this.d = new LinearLayout.LayoutParams(0, -1, 1.0f);
    }

    public int getTabSize() {
        float f;
        if (this.k0) {
            f = 64.0f;
        } else {
            f = 33.0f;
        }
        return pm.M(f);
    }

    public final FrameLayout b(int i, Drawable drawable) {
        String k = loa.k(i, "tab");
        int i2 = this.y;
        this.y = i2 + 1;
        FrameLayout frameLayout = (FrameLayout) this.n.get(k);
        boolean z = false;
        if (frameLayout != null) {
            g(k, frameLayout, i2);
        } else {
            frameLayout = new FrameLayout(getContext());
            ImageView imageView = new ImageView(getContext());
            imageView.setImageDrawable(drawable);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout.addView(imageView, g2i.e(24, 24, 17));
            frameLayout.setFocusable(true);
            frameLayout.setOnClickListener(new ty9(this, (byte) 0));
            this.e.addView(frameLayout, i2);
        }
        frameLayout.setTag(2131296463, Integer.valueOf(i2));
        if (i2 == this.H) {
            z = true;
        }
        frameLayout.setSelected(z);
        this.h.put(k, frameLayout);
        return frameLayout;
    }

    public final o6b c(int i, Drawable drawable) {
        String k = loa.k(i, "tab");
        int i2 = this.y;
        this.y = i2 + 1;
        o6b o6bVar = (o6b) this.n.get(k);
        boolean z = true;
        if (o6bVar != null) {
            g(k, o6bVar, i2);
        } else {
            o6bVar = new o6b(getContext(), 1);
            o6bVar.f.setImageDrawable(drawable);
            o6bVar.setFocusable(true);
            o6bVar.setOnClickListener(new ty9(this, (byte) 1));
            o6bVar.setExpanded(this.j0);
            o6bVar.a(this.m0);
            this.e.addView(o6bVar, i2);
        }
        o6bVar.d = false;
        o6bVar.setTag(2131296463, Integer.valueOf(i2));
        if (i2 != this.H) {
            z = false;
        }
        o6bVar.setSelected(z);
        this.h.put(k, o6bVar);
        return o6bVar;
    }

    @Override
    public final void cancelLongPress() {
        super.cancelLongPress();
        this.f0 = false;
        pm.r(this.i0);
    }

    public final void d(boolean z) {
        this.n = this.h;
        this.h = new HashMap();
        this.r.clear();
        this.y = 0;
        if (z) {
            AutoTransition autoTransition = new AutoTransition();
            autoTransition.setDuration(250L);
            autoTransition.setOrdering(0);
            autoTransition.addTransition(new sh8(this, (byte) 1));
            TransitionManager.beginDelayedTransition(this.e, autoTransition);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy9.dispatchDraw(android.graphics.Canvas):void");
    }

    public final boolean e(int i) {
        if (this.W && i >= 0) {
            nve nveVar = this.e;
            if (i < nveVar.getChildCount()) {
                View childAt = nveVar.getChildAt(i);
                if (childAt instanceof o6b) {
                    o6b o6bVar = (o6b) childAt;
                    if (o6bVar.a == 0 && !o6bVar.d) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean f(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        vy9 vy9Var = this.i0;
        if (action == 0 && this.s == null) {
            this.f0 = true;
            pm.i3(vy9Var, 500L);
            this.d0 = motionEvent.getX();
            this.e0 = motionEvent.getY();
        }
        if (this.f0 && motionEvent.getAction() == 2) {
            float abs = Math.abs(motionEvent.getX() - this.d0);
            float f = this.K;
            if (abs > f || Math.abs(motionEvent.getY() - this.e0) > f) {
                this.f0 = false;
                pm.r(vy9Var);
            }
        }
        int action2 = motionEvent.getAction();
        vy9 vy9Var2 = this.w0;
        nve nveVar = this.e;
        if (action2 == 2 && this.s != null) {
            int ceil = ((int) Math.ceil((motionEvent.getX() + getScrollX()) / getTabSize())) - 1;
            int i = this.b0;
            if (ceil != i) {
                if (ceil < i) {
                    while (!e(ceil) && ceil != this.b0) {
                        ceil++;
                    }
                } else {
                    while (!e(ceil) && ceil != this.b0) {
                        ceil--;
                    }
                }
            }
            if (this.b0 != ceil && e(ceil)) {
                for (int i2 = 0; i2 < nveVar.getChildCount(); i2++) {
                    if (i2 != this.b0) {
                        o6b o6bVar = (o6b) nveVar.getChildAt(i2);
                        o6bVar.H = o6bVar.getLeft();
                        o6bVar.I = true;
                        o6bVar.invalidate();
                    }
                }
                this.c0 += (ceil - this.b0) * getTabSize();
                this.b0 = ceil;
                nveVar.removeView(this.s);
                nveVar.addView(this.s, this.b0);
                invalidate();
            }
            this.h0 = this.d0 - motionEvent.getX();
            float x = motionEvent.getX();
            if (x < this.s.getMeasuredWidth() / 2.0f) {
                this.u0 = false;
                if (this.v0 <= 0) {
                    this.v0 = System.currentTimeMillis();
                }
                pm.i3(vy9Var2, 16L);
            } else if (x > getMeasuredWidth() - (this.s.getMeasuredWidth() / 2.0f)) {
                this.u0 = true;
                if (this.v0 <= 0) {
                    this.v0 = System.currentTimeMillis();
                }
                pm.i3(vy9Var2, 16L);
            } else {
                this.v0 = -1L;
                pm.r(vy9Var2);
            }
            nveVar.invalidate();
            j();
            return true;
        } else if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        } else {
            this.v0 = -1L;
            pm.r(vy9Var2);
            pm.r(vy9Var);
            if (this.s != null) {
                int i3 = this.a0;
                int i4 = this.b0;
                if (i3 != i4) {
                    o(i3, i4);
                    for (int i5 = 0; i5 < nveVar.getChildCount(); i5++) {
                        nveVar.getChildAt(i5).setTag(2131296463, Integer.valueOf(i5));
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new gv8(this, (byte) 23));
                ofFloat.addListener(new bt8(this, (byte) 14));
                ofFloat.start();
            }
            this.f0 = false;
            j();
            return false;
        }
    }

    public final void g(String str, FrameLayout frameLayout, int i) {
        HashMap hashMap = this.n;
        if (hashMap != null) {
            hashMap.remove(str);
        }
        this.r.put(i, frameLayout);
    }

    public int getCurrentPosition() {
        return this.H;
    }

    public float getExpandedOffset() {
        if (this.k0) {
            return pm.M(50.0f) * this.m0;
        }
        return 0.0f;
    }

    public xy9 getType() {
        return this.b;
    }

    public final void h() {
        HashMap hashMap = this.n;
        nve nveVar = this.e;
        if (hashMap != null) {
            for (Map.Entry entry : hashMap.entrySet()) {
                nveVar.removeView((View) entry.getValue());
            }
            this.n.clear();
        }
        SparseArray sparseArray = this.r;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int keyAt = sparseArray.keyAt(i);
            View view = (View) sparseArray.valueAt(i);
            if (nveVar.indexOfChild(view) != keyAt) {
                nveVar.removeView(view);
                nveVar.addView(view, keyAt);
            }
        }
        sparseArray.clear();
    }

    public final void i(final boolean z, final float f) {
        float f2;
        if (this.j0 != z) {
            this.j0 = z;
            if (!z) {
                fling(0);
            }
            ValueAnimator valueAnimator = this.l0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.l0.cancel();
            }
            float f3 = this.m0;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
            this.l0 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    yy9 yy9Var = yy9.this;
                    nve nveVar = yy9Var.e;
                    if (!z) {
                        float childCount = yy9Var.o0 * nveVar.getChildCount();
                        float f4 = f;
                        float scrollX = (yy9Var.getScrollX() + f4) / (yy9Var.n0 * nveVar.getChildCount());
                        float measuredWidth = (childCount - yy9Var.getMeasuredWidth()) / childCount;
                        if (scrollX > measuredWidth) {
                            scrollX = measuredWidth;
                            f4 = 0.0f;
                        }
                        float f5 = childCount * scrollX;
                        if (f5 - f4 < 0.0f) {
                            f5 = f4;
                        }
                        yy9Var.p0 = (yy9Var.getScrollX() + f4) - f5;
                    }
                    yy9Var.m0 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    for (int i = 0; i < nveVar.getChildCount(); i++) {
                        nveVar.getChildAt(i).invalidate();
                    }
                    nveVar.invalidate();
                    yy9Var.p();
                }
            });
            this.l0.addListener(new p47(this, z, f, (byte) 1));
            this.l0.start();
            nve nveVar = this.e;
            if (z) {
                this.k0 = true;
                for (int i = 0; i < nveVar.getChildCount(); i++) {
                    View childAt = nveVar.getChildAt(i);
                    if (childAt instanceof o6b) {
                        ((o6b) childAt).setExpanded(true);
                    }
                    childAt.getLayoutParams().width = pm.M(64.0f);
                }
                nveVar.requestLayout();
                getLayoutParams().height = pm.M(86.0f);
            }
            if (z) {
                float childCount = this.n0 * nveVar.getChildCount() * ((getScrollX() + f) / (this.o0 * nveVar.getChildCount()));
                this.p0 = childCount - (getScrollX() + f);
                this.q0 = (int) (childCount - f);
            }
        }
    }

    public final void k(int i, int i2) {
        int i3 = this.H;
        if (i3 != i) {
            nve nveVar = this.e;
            View childAt = nveVar.getChildAt(i3);
            if (childAt != null) {
                childAt.getLeft();
                SystemClock.elapsedRealtime();
            }
            this.H = i;
            if (i >= nveVar.getChildCount()) {
                return;
            }
            int i4 = 0;
            while (true) {
                boolean z = true;
                if (i4 >= nveVar.getChildCount()) {
                    break;
                }
                View childAt2 = nveVar.getChildAt(i4);
                if (i4 != i) {
                    z = false;
                }
                childAt2.setSelected(z);
                i4++;
            }
            if (this.l0 == null) {
                if (i2 == i && i > 1) {
                    l(i - 1);
                } else {
                    l(i);
                }
            }
            invalidate();
        }
    }

    public final void l(int i) {
        if (this.y != 0) {
            nve nveVar = this.e;
            if (nveVar.getChildAt(i) != null) {
                int left = nveVar.getChildAt(i).getLeft();
                int i2 = this.P;
                if (i > 0) {
                    left -= i2;
                }
                int scrollX = getScrollX();
                if (left != this.R) {
                    if (left < scrollX) {
                        this.R = left;
                        smoothScrollTo(left, 0);
                    } else if (left + i2 > (getWidth() + scrollX) - (i2 << 1)) {
                        int width = (i2 * 3) + (left - getWidth());
                        this.R = width;
                        smoothScrollTo(width, 0);
                    }
                }
            }
        }
    }

    public final void m(int i) {
        if (i >= 0 && i < this.y) {
            this.e.getChildAt(i).performClick();
        }
    }

    public final void n() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy9.n():void");
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!f(motionEvent) && !super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        n();
        int i5 = this.q0;
        if (i5 >= 0) {
            scrollTo(i5, 0);
            this.q0 = -1;
        }
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        n();
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!f(motionEvent) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public final void q() {
        for (int i = 0; i < this.y; i++) {
            View childAt = this.e.getChildAt(i);
            if (this.x) {
                childAt.setLayoutParams(this.d);
            } else {
                childAt.setLayoutParams(this.c);
            }
        }
    }

    public void setCurrentPosition(int i) {
        this.H = i;
    }

    public void setDelegate(wy9 wy9Var) {
        this.f = wy9Var;
    }

    public void setDragEnabled(boolean z) {
        this.W = z;
    }

    public void setImageReceiversLayerNum(int i) {
        this.a = i;
    }

    public void setIndicatorColor(int i) {
        invalidate();
    }

    public void setIndicatorHeight(int i) {
        this.N = i;
        invalidate();
    }

    public void setShouldExpand(boolean z) {
        this.x = z;
        requestLayout();
    }

    public void setType(xy9 xy9Var) {
        if (xy9Var != null && this.b != xy9Var) {
            this.b = xy9Var;
            int ordinal = xy9Var.ordinal();
            GradientDrawable gradientDrawable = this.O;
            if (ordinal != 0) {
                if (ordinal == 1) {
                    float O = pm.O(3.0f);
                    gradientDrawable.setCornerRadii(new float[]{O, O, O, O, 0.0f, 0.0f, 0.0f, 0.0f});
                    return;
                }
                return;
            }
            gradientDrawable.setCornerRadius(0.0f);
        }
    }

    public void setUnderlineColor(int i) {
        this.M = i;
        invalidate();
    }

    public void setUnderlineColorResource(int i) {
        this.M = getResources().getColor(i);
        invalidate();
    }

    public void setUnderlineHeight(int i) {
        if (this.Q != i) {
            this.Q = i;
            invalidate();
        }
    }

    public void j() {
    }

    public void p() {
    }

    public void o(int i, int i2) {
    }
}
