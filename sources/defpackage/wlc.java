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
public class wlc extends FrameLayout implements tqb {
    public static final int t0 = 0;
    public vlc E;
    public final int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public boolean K;
    public float L;
    public int M;
    public int N;
    public int O;
    public final GradientDrawable P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public float a;
    public float a0;
    public lfc b;
    public final r53 b0;
    public final TextPaint c;
    public final SparseIntArray c0;
    public final TextPaint d;
    public final SparseIntArray d0;
    public final TextPaint e;
    public final SparseIntArray e0;
    public final Paint f;
    public final SparseIntArray f0;
    public float g0;
    public final ArrayList h;
    public int h0;
    public int i0;
    public final mpa j0;
    public final wqb k0;
    public ValueAnimator l0;
    public lfc m0;
    public boolean n;
    public boolean n0;
    public hw5 o0;
    public slc p0;
    public float q0;
    public int r;
    public final Paint r0;
    public boolean s;
    public jm0 s0;
    public final az9 w;
    public final ug2 x;
    public final s30 y;

    public wlc(int i, wqb wqbVar, Context context, boolean z) {
        super(context);
        float f;
        int i2;
        int i3;
        int i4;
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
        this.H = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.Q = brb.xi;
        this.R = brb.wi;
        this.S = brb.vi;
        this.T = brb.yi;
        this.U = brb.s8;
        this.b0 = r53.h;
        this.c0 = new SparseIntArray(5);
        this.d0 = new SparseIntArray(5);
        this.e0 = new SparseIntArray(5);
        this.f0 = new SparseIntArray(5);
        this.j0 = new mpa(this, (byte) 13);
        this.r0 = new Paint(1);
        this.k0 = wqbVar;
        this.F = i;
        mk9.p(textPaint2, hm.L(13.0f));
        if (i != 9 && i != 10 && i != -2) {
            f = 15.0f;
        } else {
            f = 14.0f;
        }
        mk9.p(textPaint, hm.L(f));
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(hm.L(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.P = gradientDrawable;
        gradientDrawable.setColor(brb.v0(this.Q, wqbVar));
        if (i == -2) {
            float N = hm.N(13.0f);
            gradientDrawable.setCornerRadii(new float[]{N, N, N, N, N, N, N, N});
        } else {
            float N2 = hm.N(3.0f);
            gradientDrawable.setCornerRadii(new float[]{N2, N2, N2, N2, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        setHorizontalScrollBarEnabled(false);
        az9 az9Var = new az9((byte) 7, context, this);
        this.w = az9Var;
        az9Var.setOverScrollMode(2);
        if (z) {
            az9Var.setItemAnimator(null);
        } else {
            ((hd3) az9Var.getItemAnimator()).C = false;
        }
        if (i == -2) {
            az9Var.setSelectorType(9);
            az9Var.setSelectorRadius(6);
        } else {
            if (i == 10) {
                i2 = 9;
            } else {
                i2 = i;
            }
            az9Var.setSelectorType(i2);
            if (i == 3) {
                az9Var.setSelectorRadius(0);
            } else {
                az9Var.setSelectorRadius(6);
            }
        }
        asb.l(az9Var, 20, this.T, wqbVar);
        ug2 ug2Var = new ug2((ViewGroup) this, (byte) 9);
        this.x = ug2Var;
        az9Var.setLayoutManager(ug2Var);
        az9Var.setPadding(hm.L(7.0f), 0, hm.L(7.0f), 0);
        az9Var.setClipToPadding(false);
        az9Var.setDrawSelectorBehind(true);
        s30 s30Var = new s30(this, context, (byte) 18);
        this.y = s30Var;
        s30Var.C(z);
        az9Var.setAdapter(s30Var);
        az9Var.setOnItemClickListener(new qlc(this));
        az9Var.setOnItemLongClickListener(new qlc(this));
        az9Var.setOnScrollListener(new c7b(this, (byte) 9));
        if (i != 9) {
            if (i == 10) {
                i4 = 1;
                i3 = -1;
            } else {
                addView(az9Var, dve.c(-1.0f, -1));
                return;
            }
        } else {
            i3 = -1;
            i4 = 1;
        }
        addView(az9Var, dve.e(-2, i3, i4));
    }

    public final void a(int i, CharSequence charSequence) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size == 0 && this.H == -1) {
            this.H = i;
        }
        this.c0.put(size, i);
        this.d0.put(i, size);
        int i2 = this.H;
        if (i2 != -1 && i2 == i) {
            this.G = size;
        }
        ?? obj = new Object();
        obj.a = i;
        obj.b = charSequence;
        int i3 = this.I;
        this.I = mk9.w(this.r << 1, obj.a(this.c), i3);
        arrayList.add(obj);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        this.W = z;
        int i = 0;
        az9 az9Var = this.w;
        float f7 = 1.0f;
        if (z2) {
            while (i < az9Var.getChildCount()) {
                ViewPropertyAnimator animate = az9Var.getChildAt(i).animate();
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
                scaleX.scaleY(f6).setInterpolator(r53.f).setDuration(220L).start();
                i++;
            }
        } else {
            while (i < az9Var.getChildCount()) {
                View childAt = az9Var.getChildAt(i);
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
            this.a0 = f7;
        }
        invalidate();
    }

    public final void c() {
        this.h.clear();
        this.c0.clear();
        this.d0.clear();
        this.e0.clear();
        this.f0.clear();
        this.I = 0;
    }

    public final void d(int i) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty() && this.O != i && i >= 0 && i < arrayList.size()) {
            this.O = i;
            az9 az9Var = this.w;
            if (az9Var.getVisibility() != 8 && az9Var.getMeasuredWidth() != 0) {
                az9Var.A0(i);
            } else {
                hm.d3(new rg7(this, i, (byte) 25), 100L);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xa9 L;
        int i;
        int i2;
        int L2;
        int i3;
        int i4;
        boolean drawChild = super.drawChild(canvas, view, j);
        az9 az9Var = this.w;
        if (view == az9Var) {
            int measuredHeight = getMeasuredHeight();
            boolean z = this.W;
            float f = this.a0;
            if (z) {
                if (f != 1.0f) {
                    float f2 = f + 0.1f;
                    this.a0 = f2;
                    if (f2 > 1.0f) {
                        this.a0 = 1.0f;
                    }
                    invalidate();
                }
            } else if (f != 0.0f) {
                float f3 = f - 0.12f;
                this.a0 = f3;
                if (f3 < 0.0f) {
                    this.a0 = 0.0f;
                }
                invalidate();
            }
            int alpha = (int) (az9Var.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.P;
            gradientDrawable.setAlpha(alpha);
            int i5 = 0;
            if (!this.K && this.M == -1) {
                xa9 L3 = az9Var.L(this.G);
                if (L3 != null) {
                    ulc ulcVar = (ulc) L3.a;
                    i3 = ulcVar.b;
                    L2 = (int) (ulcVar.getX() + ((ulcVar.getMeasuredWidth() - i3) / 2));
                    int i6 = i3;
                    i5 = L2;
                    i4 = i6;
                }
                i4 = 0;
            } else {
                int K0 = this.x.K0();
                if (K0 != -1 && (L = az9Var.L(K0)) != null) {
                    if (this.K) {
                        i = this.h0;
                        i2 = this.G;
                    } else {
                        i = this.G;
                        i2 = this.M;
                    }
                    SparseIntArray sparseIntArray = this.f0;
                    int i7 = sparseIntArray.get(i);
                    int i8 = sparseIntArray.get(i2);
                    SparseIntArray sparseIntArray2 = this.e0;
                    int i9 = sparseIntArray2.get(i);
                    int i10 = sparseIntArray2.get(i2);
                    if (this.J != 0) {
                        L2 = hm.L(this.r) + ((int) (((i8 - i7) * this.L) + i7));
                    } else {
                        L2 = hm.L(this.r) + (((int) (((i8 - i7) * this.L) + i7)) - (sparseIntArray.get(K0) - L.a.getLeft()));
                    }
                    i3 = (int) (((i10 - i9) * this.L) + i9);
                    int i62 = i3;
                    i5 = L2;
                    i4 = i62;
                }
                i4 = 0;
            }
            int x = (int) (az9Var.getX() + i5);
            if (i4 != 0) {
                int i11 = this.F;
                if (i11 != 9 && i11 != 10) {
                    float f4 = x;
                    float f5 = i4;
                    this.q0 = f5;
                    float f6 = this.a;
                    if (f6 != 1.0f) {
                        x = (int) hm.R1(f4, f4, f6);
                        i4 = (int) hm.R1(this.q0, f5, this.a);
                    }
                    if (i11 == -2) {
                        float f7 = this.J / 2.0f;
                        int L4 = (measuredHeight / 2) - hm.L(14.0f);
                        gradientDrawable.setBounds((int) ((x - hm.L(12.5f)) - f7), L4, (int) (hm.L(12.5f) + x + i4 + f7), hm.L(28.0f) + L4);
                        gradientDrawable.setAlpha(31);
                        gradientDrawable.draw(canvas);
                        return drawChild;
                    }
                    gradientDrawable.setBounds(x, (int) ((this.a0 * Math.round(hm.p * 4.0f)) + (measuredHeight - Math.round(hm.p * 4.0f))), i4 + x, (int) ((this.a0 * Math.round(hm.p * 4.0f)) + measuredHeight));
                    gradientDrawable.draw(canvas);
                    return drawChild;
                }
                int p1 = brb.p1(0.15f, this.c.getColor());
                Paint paint = this.r0;
                paint.setColor(p1);
                float f8 = measuredHeight / 2.0f;
                RectF rectF = hm.P;
                float L5 = hm.L(26.0f) / 2.0f;
                rectF.set(x - hm.L(12.0f), f8 - L5, hm.L(12.0f) + x + i4, f8 + L5);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            }
        }
        return drawChild;
    }

    public final void e(int i, int i2) {
        boolean z;
        int i3 = this.G;
        if (i3 < i2) {
            z = true;
        } else {
            z = false;
        }
        this.O = -1;
        this.h0 = i3;
        this.i0 = this.H;
        vlc vlcVar = this.E;
        if (vlcVar != null) {
            vlcVar.V();
        }
        this.G = i2;
        this.H = i;
        ValueAnimator valueAnimator = this.l0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.K) {
            this.K = false;
        }
        this.g0 = 0.0f;
        this.L = 0.0f;
        this.K = true;
        setEnabled(false);
        vlc vlcVar2 = this.E;
        if (vlcVar2 != null) {
            vlcVar2.c(i2, z);
        }
        d(this.G);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l0 = ofFloat;
        ofFloat.addUpdateListener(new w1c(this, (byte) 8));
        this.l0.setDuration(250L);
        this.l0.setInterpolator(r53.f);
        this.l0.addListener(new ocb(this, (byte) 18));
        this.l0.start();
    }

    public void f(float f, int i, int i2) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        this.G = i;
        SparseIntArray sparseIntArray = this.c0;
        this.H = sparseIntArray.get(i);
        if (f > 0.0f) {
            vlc vlcVar = this.E;
            if (vlcVar != null) {
                vlcVar.V();
            }
            this.M = i2;
            this.N = sparseIntArray.get(i2);
        } else {
            this.M = -1;
            this.N = -1;
        }
        this.L = f;
        this.w.j1();
        invalidate();
        d(i);
        if (f >= 1.0f) {
            this.M = -1;
            this.N = -1;
            this.G = i2;
            this.H = sparseIntArray.get(i2);
        }
        vlc vlcVar2 = this.E;
        if (vlcVar2 != null) {
            vlcVar2.d();
        }
    }

    public final void g(float f, int i) {
        int i2 = this.d0.get(i, -1);
        if (i2 >= 0) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            if (f > 0.0f) {
                this.M = i2;
                this.N = i;
            } else {
                this.M = -1;
                this.N = -1;
            }
            this.L = f;
            this.w.j1();
            invalidate();
            d(i2);
            if (f >= 1.0f) {
                this.M = -1;
                this.N = -1;
                this.G = i2;
                this.H = i;
            }
        }
    }

    public float getAnimatingIndicatorProgress() {
        return this.L;
    }

    public int getCurrentPosition() {
        return this.G;
    }

    public int getCurrentTabId() {
        return this.H;
    }

    public int getFirstTabId() {
        return this.c0.get(0, 0);
    }

    public int getPreviousPosition() {
        return this.h0;
    }

    public Drawable getSelectorDrawable() {
        return this.P;
    }

    public u99 getTabsContainer() {
        return this.w;
    }

    public final void h(int i, int i2, int i3, int i4, int i5) {
        this.Q = i;
        this.R = i2;
        this.S = i3;
        this.T = i4;
        this.U = i5;
        this.P.setColor(brb.v0(i, this.k0));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.V != i5) {
            this.V = i5;
            this.O = -1;
            if (this.K) {
                hm.r(this.j0);
                this.K = false;
                setEnabled(true);
                vlc vlcVar = this.E;
                if (vlcVar != null) {
                    vlcVar.a(1.0f);
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            int size = (View.MeasureSpec.getSize(i) - hm.L(7.0f)) - hm.L(7.0f);
            int i5 = this.J;
            if (arrayList.size() != 1 && (i4 = this.F) != 9 && i4 != 10) {
                int i6 = this.I;
                if (i6 < size) {
                    i3 = (size - i6) / arrayList.size();
                } else {
                    i3 = 0;
                }
                this.J = i3;
            } else {
                this.J = 0;
                i3 = 0;
            }
            if (i5 != i3) {
                this.s = true;
                this.y.f();
                this.s = false;
            }
            SparseIntArray sparseIntArray = this.f0;
            sparseIntArray.clear();
            SparseIntArray sparseIntArray2 = this.e0;
            sparseIntArray2.clear();
            int L = hm.L(7.0f);
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                int a = ((tlc) arrayList.get(i7)).a(this.c);
                sparseIntArray2.put(i7, a);
                sparseIntArray.put(i7, (this.J / 2) + L);
                L += hm.L(this.r << 1) + a + this.J;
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
        this.L = f;
        this.w.j1();
        invalidate();
        vlc vlcVar = this.E;
        if (vlcVar != null) {
            vlcVar.a(f);
        }
    }

    public void setBlurredBackground(jm0 jm0Var) {
        this.s0 = jm0Var;
        setBackground(jm0Var);
    }

    public void setDelegate(vlc vlcVar) {
        this.E = vlcVar;
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.w.j1();
        invalidate();
    }

    public void setOnTabLongClick(lfc lfcVar) {
        this.b = lfcVar;
    }

    public void setPreTabClick(lfc lfcVar) {
        this.m0 = lfcVar;
    }

    public void setReordering(boolean z) {
        az9 az9Var;
        if (this.n0 == z) {
            return;
        }
        this.n0 = z;
        if (z && this.o0 == null) {
            this.o0 = new hw5(new r20(this, (byte) 9));
        }
        if (this.n0 && this.p0 == null) {
            slc slcVar = new slc(this);
            this.p0 = slcVar;
            slcVar.m = false;
            slcVar.C = false;
            slcVar.o(r53.h);
            this.p0.n(350L);
        }
        hw5 hw5Var = this.o0;
        slc slcVar2 = null;
        az9 az9Var2 = this.w;
        if (hw5Var != null) {
            if (z) {
                az9Var = az9Var2;
            } else {
                az9Var = null;
            }
            hw5Var.h(az9Var);
        }
        if (z) {
            slcVar2 = this.p0;
        }
        az9Var2.setItemAnimator(slcVar2);
        hm.d0(az9Var2, new sa((byte) 8, this, z));
    }

    @Override
    public final void updateColors() {
        jm0 jm0Var = this.s0;
        if (jm0Var != null) {
            jm0Var.updateColors();
        }
        GradientDrawable gradientDrawable = this.P;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(brb.v0(this.Q, this.k0));
        }
        az9 az9Var = this.w;
        if (az9Var != null) {
            az9Var.j1();
            az9Var.invalidate();
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
