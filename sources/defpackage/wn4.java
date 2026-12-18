package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public abstract class wn4 extends FrameLayout {
    public final rz3 A0;
    public float B0;
    public final m30 C0;
    public iq0 D0;
    public boolean E0;
    public float F0;
    public ValueAnimator G0;
    public boolean H;
    public lm3 H0;
    public boolean I;
    public lm3 I0;
    public final ev J;
    public hn0 J0;
    public final int K;
    private final Path K0;
    public final zi2 L;
    public final w92 M;
    public rn4 N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public float U;
    public int V;
    public int W;
    public final f6c a;
    public int a0;
    public final TextPaint b;
    public final GradientDrawable b0;
    public final TextPaint c;
    public int c0;
    public final TextPaint d;
    public int d0;
    public final Paint e;
    public int e0;
    public PorterDuffColorFilter f;
    public int f0;
    public int g0;
    public final ArrayList h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public boolean m0;
    public boolean n;
    public final i83 n0;
    public final SparseIntArray o0;
    public final SparseIntArray p0;
    public final SparseIntArray q0;
    public long r;
    public final SparseIntArray r0;
    public boolean s;
    public final SparseIntArray s0;
    public final SparseIntArray t0;
    public float u0;
    public int v0;
    public float w;
    public int w0;
    public float x;
    public final on4 x0;
    public AnimatorSet y;
    public Drawable y0;
    public int z0;

    public wn4(Context context, f6c f6cVar) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.c = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.d = textPaint3;
        this.e = new Paint(1);
        this.f = new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_IN);
        this.h = new ArrayList();
        this.P = -1;
        this.V = -1;
        this.W = -1;
        this.a0 = -1;
        this.c0 = j6c.E8;
        this.d0 = j6c.C8;
        this.e0 = j6c.D8;
        this.f0 = j6c.F8;
        this.g0 = j6c.m8;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.n0 = i83.h;
        this.o0 = new SparseIntArray(5);
        this.p0 = new SparseIntArray(5);
        this.q0 = new SparseIntArray(5);
        this.r0 = new SparseIntArray(5);
        this.s0 = new SparseIntArray(5);
        this.t0 = new SparseIntArray(5);
        this.A0 = new rz3(this, (byte) 4);
        this.C0 = new m30(this, (byte) 3);
        this.K0 = new Path();
        this.a = f6cVar;
        textPaint2.setTextSize(cm.O(11.0f));
        textPaint2.setTypeface(cm.o());
        textPaint.setTextSize(cm.O(14.0f));
        textPaint.setTypeface(cm.o());
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(cm.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.b0 = gradientDrawable;
        float O = cm.O(14.0f);
        gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        gradientDrawable.setColor(j6c.u0(this.c0, f6cVar));
        setHorizontalScrollBarEnabled(false);
        ev evVar = new ev((byte) 18, context, this);
        this.J = evVar;
        evVar.setClipChildren(false);
        on4 on4Var = new on4(this);
        this.x0 = on4Var;
        on4Var.C = false;
        evVar.setItemAnimator(on4Var);
        evVar.setSelectorType(9);
        evVar.setSelectorRadius(6);
        m7c.l(evVar, 20, this.f0, f6cVar);
        zi2 zi2Var = new zi2((ViewGroup) this, (byte) 1);
        this.L = zi2Var;
        evVar.setLayoutManager(zi2Var);
        new e66(new vn4(this)).h(evVar);
        int max = Math.max(0, cm.M(11.5f));
        this.K = max;
        evVar.setPadding(max, 0, max, 0);
        evVar.setClipToPadding(false);
        evVar.setDrawSelectorBehind(true);
        w92 w92Var = new w92(this, context, (byte) 3);
        this.M = w92Var;
        w92Var.C(true);
        evVar.setAdapter(w92Var);
        evVar.setOnItemClickListener(new mn4(this));
        evVar.setOnItemLongClickListener(new mn4(this));
        evVar.setOnScrollListener(new gs2(this, (byte) 12));
        evVar.C2 = true;
        evVar.setOverScrollMode(2);
        addView(evVar, zdf.e(-1, 36, 48));
    }

    private void setUnreadOnlyBannerProgress(float f) {
        int i;
        if (this.F0 != f) {
            this.F0 = f;
            iq0 iq0Var = this.D0;
            if (iq0Var != null) {
                iq0Var.setAlpha(f);
                iq0 iq0Var2 = this.D0;
                if (f > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                iq0Var2.setVisibility(i);
                this.D0.setClickable(this.E0);
            }
            requestLayout();
            invalidate();
            lm3 lm3Var = this.I0;
            if (lm3Var != null) {
                lm3Var.run();
            }
        }
    }

    public final void a(int i, int i2, String str) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size == 0 && this.P == -1) {
            this.P = i;
        }
        this.o0.put(size, i);
        this.p0.put(size, i2);
        this.q0.put(i, size);
        int i3 = this.P;
        if (i3 != -1 && i3 == i) {
            this.O = size;
        }
        sn4 sn4Var = new sn4(this, i, str, false);
        sn4Var.e = false;
        sn4Var.f = false;
        this.Q = le9.w(24.0f, sn4Var.a(true), this.Q);
        arrayList.add(sn4Var);
    }

    public final void b(int i, int i2, String str, ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        if (size == 0 && this.P == -1) {
            this.P = i;
        }
        this.o0.put(size, i);
        this.p0.put(size, i2);
        this.q0.put(i, size);
        int i3 = this.P;
        if (i3 != -1 && i3 == i) {
            this.O = size;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        TextPaint textPaint = this.b;
        sn4 sn4Var = new sn4(this, i, ug7.H5(m14.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), arrayList, textPaint.getFontMetricsInt(), false), z);
        sn4Var.e = z2;
        sn4Var.f = z3;
        this.Q = le9.w(24.0f, sn4Var.a(true), this.Q);
        arrayList2.add(sn4Var);
    }

    public final void c(int i, int i2, int i3, int i4, int i5) {
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.h0 = i;
        this.i0 = i2;
        this.j0 = i3;
        this.k0 = i5;
        this.f0 = i4;
        m7c.J(this.J, i4, this.a);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.y = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.C0, 0.0f, 1.0f));
        this.y.setDuration(320L);
        this.y.addListener(new qn4(this, (byte) 1));
        this.y.start();
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wn4.d():void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.clipPath(this.K0);
        super.dispatchDraw(canvas);
        if (this.F0 > 0.0f && this.D0 != null) {
            int alpha = j6c.h0.getAlpha();
            j6c.h0.setAlpha((int) (alpha * this.F0));
            float top = this.D0.getTop();
            canvas2 = canvas;
            canvas2.drawLine(cm.M(9.0f), top, getMeasuredWidth() - cm.M(9.0f), top, j6c.h0);
            j6c.h0.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        float f;
        float f2;
        float f3;
        co9 N;
        int i;
        int i2;
        float M;
        float f4;
        float measuredWidth;
        boolean drawChild = super.drawChild(canvas, view, j);
        ev evVar = this.J;
        if (view == evVar) {
            getMeasuredHeight();
            int alpha = (int) (evVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.b0;
            gradientDrawable.setAlpha(alpha);
            if (!this.T && this.V == -1) {
                co9 N2 = evVar.N(this.O);
                if (N2 != null) {
                    un4 un4Var = (un4) N2.a;
                    if (un4Var.d0) {
                        f4 = cm.U1(un4Var.m0, un4Var.d, un4Var.y);
                    } else {
                        f4 = un4Var.d;
                    }
                    f3 = Math.max(cm.M(16.0f), f4);
                    if (un4Var.d0) {
                        measuredWidth = cm.U1(un4Var.m0 + cm.M(20.0f), un4Var.getMeasuredWidth(), un4Var.y);
                    } else {
                        measuredWidth = un4Var.getMeasuredWidth();
                    }
                    f2 = (int) fr1.x(measuredWidth, f3, 2.0f, un4Var.getX());
                } else {
                    f2 = 0.0f;
                    f3 = 0.0f;
                }
                f = 2.0f;
            } else {
                int K0 = this.L.K0();
                if (K0 != -1 && (N = evVar.N(K0)) != null) {
                    if (this.T) {
                        i = this.v0;
                        i2 = this.O;
                    } else {
                        i = this.O;
                        i2 = this.V;
                    }
                    SparseIntArray sparseIntArray = this.t0;
                    int i3 = sparseIntArray.get(i);
                    int i4 = sparseIntArray.get(i2);
                    SparseIntArray sparseIntArray2 = this.r0;
                    f = 2.0f;
                    int i5 = sparseIntArray2.get(i);
                    int i6 = sparseIntArray2.get(i2);
                    SparseIntArray sparseIntArray3 = this.s0;
                    sparseIntArray3.get(i);
                    sparseIntArray3.get(i2);
                    if (this.R != 0) {
                        M = cm.M(12.0f) + cm.X1(this.U, i3, i4);
                    } else {
                        M = cm.M(12.0f) + (cm.X1(this.U, i3, i4) - (sparseIntArray.get(K0) - N.a.getLeft()));
                    }
                    f3 = cm.X1(this.U, i5, i6);
                    f2 = M;
                } else {
                    f = 2.0f;
                    f2 = 0.0f;
                    f3 = 0.0f;
                }
            }
            if (f3 != 0.0f) {
                canvas.save();
                canvas.translate(evVar.getTranslationX(), 0.0f);
                canvas.scale(evVar.getScaleX(), 1.0f, evVar.getX() + evVar.getPivotX(), evVar.getPivotY());
                float f5 = this.R / f;
                int measuredHeight = ((evVar.getMeasuredHeight() / 2) + evVar.getTop()) - cm.M(14.0f);
                gradientDrawable.setBounds((int) ((f2 - cm.M(12.5f)) - f5), measuredHeight, (int) (f2 + f3 + cm.M(12.5f) + f5), cm.M(28.0f) + measuredHeight);
                gradientDrawable.setAlpha(31);
                gradientDrawable.draw(canvas);
                canvas.restore();
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long min = Math.min(17L, elapsedRealtime - this.r);
        this.r = elapsedRealtime;
        boolean z2 = this.n;
        boolean z3 = false;
        boolean z4 = true;
        if (z2 || this.w != 0.0f) {
            boolean z5 = this.s;
            float f6 = this.w;
            if (z5) {
                if (f6 <= 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                float f7 = (((float) min) / 420.0f) + f6;
                this.w = f7;
                if (!z2 && z && f7 >= 0.0f) {
                    this.w = 0.0f;
                    f7 = 0.0f;
                }
                if (f7 >= 1.0f) {
                    this.w = 1.0f;
                    this.s = false;
                }
            } else {
                if (f6 >= 0.0f) {
                    z3 = true;
                }
                float f8 = f6 - (((float) min) / 420.0f);
                this.w = f8;
                if (!z2 && z3 && f8 <= 0.0f) {
                    this.w = 0.0f;
                    f8 = 0.0f;
                }
                if (f8 <= -1.0f) {
                    this.w = -1.0f;
                    this.s = true;
                }
            }
            z3 = true;
        }
        if (z2) {
            float f9 = this.x;
            if (f9 < 1.0f) {
                float f10 = (((float) min) / 180.0f) + f9;
                this.x = f10;
                if (f10 > 1.0f) {
                    this.x = 1.0f;
                }
            }
            z4 = z3;
        } else {
            if (!z2) {
                float f11 = this.x;
                if (f11 > 0.0f) {
                    float f12 = f11 - (((float) min) / 180.0f);
                    this.x = f12;
                    if (f12 < 0.0f) {
                        this.x = 0.0f;
                    }
                }
            }
            z4 = z3;
        }
        if (z4) {
            evVar.m1();
            evVar.invalidate();
            invalidate();
        }
        return drawChild;
    }

    public final sn4 e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((sn4) arrayList.get(i)).e) {
                    return (sn4) arrayList.get(i);
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final void f(ValueAnimator valueAnimator) {
        setUnreadOnlyBannerProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public int getCurrentTabId() {
        return this.P;
    }

    public int getCurrentTabStableId() {
        return this.p0.get(this.O, -1);
    }

    public int getDefaultTabId() {
        sn4 e = e();
        if (e == null) {
            return -1;
        }
        return e.a;
    }

    public int getFirstTabId() {
        return this.o0.get(0, 0);
    }

    public int getLastTabId() {
        return this.o0.get(getTabsCount() - 1, 0);
    }

    public bn9 getListView() {
        return this.J;
    }

    public int getSelectorColorKey() {
        return this.f0;
    }

    public Drawable getSelectorDrawable() {
        return this.b0;
    }

    public bn9 getTabsContainer() {
        return this.J;
    }

    public int getTabsCount() {
        return this.h.size();
    }

    public float getUnreadOnlyBannerHeight() {
        return cm.M(48.0f) * this.F0;
    }

    public final void h(int i) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty() && this.a0 != i && i >= 0 && i < arrayList.size()) {
            this.a0 = i;
            this.J.E0(i);
        }
    }

    public final void i(sn4 sn4Var, int i) {
        boolean z;
        if (sn4Var.f) {
            rn4 rn4Var = this.N;
            if (rn4Var != null) {
                rn4Var.p(sn4Var, false);
                return;
            }
            return;
        }
        int i2 = this.O;
        if (i2 < i) {
            z = true;
        } else {
            z = false;
        }
        this.a0 = -1;
        this.v0 = i2;
        this.w0 = this.P;
        this.O = i;
        this.P = sn4Var.a;
        boolean z2 = this.T;
        rz3 rz3Var = this.A0;
        if (z2) {
            cm.r(rz3Var);
            this.T = false;
        }
        this.u0 = 0.0f;
        this.U = 0.0f;
        this.T = true;
        setEnabled(false);
        cm.g3(rz3Var, 16L);
        rn4 rn4Var2 = this.N;
        if (rn4Var2 != null) {
            rn4Var2.p(sn4Var, z);
        }
        h(i);
    }

    public final void j(float f, int i) {
        int i2 = this.q0.get(i, -1);
        if (i2 >= 0) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            if (f > 0.0f) {
                this.V = i2;
                this.W = i;
            } else {
                this.V = -1;
                this.W = -1;
            }
            this.U = f;
            ev evVar = this.J;
            evVar.m1();
            evVar.invalidate();
            invalidate();
            h(i2);
            if (f >= 1.0f) {
                this.V = -1;
                this.W = -1;
                this.O = i2;
                this.P = i;
            }
        }
    }

    public final boolean k(int i) {
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            if (this.p0.get(i2, -1) == i) {
                this.O = i2;
                this.P = this.o0.get(i2);
                return true;
            }
        }
        return false;
    }

    public final void l(lm3 lm3Var, lm3 lm3Var2) {
        this.H0 = lm3Var;
        this.I0 = lm3Var2;
    }

    public final void m(boolean z, boolean z2) {
        float f;
        if (this.E0 == z && (z2 || this.G0 == null)) {
            return;
        }
        this.E0 = z;
        if (z && this.D0 == null) {
            iq0 iq0Var = new iq0(this, getContext());
            this.D0 = iq0Var;
            addView(iq0Var, zdf.d(-1, 48.0f, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        ValueAnimator valueAnimator = this.G0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G0 = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z2) {
            float f2 = this.F0;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.G0 = ofFloat;
                ofFloat.addUpdateListener(new kg4(this, (byte) 5));
                this.G0.addListener(new qn4(this, (byte) 0));
                this.G0.setDuration(320L);
                this.G0.setInterpolator(i83.h);
                this.G0.start();
                return;
            }
        }
        setUnreadOnlyBannerProgress(f);
    }

    public final void n(int i) {
        int i2 = 0;
        while (true) {
            ev evVar = this.J;
            if (i2 < evVar.getChildCount()) {
                if (evVar.getChildAt(i2) instanceof un4) {
                    un4 un4Var = (un4) evVar.getChildAt(i2);
                    if (un4Var.b.a == i) {
                        un4Var.b(1.0f, 0);
                        try {
                            un4Var.performHapticFeedback(3);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void o() {
        SparseIntArray sparseIntArray = this.t0;
        sparseIntArray.clear();
        SparseIntArray sparseIntArray2 = this.r0;
        sparseIntArray2.clear();
        SparseIntArray sparseIntArray3 = this.s0;
        sparseIntArray3.clear();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = this.K;
        for (int i2 = 0; i2 < size; i2++) {
            int a = ((sn4) arrayList.get(i2)).a(false);
            sparseIntArray2.put(i2, a);
            sparseIntArray3.put(i2, ((sn4) arrayList.get(i2)).d);
            sparseIntArray.put(i2, (this.R / 2) + i);
            i += cm.M(24.0f) + a + this.R;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.l0 != i5) {
            this.l0 = i5;
            this.a0 = -1;
            if (this.T) {
                cm.r(this.A0);
                this.T = false;
                setEnabled(true);
                rn4 rn4Var = this.N;
                if (rn4Var != null) {
                    rn4Var.a(1.0f);
                }
            }
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3;
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            int size = View.MeasureSpec.getSize(i) - (this.K << 1);
            sn4 e = e();
            w92 w92Var = this.M;
            ev evVar = this.J;
            if (e != null) {
                int i4 = 2131750766;
                e.b(on6.M0(2131750766, null));
                int a = e.a(false);
                if (this.Q > size) {
                    i4 = 2131750765;
                }
                e.b(on6.M0(i4, null));
                int a2 = e.a(false) + (this.Q - a);
                int i5 = this.R;
                if (a2 < size) {
                    i3 = (size - a2) / arrayList.size();
                } else {
                    i3 = 0;
                }
                this.R = i3;
                if (i5 != i3) {
                    this.I = true;
                    ln9 itemAnimator = evVar.getItemAnimator();
                    evVar.setItemAnimator(null);
                    w92Var.f();
                    evVar.setItemAnimator(itemAnimator);
                    this.I = false;
                }
                o();
                this.m0 = false;
            } else {
                int i6 = this.R;
                int i7 = this.S;
                if (i6 != i7) {
                    this.R = i7;
                    this.I = true;
                    ln9 itemAnimator2 = evVar.getItemAnimator();
                    evVar.setItemAnimator(null);
                    w92Var.f();
                    evVar.setItemAnimator(itemAnimator2);
                    this.I = false;
                }
                o();
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + cm.M(36.0f) + getPaddingTop() + ((int) getUnreadOnlyBannerHeight()), 1073741824));
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.K0.rewind();
        this.K0.addRoundRect(cm.M(9.0f), cm.M(9.0f), i - cm.M(9.0f), i2 - cm.M(9.0f), cm.M(16.0f), cm.M(16.0f), Path.Direction.CW);
    }

    @Override
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public void setAnimationIdicatorProgress(float f) {
        this.U = f;
        ev evVar = this.J;
        evVar.m1();
        evVar.invalidate();
        invalidate();
        rn4 rn4Var = this.N;
        if (rn4Var != null) {
            rn4Var.a(f);
        }
    }

    public void setBlurredBackground(hn0 hn0Var) {
        this.J0 = hn0Var;
        setBackground(hn0Var);
    }

    public void setDelegate(rn4 rn4Var) {
        this.N = rn4Var;
    }

    public void setExtraTabWidth(int i) {
        if (this.S != i) {
            this.S = i;
            requestLayout();
        }
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.s = true;
        ev evVar = this.J;
        evVar.m1();
        evVar.invalidate();
        this.M.f();
        invalidate();
        if (!this.n && this.H) {
            sr7.a0(ztc.w0).C1();
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList T0 = ep7.s1(ztc.w0).T0();
            int size = T0.size();
            for (int i = 0; i < size; i++) {
                ko7 ko7Var = (ko7) T0.get(i);
                boolean d = ko7Var.d();
                ArrayList<Integer> arrayList = tL_messages_updateDialogFiltersOrder.order;
                if (d) {
                    arrayList.add(0);
                } else {
                    arrayList.add(Integer.valueOf(ko7Var.a));
                }
            }
            ep7.s1(ztc.w0).q3();
            ConnectionsManager.getInstance(ztc.w0).sendRequest(tL_messages_updateDialogFiltersOrder, new hi2((byte) 0));
            this.H = false;
        }
    }

    public void g() {
    }
}
