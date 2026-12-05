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
public abstract class xp0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final um c;
    public final tl d;
    public xp e;
    public final vp0[] f;
    public vp0 h;
    public fkc n;
    public Runnable r;

    public xp0(Context context, hvb hvbVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        j63 j63Var = j63.h;
        this.c = new um(this, 0L, 320L, j63Var);
        this.d = new tl(this, 320L, j63Var, 0);
        xp xpVar = new xp((byte) 2, false);
        xpVar.c = new Object();
        xpVar.d = new Object();
        this.e = xpVar;
        this.f = r9;
        setWillNotDraw(false);
        paint2.setColor(lvb.p1(0.1f, -16777216));
        xp xpVar2 = this.e;
        int v0 = lvb.v0(lvb.d6, hvbVar);
        xpVar2.b = v0;
        paint.setColor(v0);
        vp0[] vp0VarArr = {new vp0(this), new vp0(this)};
    }

    public static void b(un unVar, wp0 wp0Var, boolean z) {
        unVar.a();
        if (wp0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) wp0Var.e);
            spannableStringBuilder.setSpan(new pm(wp0Var.f, 1.4f, unVar.a.getFontMetricsInt()), 0, 1, 33);
            unVar.t(spannableStringBuilder, z, true);
            return;
        }
        unVar.t(wp0Var.e, z, true);
    }

    public final vp0 a(float f, float f2) {
        Object obj;
        int i = 0;
        while (true) {
            vp0[] vp0VarArr = this.f;
            if (i < vp0VarArr.length) {
                xp xpVar = this.e;
                if (i == 0) {
                    obj = xpVar.c;
                } else {
                    obj = xpVar.d;
                }
                wp0 wp0Var = (wp0) obj;
                if (vp0VarArr[i].a.contains(f, f2) && wp0Var.a && wp0Var.b) {
                    return vp0VarArr[i];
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
        xp0 xp0Var;
        fg0 fg0Var;
        int i4;
        int i5;
        xp0 xp0Var2 = this;
        float height = xp0Var2.getHeight() - xp0Var2.c.e(false, xp0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, xp0Var2.getWidth(), height, xp0Var2.b);
        int a = xp0Var2.d.a(xp0Var2.e.b, false);
        Paint paint = xp0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, xp0Var2.getWidth(), xp0Var2.getHeight(), paint);
        float f5 = height;
        String str = ((wp0) xp0Var2.e.d).i;
        vp0[] vp0VarArr = xp0Var2.f;
        int i6 = 1;
        if (vp0VarArr[1].b.c < vp0VarArr[0].b.c) {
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
            vp0 vp0Var = vp0VarArr[i7];
            xp xpVar = xp0Var2.e;
            if (i7 == 0) {
                obj = xpVar.c;
            } else {
                obj = xpVar.d;
            }
            wp0 wp0Var = (wp0) obj;
            um umVar = vp0Var.b;
            gf1 gf1Var2 = vp0Var.p;
            Paint paint2 = vp0Var.k;
            fg0 fg0Var2 = vp0Var.n;
            sj2 sj2Var2 = vp0Var.o;
            tl tlVar = vp0Var.g;
            un unVar = vp0Var.l;
            vp0[] vp0VarArr2 = vp0VarArr;
            RectF rectF = vp0Var.a;
            float f6 = f5;
            float d = umVar.d(wp0Var.a);
            boolean z = wp0Var.a;
            int i8 = i;
            um umVar2 = vp0Var.c;
            int i9 = i7;
            if (!z) {
                e = umVar2.c;
                gf1Var = gf1Var2;
            } else {
                xp xpVar2 = xp0Var2.e;
                gf1Var = gf1Var2;
                if (((wp0) xpVar2.d).a && ((wp0) xpVar2.c).a) {
                    if (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    f = i2;
                } else {
                    f = 0.0f;
                }
                e = umVar2.e(false, f);
            }
            boolean z2 = wp0Var.a;
            um umVar3 = vp0Var.d;
            if (!z2) {
                e2 = umVar3.c;
                sj2Var = sj2Var2;
            } else {
                xp xpVar3 = xp0Var2.e;
                sj2Var = sj2Var2;
                if (((wp0) xpVar3.d).a && ((wp0) xpVar3.c).a) {
                    if (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    f2 = i3;
                } else {
                    f2 = 0.0f;
                }
                e2 = umVar3.e(false, f2);
            }
            boolean z3 = wp0Var.a;
            um umVar4 = vp0Var.e;
            if (!z3) {
                e3 = umVar4.c;
            } else {
                xp xpVar4 = xp0Var2.e;
                if (((wp0) xpVar4.d).a && ((wp0) xpVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                e3 = umVar4.e(false, f3);
            }
            float T1 = pl.T1((getWidth() - pl.M(26.0f)) / 2.0f, getWidth() - pl.M(16.0f), e3) / 2.0f;
            float T12 = pl.T1(pl.M(8.0f), ((getWidth() - pl.M(26.0f)) / 2.0f) + pl.M(18.0f), e) + T1;
            float M = pl.M(44.0f) / 2.0f;
            float W1 = f6 + pl.W1(e2, pl.M(7.0f), pl.M(58.0f)) + M;
            rectF.set(T12 - T1, W1 - M, T1 + T12, M + W1);
            float d2 = vp0Var.h.d(wp0Var.c);
            float d3 = vp0Var.i.d(wp0Var.d);
            canvas.save();
            float T13 = pl.T1(0.7f, 1.0f, d) * vp0Var.j.a(0.02f);
            canvas.scale(T13, T13, T12, W1);
            paint2.setColor(lvb.p1(d, vp0Var.f.a(wp0Var.g, false)));
            canvas.drawRoundRect(rectF, pl.M(9.0f), pl.M(9.0f), paint2);
            if (d2 < 1.0f) {
                canvas.save();
                float f7 = 1.0f - d2;
                float T14 = pl.T1(0.75f, 1.0f, f7);
                canvas.scale(T14, T14, T12, W1);
                canvas.translate(0.0f, pl.M(-10.0f) * d2);
                float f8 = f7 * d;
                int p1 = lvb.p1(f8, tlVar.a(wp0Var.h, false));
                if (unVar.a0 != p1) {
                    unVar.a0 = p1;
                    unVar.b0 = new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN);
                }
                unVar.u(lvb.p1(f8, tlVar.a(wp0Var.h, false)));
                unVar.p(rectF);
                unVar.draw(canvas);
                canvas.restore();
            }
            if (d2 > 0.0f) {
                canvas.save();
                float T15 = pl.T1(0.75f, 1.0f, d2);
                canvas.scale(T15, T15, T12, W1);
                canvas.translate(0.0f, (1.0f - d2) * pl.M(10.0f));
                sj2 sj2Var3 = sj2Var;
                sj2Var3.b(lvb.p1(d2 * d, tlVar.a(wp0Var.h, false)));
                sj2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                sj2Var3.draw(canvas);
                canvas.restore();
                f4 = 0.0f;
            } else {
                f4 = 0.0f;
            }
            if (d3 > f4) {
                int p12 = lvb.p1(d * d3, tlVar.a(wp0Var.h, false));
                gf1 gf1Var3 = gf1Var;
                gf1Var3.b(p12, 64);
                xp0Var = this;
                gf1Var3.a(pl.M(8.0f), canvas, rectF, xp0Var);
            } else {
                xp0Var = this;
            }
            if (vp0Var.m != lvb.p1(0.15f, wp0Var.h)) {
                int p13 = lvb.p1(0.15f, wp0Var.h);
                vp0Var.m = p13;
                fg0Var = fg0Var2;
                i4 = 1;
                lvb.F1(fg0Var, p13, true);
            } else {
                fg0Var = fg0Var2;
                i4 = 1;
            }
            fg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            fg0Var.draw(canvas);
            canvas.restore();
            if (i8 != 0) {
                i5 = -1;
            } else {
                i5 = i4;
            }
            i7 = i9 + i5;
            xp0Var2 = xp0Var;
            i6 = i4;
            vp0VarArr = vp0VarArr2;
            f5 = f6;
            i = i8;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        int i;
        xp xpVar = this.e;
        boolean z = ((wp0) xpVar.c).a;
        if (!z && !((wp0) xpVar.d).a) {
            i = 0;
        } else {
            i = 1;
        }
        if (z) {
            wp0 wp0Var = (wp0) xpVar.d;
            if (wp0Var.a && ("top".equalsIgnoreCase(wp0Var.i) || "bottom".equalsIgnoreCase(((wp0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return pl.M(58.0f);
        }
        return pl.M(109.0f);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), xq8.E(109.0f, 1, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fkc fkcVar;
        boolean z;
        if (motionEvent.getAction() == 0) {
            vp0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{16842919, 16842910});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                vp0 a2 = a(motionEvent.getX(), motionEvent.getY());
                vp0 vp0Var = this.h;
                if (a2 == vp0Var && (fkcVar = this.n) != null) {
                    if (vp0Var == this.f[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    fkcVar.a(Boolean.valueOf(z));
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

    public void setOnButtonClickListener(fkc fkcVar) {
        this.n = fkcVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        vp0[] vp0VarArr = this.f;
        vp0 vp0Var = vp0VarArr[0];
        if (vp0Var.n != drawable && vp0Var.o != drawable) {
            vp0 vp0Var2 = vp0VarArr[1];
            if (vp0Var2.n != drawable && vp0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
