package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Stack;
import org.telegram.tgnet.TLRPC;
public final class x2d implements q8 {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public l1b F;
    public ValueAnimator G;
    public boolean H;
    public final u2d I;
    public final gn J;
    public final gn K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final gn Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final b61 Y;
    public l1b Z;
    public final li2 a;
    public float a0;
    public final k0c b;
    public l1b b0;
    public float c0;
    public v2d d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final h5d k;
    public ko1 k0;
    public final cd9 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public w2d m;
    public boolean m0;
    public boolean n;
    public dxb n0;
    public boolean o;
    public dxb o0;
    public float p;
    public dxb p0;
    public float q;
    public dxb q0;
    public float r;
    public boolean r0;
    public float s;
    public ki2 s0;
    public float t;
    public int t0;
    public final tl u0;
    public long v;
    public int v0;
    public final gn w0;
    public final s2d x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final g8d u = new g8d();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public x2d(li2 li2Var, k0c k0cVar) {
        Paint paint = new Paint(1);
        this.L = paint;
        Paint paint2 = new Paint(1);
        this.O = paint2;
        Path path = new Path();
        this.W = path;
        Paint paint3 = new Paint(1);
        this.X = paint3;
        this.a0 = 1.0f;
        this.t0 = -10624001;
        this.u0 = new tl(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new Object();
        this.a = li2Var;
        this.b = k0cVar;
        this.i = li2Var.getResources().getDrawable(2131232845).mutate();
        Context context = li2Var.getContext();
        h5d h5dVar = h5d.H;
        if (h5dVar == null) {
            h5dVar = new h5d(context.getApplicationContext());
            h5d.H = h5dVar;
        }
        this.k = h5dVar;
        cd9 cd9Var = new cd9(2131624356, bm.M(42.0f), bm.M(42.0f), false, null);
        this.l = cd9Var;
        cd9Var.N(li2Var);
        cd9Var.G(0);
        li2Var.addOnAttachStateChangeListener(new cn0(this, li2Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(bm.O(1.0f));
        ki2 ki2Var = new ki2(li2Var, (byte) 2);
        a73 a73Var = a73.h;
        this.Q = new gn(1.0f, ki2Var, 0L, 180L, a73Var);
        this.K = new gn(new ki2(li2Var, (byte) 2), 320L, a73Var, 0);
        this.J = new gn(new ki2(li2Var, (byte) 2), 320L, a73Var, 0);
        u2d u2dVar = new u2d(li2Var, li2Var);
        this.I = u2dVar;
        u2dVar.y = -1;
        x35.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(bm.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(bm.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, bm.M(48.0f), bm.M(48.0f), new int[]{16777215, p0c.p1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-bm.M(10.0f), 0.0f, bm.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        b61 b61Var = new b61(li2Var);
        this.Y = b61Var;
        b61Var.f = new t2d(this, (byte) 0);
        this.w0 = new gn(1.0f, new ki2(li2Var, (byte) 2), 0L, 400L, a73Var);
    }

    public final void a(float f) {
        if (this.F == null) {
            l1b l1bVar = new l1b(new to4(this.C));
            this.F = l1bVar;
            m1b m1bVar = new m1b(f);
            m1bVar.a(0.55f);
            m1bVar.b(280.0f);
            l1bVar.m = m1bVar;
            this.F.f(0.001f);
            this.F.b(new r2d(this, (byte) 0));
        }
        this.F.c(f);
    }

    @Override
    public final void b(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x2d.b(android.graphics.Canvas):void");
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final float f(int i) {
        return bm.M(11.0f) + i;
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ki2 ki2Var;
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        int actionMasked = motionEvent.getActionMasked();
        b61 b61Var = this.Y;
        li2 li2Var = this.a;
        int i = 0;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX() - f;
            float y2 = motionEvent.getY() - f2;
            w2d w2dVar = this.m;
            if (w2dVar != null && w2dVar.n) {
                if (this.w.contains((int) x2, (int) y2)) {
                    if (!this.D && this.C <= 1.001f) {
                        this.A = p();
                        this.B = this.k.F * 0.14f;
                    }
                    ValueAnimator valueAnimator = this.G;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.G = null;
                    }
                    this.D = false;
                    this.x = motionEvent.getPointerId(0);
                    this.y = motionEvent.getX();
                    this.z = motionEvent.getY();
                    this.r0 = false;
                    b61Var.c(false);
                    if (li2Var.getParent() != null) {
                        li2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    a(3.0f);
                    return true;
                }
            }
        } else if (this.x != -1) {
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 != 1) {
                if (actionMasked2 != 2) {
                    if (actionMasked2 != 3) {
                        if (actionMasked2 == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.x) {
                            if (motionEvent.getActionIndex() == 0) {
                                i = 1;
                            }
                            this.x = motionEvent.getPointerId(i);
                            this.y = motionEvent.getX(i);
                            this.z = motionEvent.getY(i);
                        }
                        return true;
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.x);
                    if (findPointerIndex < 0) {
                        r();
                        return true;
                    }
                    float f3 = 0.013962634f / bm.p;
                    this.A = ho4.z(motionEvent.getX(findPointerIndex), this.y, f3, this.A);
                    this.B = ho4.z(motionEvent.getY(findPointerIndex), this.z, f3, this.B);
                    this.y = motionEvent.getX(findPointerIndex);
                    this.z = motionEvent.getY(findPointerIndex);
                    li2Var.invalidate();
                    return true;
                }
            }
            r();
            return true;
        }
        float M = bm.M(4.0f);
        if (x >= M && x <= getWidth() - M && y >= M && y <= bm.M(140.0f) - M) {
            z = true;
        } else {
            z = false;
        }
        dxb dxbVar = this.q0;
        ArrayList arrayList = this.c;
        if (dxbVar != null) {
            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                float width = x - ((getWidth() - this.q0.j()) / 2.0f);
                float M2 = y - bm.M(143.0f);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((d1b) obj).getBounds().contains((int) width, (int) M2)) {
                        z2 = true;
                        break;
                    }
                }
            }
        }
        z2 = false;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (motionEvent.getAction() == 0) {
            this.r0 = z3;
            b61Var.c(z3);
        } else if (motionEvent.getAction() == 2) {
            if (this.r0) {
                b61Var.c(z3);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            boolean z5 = this.r0;
            if (motionEvent.getAction() == 1 && z5 && z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.r0 = false;
            b61Var.c(false);
            if (z4 && z2) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = this.l0;
                if (tL_messageActionGramTransfer2.comment_encrypted_preparing) {
                    this.m0 = true;
                    dxb dxbVar2 = this.q0;
                    dxbVar2.p(sy3.m(tL_messageActionGramTransfer2.comment, dxbVar2.a.getFontMetricsInt(), false, null, 0));
                    this.d.addAll(arrayList);
                    arrayList.clear();
                    li2Var.requestLayout();
                    li2Var.invalidate();
                    return z5;
                }
            }
            if (z4 && (ki2Var = this.s0) != null) {
                ki2Var.run();
            }
            return z5;
        }
        return this.r0;
    }

    @Override
    public final float getHeight() {
        if (this.q0 == null) {
            return bm.M(140.0f);
        }
        return bm.M(150.0f) + ((int) Math.ceil(this.q0.h()));
    }

    @Override
    public final float getWidth() {
        return bm.M(206.0f);
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final int j() {
        return bm.M(8.0f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.save();
        m(canvas, rectF.left, rectF.top);
        canvas.drawRoundRect(rectF, bm.M(20.0f), bm.M(20.0f), paint);
        if (paint2 != null) {
            canvas.drawRoundRect(rectF, bm.M(20.0f), bm.M(20.0f), paint2);
        }
        canvas.restore();
    }

    public final void l() {
        li2 li2Var = this.a;
        if (li2Var.isShown()) {
            bm.b4(li2Var);
        }
        l1b l1bVar = this.Z;
        if (l1bVar != null) {
            l1bVar.d();
        }
        l1b l1bVar2 = new l1b(new to4(this.a0));
        this.Z = l1bVar2;
        m1b m1bVar = new m1b(1.0f);
        m1bVar.a(0.55f);
        m1bVar.b(280.0f);
        l1bVar2.m = m1bVar;
        this.Z.f(0.001f);
        l1b l1bVar3 = this.Z;
        l1bVar3.a = -3.0f;
        l1bVar3.b(new r2d(this, (byte) 2));
        this.Z.h();
    }

    public final void m(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, bm.M(4.0f) * this.c0);
        b61 b61Var = this.Y;
        canvas.scale(m0c.z(this.c0, 0.012f, 1.0f, b61Var.a(0.025f) * this.a0), m0c.B(this.c0, 0.04f, 1.0f, b61Var.a(0.025f) * this.a0), (getWidth() / 2.0f) + f, f2 + bm.M(70.0f));
    }

    public final void n() {
        if (this.d0 != null) {
            return;
        }
        v2d v2dVar = new v2d(this, this.b);
        this.d0 = v2dVar;
        v2dVar.h(4969977, p0c.p1(0.125f, -11807239), 4969977, p0c.p1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(bm.O(2.0f));
        v2d v2dVar2 = this.d0;
        v2dVar2.t = 2.0f;
        v2dVar2.m(this.h);
        this.d0.D = true;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            gn gnVar = this.K;
            if (gnVar.i) {
                this.M = false;
                this.N = 0L;
            }
            gnVar.f(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            ko1 ko1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (ko1Var != null) {
                bm.h3(ko1Var, 1L);
            }
        }
    }

    public final float p() {
        float f;
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.v;
        if (j != 0) {
            float min = Math.min(0.1f, ((float) (uptimeMillis - j)) / 1000.0f);
            if (this.h0) {
                f = 1.7883515f;
            } else {
                f = 0.0f;
            }
            float f2 = -min;
            float exp = (float) Math.exp(f2 / 0.2f);
            float f3 = (min * f) + this.r;
            float f4 = this.s - f;
            this.r = (((1.0f - exp) * (0.2f * f4)) + f3) % 6.2831855f;
            this.s = (f4 * exp) + f;
            float exp2 = (float) Math.exp(f2 / 0.75f);
            float f5 = this.r;
            float f6 = this.t;
            this.r = (((1.0f - exp2) * (0.75f * f6)) + f5) % 6.2831855f;
            float f7 = f6 * exp2;
            this.t = f7;
            if (f7 < 0.001f) {
                this.t = 0.0f;
            }
        }
        this.v = uptimeMillis;
        return (this.k.E * 0.14f) + ((float) (((uptimeMillis / 1000.0d) * 0.5961171984672546d) % 6.283185307179586d)) + this.r;
    }

    public final void q(boolean z) {
        float f = 0.0f;
        if (z) {
            this.Q.f(true, 0.0f);
        } else if (this.E && this.h0) {
            this.P = SystemClock.elapsedRealtime();
        }
        this.E = z;
        w2d w2dVar = this.m;
        if (w2dVar != null) {
            if (!z) {
                f = 1.0f;
            }
            w2dVar.setAlpha(f);
        }
        this.a.invalidate();
    }

    public final void r() {
        this.x = -1;
        li2 li2Var = this.a;
        if (li2Var.getParent() != null) {
            li2Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(a73.h);
        this.G.addUpdateListener(new gz1(this, (float) Math.IEEEremainder(this.A - p(), 6.283185307179586d), (float) Math.IEEEremainder(this.B - (this.k.F * 0.14f), 6.283185307179586d), (byte) 10));
        this.G.start();
        a(1.0f);
    }

    public final void s() {
        q(false);
        this.Q.f(true, 1.0f);
        if (this.x != -1) {
            li2 li2Var = this.a;
            if (li2Var.getParent() != null) {
                li2Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        l1b l1bVar = this.F;
        if (l1bVar != null) {
            l1bVar.d();
            this.F = null;
        }
        this.D = false;
        this.C = 1.0f;
        this.B = 0.0f;
        this.v = 0L;
        this.t = 0.0f;
        this.s = 0.0f;
        this.r = 0.0f;
        this.u.a.clear();
        w2d w2dVar = this.m;
        if (w2dVar != null) {
            w2dVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void t() {
        l1b l1bVar = this.b0;
        if (l1bVar != null) {
            l1bVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        li2 li2Var = this.a;
        li2Var.invalidate();
        if (li2Var.getParent() instanceof View) {
            ((View) li2Var.getParent()).invalidate();
        }
    }

    public final void u(boolean z) {
        this.e = z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((d1b) obj).invalidateSelf();
        }
    }

    public final void v() {
        boolean z;
        if (this.m == null) {
            return;
        }
        if (this.x == -1 && !this.D) {
            this.A = p();
            this.B = this.k.F * 0.14f;
        }
        boolean z2 = true;
        if (this.x == -1 && !this.D && this.C <= 1.001f) {
            z = false;
        } else {
            z = true;
        }
        w2d w2dVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z2 = false;
        }
        w2dVar.r = f;
        w2dVar.s = f2;
        w2dVar.w = z2;
        w2dVar.x = z;
    }

    public final void w() {
        if (this.h0 && this.S != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.R = (((((float) (elapsedRealtime - this.S)) * 360.0f) / 4000.0f) + this.R) % 360.0f;
            this.S = elapsedRealtime;
        }
    }

    @Override
    public final void c() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void e(Canvas canvas) {
    }
}
