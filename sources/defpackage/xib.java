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
public class xib extends FrameLayout implements hq7, qrb {
    public boolean E;
    public boolean F;
    public PorterDuffColorFilter G;
    public int H;
    public qbb I;
    public byte J;
    public String K;
    public int L;
    public String[] M;
    public Runnable N;
    public long O;
    private Path P;
    private Path Q;
    public Paint R;
    public mm S;
    public mm T;
    public mm U;
    public mm V;
    public yv3 W;
    public final int a;
    public float a0;
    public final trb b;
    public Integer b0;
    public vib c;
    public Integer c0;
    public ecb d;
    public float d0;
    public uib e;
    public mm e0;
    public s20 f;
    public mm f0;
    public mm g0;
    public int h;
    public int n;
    public tib r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public xib(Context context, int i, pr1 pr1Var, trb trbVar) {
        super(context);
        this.h = 0;
        this.n = hl.M(10.0f);
        this.O = 0L;
        this.a = i;
        this.c = pr1Var;
        this.b = trbVar;
        postDelayed(new gw0(i, (byte) 14), 260L);
    }

    public ax2 getPreviewDelegate() {
        tib tibVar = this.r;
        if (tibVar == null) {
            tib tibVar2 = new tib(this);
            this.r = tibVar2;
            return tibVar2;
        }
        return tibVar;
    }

