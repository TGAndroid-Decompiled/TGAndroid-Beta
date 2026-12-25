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
public abstract class xr0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final io c;
    public final gn d;
    public lr e;
    public final vr0[] f;
    public vr0 h;
    public cxc n;
    public Runnable r;

    public xr0(Context context, z6c z6cVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        k93 k93Var = k93.h;
        this.c = new io(this, 0L, 320L, k93Var);
        this.d = new gn(this, 320L, k93Var, 0);
        lr lrVar = new lr((byte) 2, false);
        lrVar.c = new Object();
        lrVar.d = new Object();
        this.e = lrVar;
        this.f = r9;
        setWillNotDraw(false);
        paint2.setColor(d7c.q1(0.1f, -16777216));
        lr lrVar2 = this.e;
        int u0 = d7c.u0(d7c.X5, z6cVar);
        lrVar2.b = u0;
        paint.setColor(u0);
        vr0[] vr0VarArr = {new vr0(this), new vr0(this)};
    }

    public static void b(jp jpVar, wr0 wr0Var, boolean z) {
        jpVar.a();
        if (wr0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) wr0Var.e);
            spannableStringBuilder.setSpan(new co(wr0Var.f, 1.4f, jpVar.a.getFontMetricsInt()), 0, 1, 33);
            jpVar.t(spannableStringBuilder, z, true);
            return;
        }
        jpVar.t(wr0Var.e, z, true);
    }

    public final vr0 a(float f, float f2) {
        Object obj;
        int i = 0;
        while (true) {
            vr0[] vr0VarArr = this.f;
            if (i < vr0VarArr.length) {
                lr lrVar = this.e;
                if (i == 0) {
                    obj = lrVar.c;
                } else {
                    obj = lrVar.d;
                }
                wr0 wr0Var = (wr0) obj;
                if (vr0VarArr[i].a.contains(f, f2) && wr0Var.a && wr0Var.b) {
                    return vr0VarArr[i];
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
        hh1 hh1Var;
        float f;
        float f2;
        int i2;
        rm2 rm2Var;
        float f3;
        float f4;
        int i3;
        float f5;
        float f6;
        float f7;
        xr0 xr0Var;
        k3a k3aVar;
        int i4;
        int i5;
        xr0 xr0Var2 = this;
        float height = xr0Var2.getHeight() - xr0Var2.c.f(false, xr0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, xr0Var2.getWidth(), height, xr0Var2.b);
        int a = xr0Var2.d.a(xr0Var2.e.b, false);
        Paint paint = xr0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, xr0Var2.getWidth(), xr0Var2.getHeight(), paint);
        float f8 = height;
        String str = ((wr0) xr0Var2.e.d).i;
        vr0[] vr0VarArr = xr0Var2.f;
        int i6 = 1;
        if (vr0VarArr[1].b.c < vr0VarArr[0].b.c) {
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
            vr0 vr0Var = vr0VarArr[i7];
            lr lrVar = xr0Var2.e;
            if (i7 == 0) {
                obj = lrVar.c;
            } else {
                obj = lrVar.d;
            }
            wr0 wr0Var = (wr0) obj;
            io ioVar = vr0Var.b;
            hh1 hh1Var2 = vr0Var.p;
            Paint paint2 = vr0Var.k;
            k3a k3aVar2 = vr0Var.n;
            rm2 rm2Var2 = vr0Var.o;
            gn gnVar = vr0Var.g;
            jp jpVar = vr0Var.l;
            vr0[] vr0VarArr2 = vr0VarArr;
            RectF rectF = vr0Var.a;
            float f9 = f8;
            float e = ioVar.e(wr0Var.a);
            boolean z = wr0Var.a;
            int i8 = i;
            io ioVar2 = vr0Var.c;
            int i9 = i7;
            if (!z) {
                f2 = ioVar2.c;
                hh1Var = hh1Var2;
            } else {
                lr lrVar2 = xr0Var2.e;
                hh1Var = hh1Var2;
                if (((wr0) lrVar2.d).a && ((wr0) lrVar2.c).a) {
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
            boolean z2 = wr0Var.a;
            io ioVar3 = vr0Var.d;
            if (!z2) {
                f4 = ioVar3.c;
                rm2Var = rm2Var2;
            } else {
                lr lrVar3 = xr0Var2.e;
                rm2Var = rm2Var2;
                if (((wr0) lrVar3.d).a && ((wr0) lrVar3.c).a) {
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
            boolean z3 = wr0Var.a;
            io ioVar4 = vr0Var.e;
            if (!z3) {
                f6 = ioVar4.c;
            } else {
                lr lrVar4 = xr0Var2.e;
                if (((wr0) lrVar4.d).a && ((wr0) lrVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) {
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
            float e2 = vr0Var.h.e(wr0Var.c);
            float e3 = vr0Var.i.e(wr0Var.d);
            canvas.save();
            float V13 = cn.V1(0.7f, 1.0f, e) * vr0Var.j.a(0.02f);
            canvas.scale(V13, V13, V12, Y1);
            paint2.setColor(d7c.q1(e, vr0Var.f.a(wr0Var.g, false)));
            canvas.drawRoundRect(rectF, cn.M(9.0f), cn.M(9.0f), paint2);
            if (e2 < 1.0f) {
                canvas.save();
                float f10 = 1.0f - e2;
                float V14 = cn.V1(0.75f, 1.0f, f10);
                canvas.scale(V14, V14, V12, Y1);
                canvas.translate(0.0f, cn.M(-10.0f) * e2);
                float f11 = f10 * e;
                int q1 = d7c.q1(f11, gnVar.a(wr0Var.h, false));
                if (jpVar.a0 != q1) {
                    jpVar.a0 = q1;
                    jpVar.b0 = new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN);
                }
                jpVar.u(d7c.q1(f11, gnVar.a(wr0Var.h, false)));
                jpVar.p(rectF);
                jpVar.draw(canvas);
                canvas.restore();
            }
            if (e2 > 0.0f) {
                canvas.save();
                float V15 = cn.V1(0.75f, 1.0f, e2);
                canvas.scale(V15, V15, V12, Y1);
                canvas.translate(0.0f, (1.0f - e2) * cn.M(10.0f));
                rm2 rm2Var3 = rm2Var;
                rm2Var3.b(d7c.q1(e2 * e, gnVar.a(wr0Var.h, false)));
                rm2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                rm2Var3.draw(canvas);
                canvas.restore();
                f7 = 0.0f;
            } else {
                f7 = 0.0f;
            }
            if (e3 > f7) {
                int q12 = d7c.q1(e * e3, gnVar.a(wr0Var.h, false));
                hh1 hh1Var3 = hh1Var;
                hh1Var3.b(q12, 64);
                xr0Var = this;
                hh1Var3.a(cn.M(8.0f), canvas, rectF, xr0Var);
            } else {
                xr0Var = this;
            }
            if (vr0Var.m != d7c.q1(0.15f, wr0Var.h)) {
                int q13 = d7c.q1(0.15f, wr0Var.h);
                vr0Var.m = q13;
                k3aVar = k3aVar2;
                i4 = 1;
                d7c.G1(k3aVar, q13, true);
            } else {
                k3aVar = k3aVar2;
                i4 = 1;
            }
            k3aVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            k3aVar.draw(canvas);
            canvas.restore();
            if (i8 != 0) {
                i5 = -1;
            } else {
                i5 = i4;
            }
            i7 = i9 + i5;
            xr0Var2 = xr0Var;
            i6 = i4;
            vr0VarArr = vr0VarArr2;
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
        boolean z = ((wr0) lrVar.c).a;
        if (!z && !((wr0) lrVar.d).a) {
            i = 0;
        } else {
            i = 1;
        }
        if (z) {
            wr0 wr0Var = (wr0) lrVar.d;
            if (wr0Var.a && ("top".equalsIgnoreCase(wr0Var.i) || "bottom".equalsIgnoreCase(((wr0) this.e.d).i))) {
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
        cxc cxcVar;
        boolean z;
        if (motionEvent.getAction() == 0) {
            vr0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{16842919, 16842910});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                vr0 a2 = a(motionEvent.getX(), motionEvent.getY());
                vr0 vr0Var = this.h;
                if (a2 == vr0Var && (cxcVar = this.n) != null) {
                    if (vr0Var == this.f[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cxcVar.a(Boolean.valueOf(z));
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

    public void setOnButtonClickListener(cxc cxcVar) {
        this.n = cxcVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        vr0[] vr0VarArr = this.f;
        vr0 vr0Var = vr0VarArr[0];
        if (vr0Var.n != drawable && vr0Var.o != drawable) {
            vr0 vr0Var2 = vr0VarArr[1];
            if (vr0Var2.n != drawable && vr0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
