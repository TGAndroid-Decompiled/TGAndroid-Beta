package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public class wkb extends FrameLayout implements as7, ptb {
    public boolean E;
    public boolean F;
    public PorterDuffColorFilter G;
    public int H;
    public jcb I;
    public byte J;
    public String K;
    public int L;
    public String[] M;
    public Runnable N;
    public long O;
    private Path P;
    private Path Q;
    public Paint R;
    public um S;
    public um T;
    public um U;
    public um V;
    public qx3 W;
    public final int a;
    public float a0;
    public final stb b;
    public Integer b0;
    public ukb c;
    public Integer c0;
    public beb d;
    public float d0;
    public tkb e;
    public um e0;
    public q30 f;
    public um f0;
    public um g0;
    public int h;
    public int n;
    public skb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public wkb(Context context, int i, os1 os1Var, stb stbVar) {
        super(context);
        this.h = 0;
        this.n = pl.M(10.0f);
        this.O = 0L;
        this.a = i;
        this.c = os1Var;
        this.b = stbVar;
        postDelayed(new ex0(i, (byte) 14), 260L);
    }

    public ny2 getPreviewDelegate() {
        skb skbVar = this.r;
        if (skbVar == null) {
            skb skbVar2 = new skb(this);
            this.r = skbVar2;
            return skbVar2;
        }
        return skbVar;
    }

    public final void b() {
        if (this.e == null) {
            this.P = new Path();
            this.Q = new Path();
            beb bebVar = new beb((byte) 2, getContext(), this);
            this.d = bebVar;
            k63 k63Var = k63.h;
            this.S = new um(bebVar, 120L, 350L, k63Var);
            this.T = new um(this.d, 150L, 600L, k63Var);
            new OvershootInterpolator(0.4f);
            this.U = new um(300L, this.d, k63Var);
            this.V = new um(300L, this.d, k63Var);
            this.e0 = new um(200L, this.d, k63Var);
            this.f0 = new um(350L, this.d, k63Var);
            this.g0 = new um(350L, this.d, k63Var);
            tkb tkbVar = new tkb(this, getContext());
            this.e = tkbVar;
            q30 q30Var = new q30(this, this, (byte) 16);
            this.f = q30Var;
            tkbVar.setAdapter(q30Var);
            getContext();
            w86 w86Var = new w86();
            w86Var.i1(0);
            this.e.setLayoutManager(w86Var);
            zd3 zd3Var = new zd3();
            zd3Var.n(45L);
            zd3Var.o = k63Var;
            this.e.setItemAnimator(zd3Var);
            uub.J(this.e, wtb.i6, this.b);
            tkb tkbVar2 = this.e;
            d99 d99Var = new d99(this, (byte) 18);
            tkbVar2.setOnItemClickListener(d99Var);
            this.e.setOnTouchListener(new f8(this, d99Var, (byte) 8));
            this.d.addView(this.e, sye.c(52.0f, -1));
            addView(this.d, sye.a(-1.0f, 66.66f, 80));
            ukb ukbVar = this.c;
            if (ukbVar != null) {
                ukbVar.d(new ql6(this, (byte) 16));
            }
        }
    }

    public final void c(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        int size;
        boolean z2;
        int M;
        float f3;
        float M2;
        ArrayList arrayList;
        ukb ukbVar = this.c;
        if (ukbVar != null && ukbVar.getEditField() != null) {
            qx3 qx3Var = this.W;
            if (qx3Var != null && qx3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                qx3 qx3Var2 = this.W;
                this.d0 = x + qx3Var2.n;
                this.a0 = qx3Var2.r;
            } else if (this.b0 != null && this.c0 != null) {
                this.d0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + pl.M(12.0f);
            }
        }
        int i = 0;
        if (this.s && !this.w && (arrayList = this.x) != null && !arrayList.isEmpty() && !this.y) {
            z = true;
        } else {
            z = false;
        }
        um umVar = this.S;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = umVar.e(false, f);
        um umVar2 = this.T;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float e2 = umVar2.e(false, f2);
        float e3 = this.e0.e(false, this.d0);
        if (e <= 0.0f && e2 <= 0.0f && !z) {
            this.d.setVisibility(8);
        }
        this.P.rewind();
        float left = this.e.getLeft();
        int left2 = this.e.getLeft();
        ArrayList arrayList2 = this.x;
        if (arrayList2 == null) {
            size = 0;
        } else {
            size = arrayList2.size();
        }
        float x2 = ep9.x(44.0f, size, left2);
        um umVar3 = this.g0;
        float f4 = umVar3.c;
        if (f4 <= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f5 = x2 - left;
        if (f5 > 0.0f) {
            f4 = umVar3.e(z2, f5);
        }
        float e4 = this.f0.e(z2, (left + x2) / 2.0f);
        ukb ukbVar2 = this.c;
        if (ukbVar2 != null && ukbVar2.getEditField() != null) {
            int i2 = this.h;
            if (i2 == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.a0) + pl.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i2 == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.a0) + pl.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f6 = f4 / 4.0f;
        float f7 = f4 / 2.0f;
        int max = (int) Math.max((this.d0 - Math.max(f6, Math.min(f7, pl.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(this.e.getPaddingLeft() - max, 0);
        }
        this.e.setTranslationX(((int) Math.max((e3 - Math.max(f6, Math.min(f7, pl.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (e4 - f7) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop();
        if (this.h == 0) {
            M = 0;
        } else {
            M = pl.M(6.66f);
        }
        float f8 = translationY + M;
        float min = Math.min(this.e.getTranslationX() + e4 + f7 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = this.e.getTranslationY() + this.e.getBottom();
        if (this.h == 0) {
            i = pl.M(6.66f);
        }
        float f9 = translationY2 - i;
        float min2 = Math.min(pl.M(9.0f), f7) * 2.0f;
        int i3 = this.h;
        if (i3 == 0) {
            RectF rectF = pl.P;
            f3 = 6.66f;
            float f10 = f9 - min2;
            float f11 = translationX + min2;
            rectF.set(translationX, f10, f11, f9);
            this.P.arcTo(rectF, 90.0f, 90.0f);
            float f12 = f8 + min2;
            rectF.set(translationX, f8, f11, f12);
            this.P.arcTo(rectF, -180.0f, 90.0f);
            float f13 = min - min2;
            rectF.set(f13, f8, min, f12);
            this.P.arcTo(rectF, -90.0f, 90.0f);
            rectF.set(f13, f10, min, f9);
            this.P.arcTo(rectF, 0.0f, 90.0f);
            this.P.lineTo(pl.M(8.66f) + e3, f9);
            this.P.lineTo(e3, pl.M(6.66f) + f9);
            this.P.lineTo(e3 - pl.M(8.66f), f9);
        } else {
            f3 = 6.66f;
            if (i3 == 1) {
                RectF rectF2 = pl.P;
                float f14 = min - min2;
                float f15 = f8 + min2;
                rectF2.set(f14, f8, min, f15);
                this.P.arcTo(rectF2, -90.0f, 90.0f);
                float f16 = f9 - min2;
                rectF2.set(f14, f16, min, f9);
                this.P.arcTo(rectF2, 0.0f, 90.0f);
                float f17 = min2 + translationX;
                rectF2.set(translationX, f16, f17, f9);
                this.P.arcTo(rectF2, 90.0f, 90.0f);
                rectF2.set(translationX, f8, f17, f15);
                this.P.arcTo(rectF2, -180.0f, 90.0f);
                this.P.lineTo(e3 - pl.M(8.66f), f8);
                this.P.lineTo(e3, f8 - pl.M(6.66f));
                this.P.lineTo(pl.M(8.66f) + e3, f8);
            }
        }
        this.P.close();
        if (this.R == null) {
            Paint paint = new Paint(1);
            this.R = paint;
            paint.setPathEffect(new CornerPathEffect(pl.M(2.0f)));
            this.R.setShadowLayer(pl.M(4.33f), 0.0f, pl.M(0.33333334f), 855638016);
            this.R.setColor(wtb.v0(wtb.tf, this.b));
        }
        if (e < 1.0f) {
            this.Q.rewind();
            if (this.h == 0) {
                M2 = pl.M(f3) + f9;
            } else {
                M2 = f8 - pl.M(f3);
            }
            double d = e3 - translationX;
            double d2 = M2 - f8;
            double d3 = e3 - min;
            double d4 = M2 - f9;
            this.Q.addCircle(e3, M2, ((float) Math.sqrt(Math.max(Math.max(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d), Math.pow(d2, 2.0d) + Math.pow(d3, 2.0d)), Math.max(Math.pow(d4, 2.0d) + Math.pow(d, 2.0d), Math.pow(d4, 2.0d) + Math.pow(d3, 2.0d))))) * e, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.Q);
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * e), 31);
        }
        canvas.drawPath(this.P, this.R);
        canvas.save();
        canvas.clipPath(this.P);
    }

    public int d() {
        return 2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.K2) {
            ArrayList arrayList = this.x;
            if (arrayList != null && !arrayList.isEmpty()) {
                e();
            }
        } else if (i == es7.l4 && this.e != null) {
            for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
                this.e.getChildAt(i3).invalidate();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        tkb tkbVar = this.e;
        if (tkbVar == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.g0.c;
        float f2 = this.f0.c;
        RectF rectF = pl.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + tkbVar.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
        rectF.offset(this.d.getX(), this.d.getY());
        if (this.s && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            motionEvent.setAction(3);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        jcb jcbVar = this.I;
        if (jcbVar != null) {
            pl.r(jcbVar);
        }
        jcb jcbVar2 = new jcb(this, (byte) 14);
        this.I = jcbVar2;
        pl.f3(jcbVar2, 16L);
    }

    public final void f() {
        jcb jcbVar = this.I;
        if (jcbVar != null) {
            pl.r(jcbVar);
            this.I = null;
        }
        this.s = false;
        this.w = true;
        beb bebVar = this.d;
        if (bebVar != null) {
            bebVar.invalidate();
        }
    }

    public final boolean g(d99 d99Var, MotionEvent motionEvent) {
        return py2.e().i(motionEvent, this.e, d99Var, getPreviewDelegate(), this.b);
    }

    public ukb getDelegate() {
        return this.c;
    }

    public int getDirection() {
        return this.h;
    }

    @Override
    public final boolean isShown() {
        return this.s;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.e().b(this, es7.l4);
        es7.f(this.a).b(this, es7.K2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.e().n(this, es7.l4);
        es7.f(this.a).n(this, es7.K2);
    }

    public void setDelegate(ukb ukbVar) {
        this.c = ukbVar;
    }

    public void setDirection(int i) {
        if (this.h != i) {
            this.h = i;
            requestLayout();
        }
    }

    public void setHorizontalPadding(int i) {
        this.n = i;
    }

    @Override
    public final void updateColors() {
        Paint paint = this.R;
        stb stbVar = this.b;
        if (paint != null) {
            paint.setColor(wtb.v0(wtb.tf, stbVar));
        }
        int v0 = wtb.v0(wtb.tf, stbVar);
        if (this.G == null || this.H != v0) {
            this.H = v0;
            this.G = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = wtb.E4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.G;
            if (colorFilter != porterDuffColorFilter) {
                wtb.E4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = wtb.F4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.G;
            if (colorFilter2 != porterDuffColorFilter2) {
                wtb.F4.setColorFilter(porterDuffColorFilter2);
            }
        }
        beb bebVar = this.d;
        if (bebVar != null) {
            bebVar.invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