    public final void b() {
        if (this.e == null) {
            this.P = new Path();
            this.Q = new Path();
            ecb ecbVar = new ecb((byte) 2, getContext(), this);
            this.d = ecbVar;
            v43 v43Var = v43.h;
            this.S = new mm(ecbVar, 120L, 350L, v43Var);
            this.T = new mm(this.d, 150L, 600L, v43Var);
            new OvershootInterpolator(0.4f);
            this.U = new mm(300L, this.d, v43Var);
            this.V = new mm(300L, this.d, v43Var);
            this.e0 = new mm(200L, this.d, v43Var);
            this.f0 = new mm(350L, this.d, v43Var);
            this.g0 = new mm(350L, this.d, v43Var);
            uib uibVar = new uib(this, getContext());
            this.e = uibVar;
            s20 s20Var = new s20(this, this, (byte) 16);
            this.f = s20Var;
            uibVar.setAdapter(s20Var);
            getContext();
            e76 e76Var = new e76();
            e76Var.i1(0);
            this.e.setLayoutManager(e76Var);
            lc3 lc3Var = new lc3();
            lc3Var.n(45L);
            lc3Var.o = v43Var;
            this.e.setItemAnimator(lc3Var);
            vsb.J(this.e, xrb.i6, this.b);
            uib uibVar2 = this.e;
            h79 h79Var = new h79(this, (byte) 18);
            uibVar2.setOnItemClickListener(h79Var);
            this.e.setOnTouchListener(new f8(this, h79Var, (byte) 8));
            this.d.addView(this.e, rwe.c(52.0f, -1));
            addView(this.d, rwe.a(-1.0f, 66.66f, 80));
            vib vibVar = this.c;
            if (vibVar != null) {
                vibVar.d(new xj6(this, (byte) 16));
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
        vib vibVar = this.c;
        if (vibVar != null && vibVar.getEditField() != null) {
            yv3 yv3Var = this.W;
            if (yv3Var != null && yv3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                yv3 yv3Var2 = this.W;
                this.d0 = x + yv3Var2.n;
                this.a0 = yv3Var2.r;
            } else if (this.b0 != null && this.c0 != null) {
                this.d0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + hl.M(12.0f);
            }
        }
        int i = 0;
        if (this.s && !this.w && (arrayList = this.x) != null && !arrayList.isEmpty() && !this.y) {
            z = true;
        } else {
            z = false;
        }
        mm mmVar = this.S;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = mmVar.e(false, f);
        mm mmVar2 = this.T;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float e2 = mmVar2.e(false, f2);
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
        float y = jl9.y(44.0f, size, left2);
        mm mmVar3 = this.g0;
        float f4 = mmVar3.c;
        if (f4 <= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f5 = y - left;
        if (f5 > 0.0f) {
            f4 = mmVar3.e(z2, f5);
        }
        float e4 = this.f0.e(z2, (left + y) / 2.0f);
        vib vibVar2 = this.c;
        if (vibVar2 != null && vibVar2.getEditField() != null) {
            int i2 = this.h;
            if (i2 == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.a0) + hl.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i2 == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.a0) + hl.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f6 = f4 / 4.0f;
        float f7 = f4 / 2.0f;
        int max = (int) Math.max((this.d0 - Math.max(f6, Math.min(f7, hl.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(this.e.getPaddingLeft() - max, 0);
        }
        this.e.setTranslationX(((int) Math.max((e3 - Math.max(f6, Math.min(f7, hl.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (e4 - f7) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop();
        if (this.h == 0) {
            M = 0;
        } else {
            M = hl.M(6.66f);
        }
        float f8 = translationY + M;
        float min = Math.min(this.e.getTranslationX() + e4 + f7 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = this.e.getTranslationY() + this.e.getBottom();
        if (this.h == 0) {
            i = hl.M(6.66f);
        }
        float f9 = translationY2 - i;
        float min2 = Math.min(hl.M(9.0f), f7) * 2.0f;
        int i3 = this.h;
        if (i3 == 0) {
            RectF rectF = hl.P;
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
            this.P.lineTo(hl.M(8.66f) + e3, f9);
            this.P.lineTo(e3, hl.M(6.66f) + f9);
            this.P.lineTo(e3 - hl.M(8.66f), f9);
        } else {
            f3 = 6.66f;
            if (i3 == 1) {
                RectF rectF2 = hl.P;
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
                this.P.lineTo(e3 - hl.M(8.66f), f8);
                this.P.lineTo(e3, f8 - hl.M(6.66f));
                this.P.lineTo(hl.M(8.66f) + e3, f8);
            }
        }
        this.P.close();
        if (this.R == null) {
            Paint paint = new Paint(1);
            this.R = paint;
            paint.setPathEffect(new CornerPathEffect(hl.M(2.0f)));
            this.R.setShadowLayer(hl.M(4.33f), 0.0f, hl.M(0.33333334f), 855638016);
            this.R.setColor(xrb.v0(xrb.tf, this.b));
        }
        if (e < 1.0f) {
            this.Q.rewind();
            if (this.h == 0) {
                M2 = hl.M(f3) + f9;
            } else {
                M2 = f8 - hl.M(f3);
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
        if (i == lq7.K2) {
            ArrayList arrayList = this.x;
            if (arrayList != null && !arrayList.isEmpty()) {
                e();
            }
        } else if (i == lq7.l4 && this.e != null) {
            for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
                this.e.getChildAt(i3).invalidate();
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        uib uibVar = this.e;
        if (uibVar == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.g0.c;
        float f2 = this.f0.c;
        RectF rectF = hl.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + uibVar.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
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
        qbb qbbVar = this.I;
        if (qbbVar != null) {
            hl.r(qbbVar);
        }
        qbb qbbVar2 = new qbb(this, (byte) 11);
        this.I = qbbVar2;
        hl.e3(qbbVar2, 16L);
    }

    public final void f() {
        qbb qbbVar = this.I;
        if (qbbVar != null) {
            hl.r(qbbVar);
            this.I = null;
        }
        this.s = false;
        this.w = true;
        ecb ecbVar = this.d;
        if (ecbVar != null) {
            ecbVar.invalidate();
        }
    }

    public final boolean g(h79 h79Var, MotionEvent motionEvent) {
        return cx2.e().i(motionEvent, this.e, h79Var, getPreviewDelegate(), this.b);
    }

    public vib getDelegate() {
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
        lq7.e().b(this, lq7.l4);
        lq7.f(this.a).b(this, lq7.K2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.l4);
        lq7.f(this.a).n(this, lq7.K2);
    }

    public void setDelegate(vib vibVar) {
        this.c = vibVar;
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
        trb trbVar = this.b;
        if (paint != null) {
            paint.setColor(xrb.v0(xrb.tf, trbVar));
        }
        int v0 = xrb.v0(xrb.tf, trbVar);
        if (this.G == null || this.H != v0) {
            this.H = v0;
            this.G = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = xrb.E4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.G;
            if (colorFilter != porterDuffColorFilter) {
                xrb.E4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = xrb.F4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.G;
            if (colorFilter2 != porterDuffColorFilter2) {
                xrb.F4.setColorFilter(porterDuffColorFilter2);
            }
        }
        ecb ecbVar = this.d;
        if (ecbVar != null) {
            ecbVar.invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
