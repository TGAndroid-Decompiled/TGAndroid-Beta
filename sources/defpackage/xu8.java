package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class xu8 extends FrameLayout {
    public static final int R = 0;
    public RadialGradient E;
    public final Matrix F;
    public final Paint G;
    public int H;
    public int I;
    public final um J;
    public final mn K;
    public boolean L;
    public boolean M;
    public final Paint N;
    public final RectF O;
    public boolean P;
    public final ProfileActivity Q;
    public int a;
    public final Paint b;
    public boolean c;
    public final mn d;
    public int e;
    public int f;
    public final lm h;
    public final lm n;
    public int r;
    public int s;
    public int w;
    public float x;
    public float y;

    public xu8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.Q = profileActivity;
        this.b = new Paint();
        r53 r53Var = r53.h;
        this.d = new mn(350L, this, r53Var);
        this.h = new lm(this, 350L, r53Var);
        this.n = new lm(this, 350L, r53Var);
        this.F = new Matrix();
        this.G = new Paint(1);
        this.J = new um(hm.L(20.0f), 13, this, false);
        this.K = new mn(this, 0L, 440L, r53Var);
        new mn(this, 0L, 440L, r53Var);
        this.N = new Paint();
        this.O = new RectF();
        setWillNotDraw(false);
    }

    public final void a(oe7 oe7Var, boolean z) {
        ProfileActivity profileActivity = this.Q;
        if (oe7Var != null) {
            this.c = true;
            this.e = oe7Var.c(brb.I.o());
            int d = oe7Var.d(brb.I.o());
            this.f = d;
            profileActivity.c1 = co2.f(0.25f, this.e, d);
            int i = oe7Var.a;
            if (i != 0) {
                this.H = i;
                this.I = brb.p1(0.45f, i);
            } else {
                this.H = p68.z0(this.e);
                this.I = brb.p1(0.15f, p68.z0(this.e));
            }
        } else {
            profileActivity.c1 = this.a;
            this.c = false;
            int i2 = brb.s8;
            if (hm.B(brb.v0(i2, profileActivity.A0)) > 0.8f) {
                this.H = -1;
                this.I = -1;
            } else {
                int i3 = (hm.B(brb.v0(i2, profileActivity.A0)) > 0.2f ? 1 : (hm.B(brb.v0(i2, profileActivity.A0)) == 0.2f ? 0 : -1));
                wqb wqbVar = profileActivity.A0;
                if (i3 < 0) {
                    this.H = brb.p1(0.5f, brb.a(0.02f, 0.25f, brb.v0(i2, wqbVar)));
                    this.I = brb.p1(0.35f, brb.a(0.02f, 0.25f, brb.v0(i2, profileActivity.A0)));
                } else {
                    this.H = p68.z0(brb.v0(i2, wqbVar));
                    this.I = brb.p1(0.15f, p68.z0(brb.v0(i2, profileActivity.A0)));
                }
            }
        }
        if (!z) {
            this.h.a(this.e, true);
            this.n.a(this.f, true);
        }
        invalidate();
    }

    public final void b(long j, boolean z) {
        um umVar = this.J;
        boolean z2 = true;
        umVar.j(j, true);
        umVar.k(Integer.valueOf(this.H));
        if (!this.L && (j == 0 || j == -1)) {
            z2 = false;
        }
        this.L = z2;
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J.b();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        int i;
        boolean z;
        Canvas canvas2;
        float f;
        vt8 vt8Var;
        float f2;
        a aVar2;
        int i2;
        a aVar3;
        float f3;
        float f4;
        float f5;
        float f6;
        a aVar4;
        float f7;
        a aVar5;
        nm nmVar;
        o05 o05Var;
        boolean z2 = this.P;
        ProfileActivity profileActivity = this.Q;
        if (!z2) {
            o05Var = ((e) profileActivity).glassEngine;
            o05Var.g();
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) profileActivity).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i = hm.m;
        } else {
            i = 0;
        }
        float f8 = currentActionBarHeight + i + profileActivity.Q1 + profileActivity.U1;
        int i3 = (int) ((1.0f - profileActivity.b6) * f8);
        boolean z3 = true;
        if (profileActivity.L5 > 0.0f && i3 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), i3, (int) ((1.0f - profileActivity.L5) * 255.0f));
        }
        if (i3 != 0) {
            int i4 = this.a;
            Paint paint = this.b;
            paint.setColor(i4);
            int a = this.h.a(this.e, false);
            int a2 = this.n.a(this.f, false);
            pr8 pr8Var = profileActivity.a0;
            if (pr8Var != null) {
                int i5 = this.I;
                boolean z4 = this.c;
                f2 = 1.0f;
                if (pr8Var.Q == null || pr8Var.O != i5 || pr8Var.P != z4) {
                    pr8Var.O = i5;
                    pr8Var.P = z4;
                    pr8Var.g();
                }
            } else {
                f2 = 1.0f;
            }
            jx8 jx8Var = profileActivity.c0;
            if (jx8Var != null) {
                jx8Var.d(this.I, this.c);
            }
            fv8 fv8Var = profileActivity.T5;
            if (fv8Var != null) {
                int i6 = this.I;
                boolean z5 = this.c;
                if (fv8Var.i != i6 || fv8Var.j != z5) {
                    fv8Var.i = i6;
                    fv8Var.j = z5;
                    fv8Var.a();
                }
            }
            int width = getWidth() / 2;
            RadialGradient radialGradient = this.E;
            f = 0.0f;
            Paint paint2 = this.G;
            if (radialGradient != null && this.r == a && this.s == a2 && this.w == width) {
                f3 = 2.0f;
            } else {
                this.x = hm.L(96.0f) << 1;
                aVar2 = ((e) profileActivity).actionBar;
                if (aVar2.getOccupyStatusBar()) {
                    i2 = hm.m;
                } else {
                    i2 = 0;
                }
                aVar3 = ((e) profileActivity).actionBar;
                this.y = aVar3.getTranslationY() + ((a.getCurrentActionBarHeight() + i2) - (hm.p * 21.0f));
                this.w = width;
                float f9 = this.y;
                f3 = 2.0f;
                float f10 = this.x;
                this.s = a2;
                this.r = a;
                RadialGradient radialGradient2 = new RadialGradient(width, (f10 / 2.0f) + f9, f10, new int[]{a2, a}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.E = radialGradient2;
                radialGradient2.setLocalMatrix(this.F);
                paint2.setShader(this.E);
            }
            if (profileActivity.J1 == 0) {
                f4 = f2;
            } else {
                f4 = profileActivity.T1;
            }
            float d = this.d.d(this.c) * f4;
            if (d < f2) {
                f5 = 255.0f;
                f6 = f3;
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), i3, paint);
            } else {
                f5 = 255.0f;
                f6 = f3;
            }
            if (d > 0.0f) {
                paint2.setAlpha((int) (d * f5));
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), i3, paint2);
            } else {
                canvas2 = canvas;
            }
            if (this.L && !this.P) {
                boolean z6 = this.M;
                um umVar = this.J;
                if (!z6) {
                    if (umVar != null) {
                        Drawable drawable = umVar.f[0];
                        if ((drawable instanceof wm) && (nmVar = ((wm) drawable).k) != null && nmVar.C()) {
                            this.M = true;
                        }
                    }
                    z3 = false;
                }
                float d2 = this.K.d(z3);
                if ((!profileActivity.G1 || profileActivity.J1 != 2) && d2 > 0.0f && profileActivity.Y != null) {
                    canvas2.save();
                    canvas2.clipRect(0, 0, getMeasuredWidth(), i3);
                    aVar4 = ((e) profileActivity).actionBar;
                    if (aVar4.getOccupyStatusBar()) {
                        f7 = hm.m;
                    } else {
                        f7 = 0.0f;
                    }
                    aVar5 = ((e) profileActivity).actionBar;
                    float z7 = bq1.z(aVar5.getHeight(), f7, f6, profileActivity.f2() + f7);
                    int measuredWidth = getMeasuredWidth();
                    float E1 = profileActivity.E1();
                    a46 a46Var = profileActivity.Y;
                    float[][] fArr = sta.a;
                    RectF rectF = hm.P;
                    rectF.set(a46Var.getX(), a46Var.getY(), (a46Var.getScaleX() * a46Var.getWidth()) + a46Var.getX(), (a46Var.getScaleY() * a46Var.getHeight()) + a46Var.getY());
                    canvas2 = canvas;
                    sta.c(canvas2, umVar, measuredWidth, z7, E1, rectF, 1.0f);
                    canvas2.restore();
                }
            }
            j02 j02Var = profileActivity.r5;
            if (j02Var != null) {
                a actionBar = ((e) j02Var).getActionBar();
                r6 r6Var = actionBar.F;
                View view = (View) actionBar.getParent();
                if (r6Var != null && view != null) {
                    RectF rectF2 = this.O;
                    if (amc.c(r6Var, view, rectF2)) {
                        int save = canvas2.save();
                        canvas2.translate(rectF2.left, rectF2.top);
                        canvas2.saveLayerAlpha(0.0f, 0.0f, r6Var.getMeasuredWidth(), r6Var.getMeasuredHeight(), (int) ((f2 - profileActivity.T1) * f5), 31);
                        r6Var.draw(canvas2);
                        canvas2.restoreToCount(save);
                    }
                }
            }
        } else {
            canvas2 = canvas;
            f = 0.0f;
        }
        if (z) {
            canvas2.restore();
        }
        if (profileActivity.b6 > f) {
            float f11 = i3;
            if (f11 < f8 && (vt8Var = profileActivity.O) != null && vt8Var.isAttachedToWindow()) {
                float y = (profileActivity.O.getY() + profileActivity.a.getY()) - profileActivity.f6;
                if (y > f11) {
                    int v0 = brb.v0(brb.a7, profileActivity.A0);
                    Paint paint3 = this.N;
                    paint3.setColor(v0);
                    canvas.drawRect(0.0f, f11, getMeasuredWidth(), Math.min(f8, y), paint3);
                }
            }
        }
    }

    @Override
    public final void setBackgroundColor(int i) {
        if (i != this.a) {
            this.a = i;
            this.b.setColor(i);
            invalidate();
            if (!this.c) {
                this.Q.c1 = this.a;
            }
        }
    }
}
