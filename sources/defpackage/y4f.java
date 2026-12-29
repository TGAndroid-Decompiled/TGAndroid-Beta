package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class y4f extends FrameLayout implements ax7 {
    public sh9 H;
    public int I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public long O;
    public ValueAnimator P;
    public boolean Q;
    public boolean R;
    public final juc S;
    public final ule T;
    public float U;
    public final Paint V;
    public final int a;
    public final v4f b;
    public final juc[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final q4f h;
    public final qx n;
    public final r4f r;
    public final x4f s;
    public final seb w;
    public final FrameLayout x;
    public e y;

    public y4f(Context context, final v4f v4fVar, juc[] jucVarArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, juc jucVar, ule uleVar) {
        super(context);
        int i = t9f.w0;
        this.a = i;
        this.U = 1.0f;
        this.V = new Paint();
        this.b = v4fVar;
        this.c = jucVarArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.S = jucVar;
        this.T = uleVar;
        x4f x4fVar = new x4f(this, context);
        this.s = x4fVar;
        this.w = new seb(context, new ul9(this, v4fVar, (byte) 10), jucVarArr, longSparseArray, longSparseArray2, uleVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        ane.h(yle.b5, uleVar, frameLayout);
        q4f q4fVar = new q4f(this, context, uleVar);
        this.h = q4fVar;
        q4fVar.setHint(fj6.M0(2131745234, null));
        frameLayout.addView(q4fVar, euh.e(-1, -1, 48));
        qx qxVar = new qx(this, context, v4fVar);
        this.n = qxVar;
        final c99 c99Var = new c99(this, (byte) 29);
        qxVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                c99 c99Var2 = c99Var;
                return v4fVar.e(y4f.this.n, c99Var2, motionEvent);
            }
        });
        qxVar.setOverScrollMode(2);
        qxVar.setClipToPadding(false);
        qxVar.setItemAnimator(null);
        qxVar.setLayoutAnimation(null);
        r4f r4fVar = new r4f(this, nm.M(58.0f), qxVar);
        this.r = r4fVar;
        qxVar.setLayoutManager(r4fVar);
        r4fVar.O = new ts0(this, (byte) 21);
        qxVar.setOnScrollListener(new aua(this, (byte) 15));
        qxVar.setAdapter(x4fVar);
        qxVar.setOnItemClickListener(c99Var);
        addView(qxVar, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        ane.h(yle.P5, uleVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, nm.i1());
        layoutParams.topMargin = nm.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, euh.e(-1, 58, 51));
        d();
        ex7 f = ex7.f(i);
        f.b(this, ex7.z0);
        f.b(this, ex7.B0);
    }

    private void setShadowVisible(boolean z) {
        float f;
        if (this.K != z) {
            this.K = z;
            ViewPropertyAnimator animate = this.f.animate();
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            nu8.t(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.Q = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.P == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.P = ofFloat;
                ofFloat.addUpdateListener(new u4f(this, contentTopOffset));
                this.P.addListener(new eza(this, (byte) 23));
                this.P.setDuration(250L);
                this.P.setInterpolator(ib.w);
                this.P.start();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.P.cancel();
            this.P = null;
        }
    }

    public final void b(org.telegram.tgnet.TLRPC.StickerSet r10, defpackage.oac r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y4f.b(org.telegram.tgnet.TLRPC$StickerSet, oac):void");
    }

    public final boolean c() {
        int i;
        boolean z;
        qx qxVar = this.n;
        int childCount = qxVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = qxVar.getPaddingTop();
            this.I = paddingTop;
            qxVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.I);
            view.setTranslationY(this.I);
            setShadowVisible(false);
            return true;
        }
        View childAt = qxVar.getChildAt(0);
        for (int i2 = 1; i2 < qxVar.getChildCount(); i2++) {
            View childAt2 = qxVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        mg9 mg9Var = (mg9) qxVar.J(childAt);
        int top = childAt.getTop() - nm.M(58.0f);
        if (top > 0 && mg9Var != null && mg9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        if (top < 0) {
            z = true;
        } else {
            z = false;
        }
        setShadowVisible(z);
        if (this.I == i) {
            return false;
        }
        this.I = i;
        qxVar.setTopGlowOffset(nm.M(58.0f) + i);
        frameLayout.setTranslationY(this.I);
        view.setTranslationY(this.I);
        return true;
    }

    public final void d() {
        qx qxVar = this.n;
        gh9 adapter = qxVar.getAdapter();
        x4f x4fVar = this.s;
        if (adapter == x4fVar) {
            x4fVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = qxVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = qxVar.getChildAt(i);
            if (childAt instanceof odb) {
                odb odbVar = (odb) childAt;
                odbVar.d();
                odbVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.z0;
        qx qxVar = this.n;
        x4f x4fVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.N) {
                    gh9 adapter = qxVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                x4fVar.G();
            }
        } else if (i == ex7.B0) {
            if (this.O != zz6.e0(this.a).a0()) {
                this.N = false;
            }
            if (this.N) {
                gh9 adapter2 = qxVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            x4fVar.G();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        juc jucVar;
        int i;
        int i2;
        float f;
        float f2 = this.U;
        if (f2 != 0.0f && (jucVar = this.S) != null) {
            float f3 = f2 - 0.0053333333f;
            this.U = f3;
            if (f3 < 0.0f) {
                this.U = 0.0f;
            } else {
                invalidate();
            }
            Integer num = (Integer) this.s.h.get(jucVar);
            if (num != null) {
                int intValue = num.intValue();
                r4f r4fVar = this.r;
                View m = r4fVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = r4fVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int v0 = yle.v0(null, yle.xi, false);
                    Paint paint = this.V;
                    paint.setColor(v0);
                    float f4 = this.U;
                    if (f4 < 0.06f) {
                        f = f4 / 0.06f;
                    } else {
                        f = 1.0f;
                    }
                    paint.setAlpha((int) (f * 25.5f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, i, getMeasuredWidth(), i2, paint);
                    super.dispatchDraw(canvas2);
                }
            }
        }
        canvas2 = canvas;
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.J = false;
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (!this.J) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            this.n.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        return dispatchTouchEvent;
    }

    public int getContentTopOffset() {
        return this.I;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        gh9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.M = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.M) {
            this.M = true;
            x4f x4fVar = this.s;
            x4fVar.G();
            juc jucVar = this.S;
            if (jucVar != null && (num = (Integer) x4fVar.h.get(jucVar)) != null) {
                this.r.g1(num.intValue(), nm.M(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int M = nm.M(58.0f) + i;
        qx qxVar = this.n;
        if (qxVar.getPaddingTop() != M) {
            this.L = true;
            qxVar.setPadding(0, M, 0, 0);
            this.L = false;
        }
    }

    public void setOnScrollListener(sh9 sh9Var) {
        this.H = sh9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
