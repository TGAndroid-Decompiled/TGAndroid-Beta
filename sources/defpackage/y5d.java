package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public class y5d extends FrameLayout implements e8c {
    public static final int x0 = 0;
    public x5d H;
    public final int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public float O;
    public int P;
    public int Q;
    public int R;
    public final GradientDrawable S;
    public int T;
    public int U;
    public int V;
    public int W;
    public float a;
    public int a0;
    public eyc b;
    public int b0;
    public final TextPaint c;
    public boolean c0;
    public final TextPaint d;
    public float d0;
    public final TextPaint e;
    public final m93 e0;
    public final Paint f;
    public final SparseIntArray f0;
    public final SparseIntArray g0;
    public final ArrayList h;
    public final SparseIntArray h0;
    public final SparseIntArray i0;
    public float j0;
    public int k0;
    public int l0;
    public final l3b m0;
    public boolean n;
    public final h8c n0;
    public ValueAnimator o0;
    public eyc p0;
    public boolean q0;
    public int r;
    public m76 r0;
    public boolean s;
    public u5d s0;
    public float t0;
    public final Paint u0;
    public boolean v0;
    public final bea w;
    public io0 w0;
    public final dk2 x;
    public final ta2 y;

    public y5d(int i, h8c h8cVar, Context context, boolean z) {
        super(context);
        float f;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        this.a = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.e = textPaint3;
        this.f = new Paint(1);
        this.h = new ArrayList();
        this.r = 16;
        this.K = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.T = l8c.pi;
        this.U = l8c.oi;
        this.V = l8c.ni;
        this.W = l8c.qi;
        this.a0 = l8c.m8;
        this.e0 = m93.h;
        this.f0 = new SparseIntArray(5);
        this.g0 = new SparseIntArray(5);
        this.h0 = new SparseIntArray(5);
        this.i0 = new SparseIntArray(5);
        this.m0 = new l3b(this, (byte) 15);
        this.u0 = new Paint(1);
        this.n0 = h8cVar;
        this.I = i;
        dg9.p(textPaint2, cn.M(13.0f));
        if (i != 9 && i != 10 && i != -2) {
            f = 15.0f;
        } else {
            f = 14.0f;
        }
        dg9.p(textPaint, cn.M(f));
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(cn.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.S = gradientDrawable;
        gradientDrawable.setColor(l8c.u0(this.T, h8cVar));
        if (i == -2) {
            float O = cn.O(13.0f);
            z2 = true;
            gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
            i2 = 3;
        } else {
            z2 = true;
            float O2 = cn.O(3.0f);
            i2 = 3;
            gradientDrawable.setCornerRadii(new float[]{O2, O2, O2, O2, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        setHorizontalScrollBarEnabled(false);
        bea beaVar = new bea((byte) 8, context, this);
        this.w = beaVar;
        beaVar.setOverScrollMode(2);
        if (z) {
            beaVar.setItemAnimator(null);
        } else {
            ((th3) beaVar.getItemAnimator()).C = false;
        }
        if (i == -2) {
            beaVar.setSelectorType(9);
            beaVar.setSelectorRadius(6);
        } else {
            if (i == 10) {
                i3 = 9;
            } else {
                i3 = i;
            }
            beaVar.setSelectorType(i3);
            if (i == i2) {
                beaVar.setSelectorRadius(0);
            } else {
                beaVar.setSelectorRadius(6);
            }
        }
        n9c.l(beaVar, 20, this.W, h8cVar);
        dk2 dk2Var = new dk2((ViewGroup) this, (byte) 9);
        this.x = dk2Var;
        beaVar.setLayoutManager(dk2Var);
        beaVar.setPadding(cn.M(7.0f), 0, cn.M(7.0f), 0);
        beaVar.setClipToPadding(false);
        beaVar.setDrawSelectorBehind(z2);
        ta2 ta2Var = new ta2(this, context, (byte) 17);
        this.y = ta2Var;
        ta2Var.C(z);
        beaVar.setAdapter(ta2Var);
        beaVar.setOnItemClickListener(new s5d(this));
        beaVar.setOnItemLongClickListener(new s5d(this));
        beaVar.setOnScrollListener(new ucb(this, (byte) 15));
        if (i != 9) {
            if (i == 10) {
                i5 = 1;
                i4 = -1;
            } else {
                addView(beaVar, mgf.c(-1.0f, -1));
                return;
            }
        } else {
            i4 = -1;
            i5 = 1;
        }
        addView(beaVar, mgf.e(-2, i4, i5));
    }

    public final void a(int i, CharSequence charSequence) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size == 0 && this.K == -1) {
            this.K = i;
        }
        this.f0.put(size, i);
        this.g0.put(i, size);
        int i2 = this.K;
        if (i2 != -1 && i2 == i) {
            this.J = size;
        }
        ?? obj = new Object();
        obj.a = i;
        obj.b = charSequence;
        int i3 = this.L;
        this.L = dg9.w(this.r << 1, obj.a(this.c), i3);
        arrayList.add(obj);
    }

    public final void b() {
        this.y.f();
        if (this.v0) {
            requestLayout();
        }
    }

    public final void c(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        this.c0 = z;
        int i = 0;
        bea beaVar = this.w;
        float f7 = 1.0f;
        if (z2) {
            while (i < beaVar.getChildCount()) {
                ViewPropertyAnimator animate = beaVar.getChildAt(i).animate();
                if (z) {
                    f4 = 0.0f;
                } else {
                    f4 = 1.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f4);
                if (z) {
                    f5 = 0.0f;
                } else {
                    f5 = 1.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f5);
                if (z) {
                    f6 = 0.0f;
                } else {
                    f6 = 1.0f;
                }
                scaleX.scaleY(f6).setInterpolator(m93.f).setDuration(220L).start();
                i++;
            }
        } else {
            while (i < beaVar.getChildCount()) {
                View childAt = beaVar.getChildAt(i);
                if (z) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                childAt.setScaleX(f);
                if (z) {
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f;
                }
                childAt.setScaleY(f2);
                if (z) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                childAt.setAlpha(f3);
                i++;
            }
            if (!z) {
                f7 = 0.0f;
            }
            this.d0 = f7;
        }
        invalidate();
    }

    public final void d() {
        this.h.clear();
        this.f0.clear();
        this.g0.clear();
        this.h0.clear();
        this.i0.clear();
        this.L = 0;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vp9 N;
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        boolean drawChild = super.drawChild(canvas, view, j);
        bea beaVar = this.w;
        if (view == beaVar) {
            int measuredHeight = getMeasuredHeight();
            boolean z = this.c0;
            float f = this.d0;
            if (z) {
                if (f != 1.0f) {
                    float f2 = f + 0.1f;
                    this.d0 = f2;
                    if (f2 > 1.0f) {
                        this.d0 = 1.0f;
                    }
                    invalidate();
                }
            } else if (f != 0.0f) {
                float f3 = f - 0.12f;
                this.d0 = f3;
                if (f3 < 0.0f) {
                    this.d0 = 0.0f;
                }
                invalidate();
            }
            int alpha = (int) (beaVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.S;
            gradientDrawable.setAlpha(alpha);
            int i5 = 0;
            if (!this.N && this.P == -1) {
                vp9 N2 = beaVar.N(this.J);
                if (N2 != null) {
                    w5d w5dVar = (w5d) N2.a;
                    i3 = w5dVar.b;
                    M = (int) (w5dVar.getX() + ((w5dVar.getMeasuredWidth() - i3) / 2));
                    int i6 = i3;
                    i5 = M;
                    i4 = i6;
                }
                i4 = 0;
            } else {
                int K0 = this.x.K0();
                if (K0 != -1 && (N = beaVar.N(K0)) != null) {
                    if (this.N) {
                        i = this.k0;
                        i2 = this.J;
                    } else {
                        i = this.J;
                        i2 = this.P;
                    }
                    SparseIntArray sparseIntArray = this.i0;
                    int i7 = sparseIntArray.get(i);
                    int i8 = sparseIntArray.get(i2);
                    SparseIntArray sparseIntArray2 = this.h0;
                    int i9 = sparseIntArray2.get(i);
                    int i10 = sparseIntArray2.get(i2);
                    if (this.M != 0) {
                        M = cn.M(this.r) + ((int) (((i8 - i7) * this.O) + i7));
                    } else {
                        M = cn.M(this.r) + (((int) (((i8 - i7) * this.O) + i7)) - (sparseIntArray.get(K0) - N.a.getLeft()));
                    }
                    i3 = (int) (((i10 - i9) * this.O) + i9);
                    int i62 = i3;
                    i5 = M;
                    i4 = i62;
                }
                i4 = 0;
            }
            int x = (int) (beaVar.getX() + i5);
            if (i4 != 0) {
                int i11 = this.I;
                if (i11 != 9 && i11 != 10) {
                    float f4 = x;
                    float f5 = i4;
                    this.t0 = f5;
                    float f6 = this.a;
                    if (f6 != 1.0f) {
                        x = (int) cn.V1(f4, f4, f6);
                        i4 = (int) cn.V1(this.t0, f5, this.a);
                    }
                    if (i11 == -2) {
                        float f7 = this.M / 2.0f;
                        int M2 = (measuredHeight / 2) - cn.M(14.0f);
                        gradientDrawable.setBounds((int) ((x - cn.M(12.5f)) - f7), M2, (int) (cn.M(12.5f) + x + i4 + f7), cn.M(28.0f) + M2);
                        gradientDrawable.setAlpha(31);
                        gradientDrawable.draw(canvas);
                        return drawChild;
                    }
                    gradientDrawable.setBounds(x, (int) ((this.d0 * Math.round(cn.p * 4.0f)) + (measuredHeight - Math.round(cn.p * 4.0f))), i4 + x, (int) ((this.d0 * Math.round(cn.p * 4.0f)) + measuredHeight));
                    gradientDrawable.draw(canvas);
                    return drawChild;
                }
                int q1 = l8c.q1(0.15f, this.c.getColor());
                Paint paint = this.u0;
                paint.setColor(q1);
                float f8 = measuredHeight / 2.0f;
                RectF rectF = cn.P;
                float M3 = cn.M(26.0f) / 2.0f;
                rectF.set(x - cn.M(12.0f), f8 - M3, cn.M(12.0f) + x + i4, f8 + M3);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            }
        }
        return drawChild;
    }

    public final void e(int i) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty() && this.R != i && i >= 0 && i < arrayList.size()) {
            this.R = i;
            bea beaVar = this.w;
            if (beaVar.getVisibility() != 8 && beaVar.getMeasuredWidth() != 0) {
                beaVar.E0(i);
            } else {
                cn.h3(new byc(this, i, (byte) 1), 100L);
            }
        }
    }

    public final void f(int i, int i2) {
        boolean z;
        int i3 = this.J;
        if (i3 < i2) {
            z = true;
        } else {
            z = false;
        }
        this.R = -1;
        this.k0 = i3;
        this.l0 = this.K;
        x5d x5dVar = this.H;
        if (x5dVar != null) {
            x5dVar.I();
        }
        this.J = i2;
        this.K = i;
        ValueAnimator valueAnimator = this.o0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.N) {
            this.N = false;
        }
        this.j0 = 0.0f;
        this.O = 0.0f;
        this.N = true;
        setEnabled(false);
        x5d x5dVar2 = this.H;
        if (x5dVar2 != null) {
            x5dVar2.d(i2, z);
        }
        e(this.J);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o0 = ofFloat;
        ofFloat.addUpdateListener(new usb(this, (byte) 21));
        this.o0.setDuration(250L);
        this.o0.setInterpolator(m93.f);
        this.o0.addListener(new qib(this, (byte) 27));
        this.o0.start();
    }

    public void g(float f, int i, int i2) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        this.J = i;
        SparseIntArray sparseIntArray = this.f0;
        this.K = sparseIntArray.get(i);
        if (f > 0.0f) {
            x5d x5dVar = this.H;
            if (x5dVar != null) {
                x5dVar.I();
            }
            this.P = i2;
            this.Q = sparseIntArray.get(i2);
        } else {
            this.P = -1;
            this.Q = -1;
        }
        this.O = f;
        this.w.n1();
        invalidate();
        e(i);
        if (f >= 1.0f) {
            this.P = -1;
            this.Q = -1;
            this.J = i2;
            this.K = sparseIntArray.get(i2);
        }
        x5d x5dVar2 = this.H;
        if (x5dVar2 != null) {
            x5dVar2.e();
        }
    }

    public float getAnimatingIndicatorProgress() {
        return this.O;
    }

    public int getCurrentPosition() {
        return this.J;
    }

    public int getCurrentTabId() {
        return this.K;
    }

    public int getFirstTabId() {
        return this.f0.get(0, 0);
    }

    public int getPreviousPosition() {
        return this.k0;
    }

    public Drawable getSelectorDrawable() {
        return this.S;
    }

    public uo9 getTabsContainer() {
        return this.w;
    }

    public final void h(float f, int i) {
        int i2 = this.g0.get(i, -1);
        if (i2 >= 0) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            if (f > 0.0f) {
                this.P = i2;
                this.Q = i;
            } else {
                this.P = -1;
                this.Q = -1;
            }
            this.O = f;
            this.w.n1();
            invalidate();
            e(i2);
            if (f >= 1.0f) {
                this.P = -1;
                this.Q = -1;
                this.J = i2;
                this.K = i;
            }
        }
    }

    public final void i(int i, int i2, int i3, int i4, int i5) {
        this.T = i;
        this.U = i2;
        this.V = i3;
        this.W = i4;
        this.a0 = i5;
        this.S.setColor(l8c.u0(i, this.n0));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.b0 != i5) {
            this.b0 = i5;
            this.R = -1;
            if (this.N) {
                cn.r(this.m0);
                this.N = false;
                setEnabled(true);
                x5d x5dVar = this.H;
                if (x5dVar != null) {
                    x5dVar.a(1.0f);
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int w;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        boolean z = this.v0;
        ArrayList arrayList = this.h;
        if (z) {
            if (arrayList.isEmpty()) {
                w = 0;
            } else {
                w = dg9.w(7.0f, cn.M(7.0f) + this.L, paddingRight);
            }
            if (View.MeasureSpec.getMode(i) != 0) {
                w = Math.min(w, View.MeasureSpec.getSize(i));
            }
            i = View.MeasureSpec.makeMeasureSpec(w, 1073741824);
        }
        if (!arrayList.isEmpty()) {
            int size = ((View.MeasureSpec.getSize(i) - paddingRight) - cn.M(7.0f)) - cn.M(7.0f);
            int i5 = this.M;
            if (arrayList.size() != 1 && (i4 = this.I) != 9 && i4 != 10) {
                int i6 = this.L;
                if (i6 < size) {
                    i3 = (size - i6) / arrayList.size();
                } else {
                    i3 = 0;
                }
                this.M = i3;
            } else {
                this.M = 0;
                i3 = 0;
            }
            if (i5 != i3) {
                this.s = true;
                this.y.f();
                this.s = false;
            }
            SparseIntArray sparseIntArray = this.i0;
            sparseIntArray.clear();
            SparseIntArray sparseIntArray2 = this.h0;
            sparseIntArray2.clear();
            int M = cn.M(7.0f);
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                int a = ((v5d) arrayList.get(i7)).a(this.c);
                sparseIntArray2.put(i7, a);
                sparseIntArray.put(i7, (this.M / 2) + M);
                M += cn.M(this.r << 1) + a + this.M;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.s) {
            return;
        }
        super.requestLayout();
    }

    public void setAnimationIdicatorProgress(float f) {
        this.O = f;
        this.w.n1();
        invalidate();
        x5d x5dVar = this.H;
        if (x5dVar != null) {
            x5dVar.a(f);
        }
    }

    public void setBlurredBackground(io0 io0Var) {
        this.w0 = io0Var;
        setBackground(io0Var);
    }

    public void setDelegate(x5d x5dVar) {
        this.H = x5dVar;
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.w.n1();
        invalidate();
    }

    public void setOnTabLongClick(eyc eycVar) {
        this.b = eycVar;
    }

    public void setPreTabClick(eyc eycVar) {
        this.p0 = eycVar;
    }

    public void setReordering(boolean z) {
        bea beaVar;
        if (this.q0 == z) {
            return;
        }
        this.q0 = z;
        if (z && this.r0 == null) {
            this.r0 = new m76(new k40(this, (byte) 9));
        }
        if (this.q0 && this.s0 == null) {
            u5d u5dVar = new u5d(this);
            this.s0 = u5dVar;
            u5dVar.m = false;
            u5dVar.C = false;
            u5dVar.o(m93.h);
            this.s0.n(350L);
        }
        m76 m76Var = this.r0;
        u5d u5dVar2 = null;
        bea beaVar2 = this.w;
        if (m76Var != null) {
            if (z) {
                beaVar = beaVar2;
            } else {
                beaVar = null;
            }
            m76Var.h(beaVar);
        }
        if (z) {
            u5dVar2 = this.s0;
        }
        beaVar2.setItemAnimator(u5dVar2);
        cn.e0(beaVar2, new va((byte) 9, this, z));
    }

    public void setWrapContent(boolean z) {
        if (this.v0 == z) {
            return;
        }
        this.v0 = z;
        requestLayout();
    }

    @Override
    public final void updateColors() {
        io0 io0Var = this.w0;
        if (io0Var != null) {
            io0Var.updateColors();
        }
        GradientDrawable gradientDrawable = this.S;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(l8c.u0(this.T, this.n0));
        }
        bea beaVar = this.w;
        if (beaVar != null) {
            beaVar.n1();
            beaVar.invalidate();
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
