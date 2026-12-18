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
public abstract class yq0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final hn c;
    public final gm d;
    public lq e;
    public final wq0[] f;
    public wq0 h;
    public yvc n;
    public Runnable r;

    public yq0(Context context, f6c f6cVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        i83 i83Var = i83.h;
        this.c = new hn(this, 0L, 320L, i83Var);
        this.d = new gm(this, 320L, i83Var, 0);
        lq lqVar = new lq((byte) 2, false);
        lqVar.c = new Object();
        lqVar.d = new Object();
        this.e = lqVar;
        this.f = r9;
        setWillNotDraw(false);
        paint2.setColor(j6c.p1(0.1f, -16777216));
        lq lqVar2 = this.e;
        int u0 = j6c.u0(j6c.X5, f6cVar);
        lqVar2.b = u0;
        paint.setColor(u0);
        wq0[] wq0VarArr = {new wq0(this), new wq0(this)};
    }

    public static void b(jo joVar, xq0 xq0Var, boolean z) {
        joVar.a();
        if (xq0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) xq0Var.e);
            spannableStringBuilder.setSpan(new cn(xq0Var.f, 1.4f, joVar.a.getFontMetricsInt()), 0, 1, 33);
            joVar.t(spannableStringBuilder, z, true);
            return;
        }
        joVar.t(xq0Var.e, z, true);
    }

    public final wq0 a(float f, float f2) {
        Object obj;
        int i = 0;
        while (true) {
            wq0[] wq0VarArr = this.f;
            if (i < wq0VarArr.length) {
                lq lqVar = this.e;
                if (i == 0) {
                    obj = lqVar.c;
                } else {
                    obj = lqVar.d;
                }
                xq0 xq0Var = (xq0) obj;
                if (wq0VarArr[i].a.contains(f, f2) && xq0Var.a && xq0Var.b) {
                    return wq0VarArr[i];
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
        lg1 lg1Var;
        float f;
        float e;
        int i2;
        ql2 ql2Var;
        float f2;
        float e2;
        int i3;
        float f3;
        float e3;
        float f4;
        yq0 yq0Var;
        w2a w2aVar;
        int i4;
        int i5;
        yq0 yq0Var2 = this;
        float height = yq0Var2.getHeight() - yq0Var2.c.e(false, yq0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, yq0Var2.getWidth(), height, yq0Var2.b);
        int a = yq0Var2.d.a(yq0Var2.e.b, false);
        Paint paint = yq0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, yq0Var2.getWidth(), yq0Var2.getHeight(), paint);
        float f5 = height;
        String str = ((xq0) yq0Var2.e.d).i;
        wq0[] wq0VarArr = yq0Var2.f;
        int i6 = 1;
        if (wq0VarArr[1].b.c < wq0VarArr[0].b.c) {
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
            wq0 wq0Var = wq0VarArr[i7];
            lq lqVar = yq0Var2.e;
            if (i7 == 0) {
                obj = lqVar.c;
            } else {
                obj = lqVar.d;
            }
            xq0 xq0Var = (xq0) obj;
            hn hnVar = wq0Var.b;
            lg1 lg1Var2 = wq0Var.p;
            Paint paint2 = wq0Var.k;
            w2a w2aVar2 = wq0Var.n;
            ql2 ql2Var2 = wq0Var.o;
            gm gmVar = wq0Var.g;
            jo joVar = wq0Var.l;
            wq0[] wq0VarArr2 = wq0VarArr;
            RectF rectF = wq0Var.a;
            float f6 = f5;
            float d = hnVar.d(xq0Var.a);
            boolean z = xq0Var.a;
            int i8 = i;
            hn hnVar2 = wq0Var.c;
            int i9 = i7;
            if (!z) {
                e = hnVar2.c;
                lg1Var = lg1Var2;
            } else {
                lq lqVar2 = yq0Var2.e;
                lg1Var = lg1Var2;
                if (((xq0) lqVar2.d).a && ((xq0) lqVar2.c).a) {
                    if (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    f = i2;
                } else {
                    f = 0.0f;
                }
                e = hnVar2.e(false, f);
            }
            boolean z2 = xq0Var.a;
            hn hnVar3 = wq0Var.d;
            if (!z2) {
                e2 = hnVar3.c;
                ql2Var = ql2Var2;
            } else {
                lq lqVar3 = yq0Var2.e;
                ql2Var = ql2Var2;
                if (((xq0) lqVar3.d).a && ((xq0) lqVar3.c).a) {
                    if (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    f2 = i3;
                } else {
                    f2 = 0.0f;
                }
                e2 = hnVar3.e(false, f2);
            }
            boolean z3 = xq0Var.a;
            hn hnVar4 = wq0Var.e;
            if (!z3) {
                e3 = hnVar4.c;
            } else {
                lq lqVar4 = yq0Var2.e;
                if (((xq0) lqVar4.d).a && ((xq0) lqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                e3 = hnVar4.e(false, f3);
            }
            float U1 = cm.U1((getWidth() - cm.M(26.0f)) / 2.0f, getWidth() - cm.M(16.0f), e3) / 2.0f;
            float U12 = cm.U1(cm.M(8.0f), ((getWidth() - cm.M(26.0f)) / 2.0f) + cm.M(18.0f), e) + U1;
            float M = cm.M(44.0f) / 2.0f;
            float X1 = f6 + cm.X1(e2, cm.M(7.0f), cm.M(58.0f)) + M;
            rectF.set(U12 - U1, X1 - M, U1 + U12, M + X1);
            float d2 = wq0Var.h.d(xq0Var.c);
            float d3 = wq0Var.i.d(xq0Var.d);
            canvas.save();
            float U13 = cm.U1(0.7f, 1.0f, d) * wq0Var.j.a(0.02f);
            canvas.scale(U13, U13, U12, X1);
            paint2.setColor(j6c.p1(d, wq0Var.f.a(xq0Var.g, false)));
            canvas.drawRoundRect(rectF, cm.M(9.0f), cm.M(9.0f), paint2);
            if (d2 < 1.0f) {
                canvas.save();
                float f7 = 1.0f - d2;
                float U14 = cm.U1(0.75f, 1.0f, f7);
                canvas.scale(U14, U14, U12, X1);
                canvas.translate(0.0f, cm.M(-10.0f) * d2);
                float f8 = f7 * d;
                int p1 = j6c.p1(f8, gmVar.a(xq0Var.h, false));
                if (joVar.a0 != p1) {
                    joVar.a0 = p1;
                    joVar.b0 = new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN);
                }
                joVar.u(j6c.p1(f8, gmVar.a(xq0Var.h, false)));
                joVar.p(rectF);
                joVar.draw(canvas);
                canvas.restore();
            }
            if (d2 > 0.0f) {
                canvas.save();
                float U15 = cm.U1(0.75f, 1.0f, d2);
                canvas.scale(U15, U15, U12, X1);
                canvas.translate(0.0f, (1.0f - d2) * cm.M(10.0f));
                ql2 ql2Var3 = ql2Var;
                ql2Var3.b(j6c.p1(d2 * d, gmVar.a(xq0Var.h, false)));
                ql2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                ql2Var3.draw(canvas);
                canvas.restore();
                f4 = 0.0f;
            } else {
                f4 = 0.0f;
            }
            if (d3 > f4) {
                int p12 = j6c.p1(d * d3, gmVar.a(xq0Var.h, false));
                lg1 lg1Var3 = lg1Var;
                lg1Var3.b(p12, 64);
                yq0Var = this;
                lg1Var3.a(cm.M(8.0f), canvas, rectF, yq0Var);
            } else {
                yq0Var = this;
            }
            if (wq0Var.m != j6c.p1(0.15f, xq0Var.h)) {
                int p13 = j6c.p1(0.15f, xq0Var.h);
                wq0Var.m = p13;
                w2aVar = w2aVar2;
                i4 = 1;
                j6c.F1(w2aVar, p13, true);
            } else {
                w2aVar = w2aVar2;
                i4 = 1;
            }
            w2aVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            w2aVar.draw(canvas);
            canvas.restore();
            if (i8 != 0) {
                i5 = -1;
            } else {
                i5 = i4;
            }
            i7 = i9 + i5;
            yq0Var2 = yq0Var;
            i6 = i4;
            wq0VarArr = wq0VarArr2;
            f5 = f6;
            i = i8;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        int i;
        lq lqVar = this.e;
        boolean z = ((xq0) lqVar.c).a;
        if (!z && !((xq0) lqVar.d).a) {
            i = 0;
        } else {
            i = 1;
        }
        if (z) {
            xq0 xq0Var = (xq0) lqVar.d;
            if (xq0Var.a && ("top".equalsIgnoreCase(xq0Var.i) || "bottom".equalsIgnoreCase(((xq0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return cm.M(58.0f);
        }
        return cm.M(109.0f);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(109.0f) + 1, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yvc yvcVar;
        boolean z;
        if (motionEvent.getAction() == 0) {
            wq0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{16842919, 16842910});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                wq0 a2 = a(motionEvent.getX(), motionEvent.getY());
                wq0 wq0Var = this.h;
                if (a2 == wq0Var && (yvcVar = this.n) != null) {
                    if (wq0Var == this.f[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yvcVar.a(Boolean.valueOf(z));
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

    public void setOnButtonClickListener(yvc yvcVar) {
        this.n = yvcVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        wq0[] wq0VarArr = this.f;
        wq0 wq0Var = wq0VarArr[0];
        if (wq0Var.n != drawable && wq0Var.o != drawable) {
            wq0 wq0Var2 = wq0VarArr[1];
            if (wq0Var2.n != drawable && wq0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
