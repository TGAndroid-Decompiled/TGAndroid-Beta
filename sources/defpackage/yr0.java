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
public abstract class yr0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final io c;
    public final gn d;
    public lr e;
    public final wr0[] f;
    public wr0 h;
    public kyc n;
    public Runnable r;

    public yr0(Context context, h8c h8cVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        m93 m93Var = m93.h;
        this.c = new io(this, 0L, 320L, m93Var);
        this.d = new gn(this, 320L, m93Var, 0);
        lr lrVar = new lr((byte) 2, false);
        lrVar.c = new Object();
        lrVar.d = new Object();
        this.e = lrVar;
        this.f = r9;
        setWillNotDraw(false);
        paint2.setColor(l8c.q1(0.1f, -16777216));
        lr lrVar2 = this.e;
        int u0 = l8c.u0(l8c.X5, h8cVar);
        lrVar2.b = u0;
        paint.setColor(u0);
        wr0[] wr0VarArr = {new wr0(this), new wr0(this)};
    }

    public static void b(jp jpVar, xr0 xr0Var, boolean z) {
        jpVar.a();
        if (xr0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) xr0Var.e);
            spannableStringBuilder.setSpan(new co(xr0Var.f, 1.4f, jpVar.a.getFontMetricsInt()), 0, 1, 33);
            jpVar.t(spannableStringBuilder, z, true);
            return;
        }
        jpVar.t(xr0Var.e, z, true);
    }

    public final wr0 a(float f, float f2) {
        Object obj;
        int i = 0;
        while (true) {
            wr0[] wr0VarArr = this.f;
            if (i < wr0VarArr.length) {
                lr lrVar = this.e;
                if (i == 0) {
                    obj = lrVar.c;
                } else {
                    obj = lrVar.d;
                }
                xr0 xr0Var = (xr0) obj;
                if (wr0VarArr[i].a.contains(f, f2) && xr0Var.a && xr0Var.b) {
                    return wr0VarArr[i];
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
        jh1 jh1Var;
        float f;
        float f2;
        int i2;
        tm2 tm2Var;
        float f3;
        float f4;
        int i3;
        float f5;
        float f6;
        float f7;
        yr0 yr0Var;
        l4a l4aVar;
        int i4;
        int i5;
        yr0 yr0Var2 = this;
        float height = yr0Var2.getHeight() - yr0Var2.c.f(false, yr0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, yr0Var2.getWidth(), height, yr0Var2.b);
        int a = yr0Var2.d.a(yr0Var2.e.b, false);
        Paint paint = yr0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, yr0Var2.getWidth(), yr0Var2.getHeight(), paint);
        float f8 = height;
        String str = ((xr0) yr0Var2.e.d).i;
        wr0[] wr0VarArr = yr0Var2.f;
        int i6 = 1;
        if (wr0VarArr[1].b.c < wr0VarArr[0].b.c) {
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
            wr0 wr0Var = wr0VarArr[i7];
            lr lrVar = yr0Var2.e;
            if (i7 == 0) {
                obj = lrVar.c;
            } else {
                obj = lrVar.d;
            }
            xr0 xr0Var = (xr0) obj;
            io ioVar = wr0Var.b;
            jh1 jh1Var2 = wr0Var.p;
            Paint paint2 = wr0Var.k;
            l4a l4aVar2 = wr0Var.n;
            tm2 tm2Var2 = wr0Var.o;
            gn gnVar = wr0Var.g;
            jp jpVar = wr0Var.l;
            wr0[] wr0VarArr2 = wr0VarArr;
            RectF rectF = wr0Var.a;
            float f9 = f8;
            float e = ioVar.e(xr0Var.a);
            boolean z = xr0Var.a;
            int i8 = i;
            io ioVar2 = wr0Var.c;
            int i9 = i7;
            if (!z) {
                f2 = ioVar2.c;
                jh1Var = jh1Var2;
            } else {
                lr lrVar2 = yr0Var2.e;
                jh1Var = jh1Var2;
                if (((xr0) lrVar2.d).a && ((xr0) lrVar2.c).a) {
                    if (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    f = i2;
                } else {
                    f = 0.0f;
                }
                f2 = ioVar2.f(false, f);
            }
            boolean z2 = xr0Var.a;
            io ioVar3 = wr0Var.d;
            if (!z2) {
                f4 = ioVar3.c;
                tm2Var = tm2Var2;
            } else {
                lr lrVar3 = yr0Var2.e;
                tm2Var = tm2Var2;
                if (((xr0) lrVar3.d).a && ((xr0) lrVar3.c).a) {
                    if (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    f3 = i3;
                } else {
                    f3 = 0.0f;
                }
                f4 = ioVar3.f(false, f3);
            }
            boolean z3 = xr0Var.a;
            io ioVar4 = wr0Var.e;
            if (!z3) {
                f6 = ioVar4.c;
            } else {
                lr lrVar4 = yr0Var2.e;
                if (((xr0) lrVar4.d).a && ((xr0) lrVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) {
                    f5 = 0.0f;
                } else {
                    f5 = 1.0f;
                }
                f6 = ioVar4.f(false, f5);
            }
            float V1 = cn.V1((getWidth() - cn.M(26.0f)) / 2.0f, getWidth() - cn.M(16.0f), f6) / 2.0f;
            float V12 = cn.V1(cn.M(8.0f), ((getWidth() - cn.M(26.0f)) / 2.0f) + cn.M(18.0f), f2) + V1;
            float M = cn.M(44.0f) / 2.0f;
            float Y1 = f9 + cn.Y1(f4, cn.M(7.0f), cn.M(58.0f)) + M;
            rectF.set(V12 - V1, Y1 - M, V1 + V12, M + Y1);
            float e2 = wr0Var.h.e(xr0Var.c);
            float e3 = wr0Var.i.e(xr0Var.d);
            canvas.save();
            float V13 = cn.V1(0.7f, 1.0f, e) * wr0Var.j.a(0.02f);
            canvas.scale(V13, V13, V12, Y1);
            paint2.setColor(l8c.q1(e, wr0Var.f.a(xr0Var.g, false)));
            canvas.drawRoundRect(rectF, cn.M(9.0f), cn.M(9.0f), paint2);
            if (e2 < 1.0f) {
                canvas.save();
                float f10 = 1.0f - e2;
                float V14 = cn.V1(0.75f, 1.0f, f10);
                canvas.scale(V14, V14, V12, Y1);
                canvas.translate(0.0f, cn.M(-10.0f) * e2);
                float f11 = f10 * e;
                int q1 = l8c.q1(f11, gnVar.a(xr0Var.h, false));
                if (jpVar.a0 != q1) {
                    jpVar.a0 = q1;
                    jpVar.b0 = new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN);
                }
                jpVar.u(l8c.q1(f11, gnVar.a(xr0Var.h, false)));
                jpVar.p(rectF);
                jpVar.draw(canvas);
                canvas.restore();
            }
            if (e2 > 0.0f) {
                canvas.save();
                float V15 = cn.V1(0.75f, 1.0f, e2);
                canvas.scale(V15, V15, V12, Y1);
                canvas.translate(0.0f, (1.0f - e2) * cn.M(10.0f));
                tm2 tm2Var3 = tm2Var;
                tm2Var3.b(l8c.q1(e2 * e, gnVar.a(xr0Var.h, false)));
                tm2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                tm2Var3.draw(canvas);
                canvas.restore();
                f7 = 0.0f;
            } else {
                f7 = 0.0f;
            }
            if (e3 > f7) {
                int q12 = l8c.q1(e * e3, gnVar.a(xr0Var.h, false));
                jh1 jh1Var3 = jh1Var;
                jh1Var3.b(q12, 64);
                yr0Var = this;
                jh1Var3.a(cn.M(8.0f), canvas, rectF, yr0Var);
            } else {
                yr0Var = this;
            }
            if (wr0Var.m != l8c.q1(0.15f, xr0Var.h)) {
                int q13 = l8c.q1(0.15f, xr0Var.h);
                wr0Var.m = q13;
                l4aVar = l4aVar2;
                i4 = 1;
                l8c.G1(l4aVar, q13, true);
            } else {
                l4aVar = l4aVar2;
                i4 = 1;
            }
            l4aVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            l4aVar.draw(canvas);
            canvas.restore();
            if (i8 != 0) {
                i5 = -1;
            } else {
                i5 = i4;
            }
            i7 = i9 + i5;
            yr0Var2 = yr0Var;
            i6 = i4;
            wr0VarArr = wr0VarArr2;
            f8 = f9;
            i = i8;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        int i;
        lr lrVar = this.e;
        boolean z = ((xr0) lrVar.c).a;
        if (!z && !((xr0) lrVar.d).a) {
            i = 0;
        } else {
            i = 1;
        }
        if (z) {
            xr0 xr0Var = (xr0) lrVar.d;
            if (xr0Var.a && ("top".equalsIgnoreCase(xr0Var.i) || "bottom".equalsIgnoreCase(((xr0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return cn.M(58.0f);
        }
        return cn.M(109.0f);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(109.0f) + 1, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kyc kycVar;
        boolean z;
        if (motionEvent.getAction() == 0) {
            wr0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{16842919, 16842910});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                wr0 a2 = a(motionEvent.getX(), motionEvent.getY());
                wr0 wr0Var = this.h;
                if (a2 == wr0Var && (kycVar = this.n) != null) {
                    if (wr0Var == this.f[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    kycVar.a(Boolean.valueOf(z));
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

    public void setOnButtonClickListener(kyc kycVar) {
        this.n = kycVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        wr0[] wr0VarArr = this.f;
        wr0 wr0Var = wr0VarArr[0];
        if (wr0Var.n != drawable && wr0Var.o != drawable) {
            wr0 wr0Var2 = wr0VarArr[1];
            if (wr0Var2.n != drawable && wr0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
