package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public abstract class wp0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final tm c;
    public final sl d;
    public wp e;
    public final up0[] f;
    public up0 h;
    public qic n;
    public Runnable r;

    public wp0(Context context, stb stbVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        j63 j63Var = j63.h;
        this.c = new tm(this, 0L, 320L, j63Var);
        this.d = new sl(this, 320L, j63Var, 0);
        wp wpVar = new wp((byte) 2, false);
        wpVar.c = new Object();
        wpVar.d = new Object();
        this.e = wpVar;
        this.f = r9;
        setWillNotDraw(false);
        paint2.setColor(xtb.p1(0.1f, -16777216));
        wp wpVar2 = this.e;
        int v0 = xtb.v0(xtb.d6, stbVar);
        wpVar2.b = v0;
        paint.setColor(v0);
        up0[] up0VarArr = {new up0(this), new up0(this)};
    }

    public static void b(tn tnVar, vp0 vp0Var, boolean z) {
        tnVar.a();
        if (vp0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) vp0Var.e);
            spannableStringBuilder.setSpan(new om(vp0Var.f, 1.4f, tnVar.a.getFontMetricsInt()), 0, 1, 33);
            tnVar.t(spannableStringBuilder, z, true);
            return;
        }
        tnVar.t(vp0Var.e, z, true);
    }

    public final up0 a(float f, float f2) {
        Object obj;
        int i = 0;
        while (true) {
            up0[] up0VarArr = this.f;
            if (i < up0VarArr.length) {
                wp wpVar = this.e;
                if (i == 0) {
                    obj = wpVar.c;
                } else {
                    obj = wpVar.d;
                }
                vp0 vp0Var = (vp0) obj;
                if (up0VarArr[i].a.contains(f, f2) && vp0Var.a && vp0Var.b) {
                    return up0VarArr[i];
                }
                i++;
            } else {
                return null;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        Object obj;
        gf1 gf1Var;
        float f;
        float e;
        int i2;
        sj2 sj2Var;
        float f2;
        float e2;
        int i3;
        float f3;
        float e3;
        float f4;
        wp0 wp0Var;
        eg0 eg0Var;
        int i4;
        int i5;
        wp0 wp0Var2 = this;
        float height = wp0Var2.getHeight() - wp0Var2.c.e(false, wp0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, wp0Var2.getWidth(), height, wp0Var2.b);
        int a = wp0Var2.d.a(wp0Var2.e.b, false);
        Paint paint = wp0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, wp0Var2.getWidth(), wp0Var2.getHeight(), paint);
        float f5 = height;
        String str = ((vp0) wp0Var2.e.d).i;
        up0[] up0VarArr = wp0Var2.f;
        int i6 = 1;
        if (up0VarArr[1].b.c < up0VarArr[0].b.c) {
            i = 1;
        } else {
            i = 0;
        }
        int i7 = i;
        while (true) {
            if (i != 0) {
                if (i7 < 0) {
                    return;
                }
            } else if (i7 > i6) {
                return;
            }
            up0 up0Var = up0VarArr[i7];
            wp wpVar = wp0Var2.e;
            if (i7 == 0) {
                obj = wpVar.c;
            } else {
                obj = wpVar.d;
            }
            vp0 vp0Var = (vp0) obj;
            tm tmVar = up0Var.b;
            gf1 gf1Var2 = up0Var.p;
            Paint paint2 = up0Var.k;
            eg0 eg0Var2 = up0Var.n;
            sj2 sj2Var2 = up0Var.o;
            sl slVar = up0Var.g;
            tn tnVar = up0Var.l;
            up0[] up0VarArr2 = up0VarArr;
            RectF rectF = up0Var.a;
            float f6 = f5;
            float d = tmVar.d(vp0Var.a);
            boolean z = vp0Var.a;
            int i8 = i;
            tm tmVar2 = up0Var.c;
            int i9 = i7;
            if (!z) {
                e = tmVar2.c;
                gf1Var = gf1Var2;
            } else {
                wp wpVar2 = wp0Var2.e;
                gf1Var = gf1Var2;
                if (((vp0) wpVar2.d).a && ((vp0) wpVar2.c).a) {
                    if (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    f = i2;
                } else {
                    f = 0.0f;
                }
                e = tmVar2.e(false, f);
            }
            boolean z2 = vp0Var.a;
            tm tmVar3 = up0Var.d;
            if (!z2) {
                e2 = tmVar3.c;
                sj2Var = sj2Var2;
            } else {
                wp wpVar3 = wp0Var2.e;
                sj2Var = sj2Var2;
                if (((vp0) wpVar3.d).a && ((vp0) wpVar3.c).a) {
                    if (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    f2 = i3;
                } else {
                    f2 = 0.0f;
                }
                e2 = tmVar3.e(false, f2);
            }
            boolean z3 = vp0Var.a;
            tm tmVar4 = up0Var.e;
            if (!z3) {
                e3 = tmVar4.c;
            } else {
                wp wpVar4 = wp0Var2.e;
                if (((vp0) wpVar4.d).a && ((vp0) wpVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                e3 = tmVar4.e(false, f3);
            }
            float S1 = ol.S1((getWidth() - ol.M(26.0f)) / 2.0f, getWidth() - ol.M(16.0f), e3) / 2.0f;
            float S12 = ol.S1(ol.M(8.0f), ((getWidth() - ol.M(26.0f)) / 2.0f) + ol.M(18.0f), e) + S1;
            float M = ol.M(44.0f) / 2.0f;
            float V1 = f6 + ol.V1(e2, ol.M(7.0f), ol.M(58.0f)) + M;
            rectF.set(S12 - S1, V1 - M, S1 + S12, M + V1);
            float d2 = up0Var.h.d(vp0Var.c);
            float d3 = up0Var.i.d(vp0Var.d);
            canvas.save();
            float S13 = ol.S1(0.7f, 1.0f, d) * up0Var.j.a(0.02f);
            canvas.scale(S13, S13, S12, V1);
            paint2.setColor(xtb.p1(d, up0Var.f.a(vp0Var.g, false)));
            canvas.drawRoundRect(rectF, ol.M(9.0f), ol.M(9.0f), paint2);
            if (d2 < 1.0f) {
                canvas.save();
                float f7 = 1.0f - d2;
                float S14 = ol.S1(0.75f, 1.0f, f7);
                canvas.scale(S14, S14, S12, V1);
                canvas.translate(0.0f, ol.M(-10.0f) * d2);
                float f8 = f7 * d;
                int p1 = xtb.p1(f8, slVar.a(vp0Var.h, false));
                if (tnVar.a0 != p1) {
                    tnVar.a0 = p1;
                    tnVar.b0 = new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN);
                }
                tnVar.u(xtb.p1(f8, slVar.a(vp0Var.h, false)));
                tnVar.p(rectF);
                tnVar.draw(canvas);
                canvas.restore();
            }
            if (d2 > 0.0f) {
                canvas.save();
                float S15 = ol.S1(0.75f, 1.0f, d2);
                canvas.scale(S15, S15, S12, V1);
                canvas.translate(0.0f, (1.0f - d2) * ol.M(10.0f));
                sj2 sj2Var3 = sj2Var;
                sj2Var3.b(xtb.p1(d2 * d, slVar.a(vp0Var.h, false)));
                sj2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                sj2Var3.draw(canvas);
                canvas.restore();
                f4 = 0.0f;
            } else {
                f4 = 0.0f;
            }
            if (d3 > f4) {
                int p12 = xtb.p1(d * d3, slVar.a(vp0Var.h, false));
                gf1 gf1Var3 = gf1Var;
                gf1Var3.b(p12, 64);
                wp0Var = this;
                gf1Var3.a(ol.M(8.0f), canvas, rectF, wp0Var);
            } else {
                wp0Var = this;
            }
            if (up0Var.m != xtb.p1(0.15f, vp0Var.h)) {
                int p13 = xtb.p1(0.15f, vp0Var.h);
                up0Var.m = p13;
                eg0Var = eg0Var2;
                i4 = 1;
                xtb.F1(eg0Var, p13, true);
            } else {
                eg0Var = eg0Var2;
                i4 = 1;
            }
            eg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            eg0Var.draw(canvas);
            canvas.restore();
            if (i8 != 0) {
                i5 = -1;
            } else {
                i5 = i4;
            }
            i7 = i9 + i5;
            wp0Var2 = wp0Var;
            i6 = i4;
            up0VarArr = up0VarArr2;
            f5 = f6;
            i = i8;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        int i;
        wp wpVar = this.e;
        boolean z = ((vp0) wpVar.c).a;
        if (!z && !((vp0) wpVar.d).a) {
            i = 0;
        } else {
            i = 1;
        }
        if (z) {
            vp0 vp0Var = (vp0) wpVar.d;
            if (vp0Var.a && ("top".equalsIgnoreCase(vp0Var.i) || "bottom".equalsIgnoreCase(((vp0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return ol.M(58.0f);
        }
        return ol.M(109.0f);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), op8.E(109.0f, 1, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qic qicVar;
        boolean z;
        if (motionEvent.getAction() == 0) {
            up0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{16842919, 16842910});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                up0 a2 = a(motionEvent.getX(), motionEvent.getY());
                up0 up0Var = this.h;
                if (a2 == up0Var && (qicVar = this.n) != null) {
                    if (up0Var == this.f[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qicVar.a(Boolean.valueOf(z));
                }
            }
            this.h.j.c(false);
            this.h.n.setState(new int[0]);
            this.h = null;
        }
        if (this.h == null) {
            return false;
        }
        return true;
    }

    public void setOnButtonClickListener(qic qicVar) {
        this.n = qicVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        up0[] up0VarArr = this.f;
        up0 up0Var = up0VarArr[0];
        if (up0Var.n != drawable && up0Var.o != drawable) {
            up0 up0Var2 = up0VarArr[1];
            if (up0Var2.n != drawable && up0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
