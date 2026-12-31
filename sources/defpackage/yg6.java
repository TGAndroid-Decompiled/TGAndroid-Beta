package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class yg6 extends FrameLayout {
    public static zm4 y;
    public final xo a;
    public final xo b;
    public final wf0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final wue f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public yg6(Context context, wue wueVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        this.w = 0.0f;
        this.f = wueVar;
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        ShapeDrawable I = ave.I(pm.M(42.0f), -1);
        this.d = I;
        wf0Var.setBackground(I);
        wf0Var.u(pm.M(30.0f), pm.M(30.0f));
        boolean z = rf6.a0;
        if (z) {
            i = 5;
        } else {
            i = 3;
        }
        int i8 = i | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 15.0f;
        }
        if (z) {
            f2 = 15.0f;
        } else {
            f2 = 0.0f;
        }
        addView(wf0Var, g2i.d(42, 42.0f, i8, f, 11.0f, f2, 0.0f));
        xo xoVar = new xo(context, true, true, true);
        this.a = xoVar;
        t43 t43Var = t43.h;
        xoVar.b(0.4f, 350L, t43Var);
        xoVar.setScaleProperty(0.6f);
        xoVar.setTextSize(pm.M(16.0f));
        xoVar.setEllipsizeByGradient(true);
        bwe.U(xoVar, ave.A6, wueVar);
        xoVar.setTypeface(pm.o());
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        xoVar.setGravity(i2);
        xoVar.getDrawable().N = pm.q.x;
        ws7.i(xoVar);
        boolean z2 = rf6.a0;
        if (z2) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i9 = i3 | 48;
        if (z2) {
            i4 = 16;
        } else {
            i4 = 73;
        }
        float f3 = i4;
        if (z2) {
            i5 = 73;
        } else {
            i5 = 16;
        }
        addView(xoVar, g2i.d(-1, 22.0f, i9, f3, 10.0f, i5, 0.0f));
        xo xoVar2 = new xo(context, true, true, true);
        this.b = xoVar2;
        xoVar2.setScaleProperty(0.6f);
        xoVar2.b(0.4f, 350L, t43Var);
        xoVar2.setTextSize(pm.M(14.0f));
        xoVar2.setEllipsizeByGradient(true);
        bwe.U(xoVar2, ave.u6, wueVar);
        if (rf6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        xoVar2.setGravity(i6);
        boolean z3 = rf6.a0;
        int i10 = (z3 ? 5 : 3) | 48;
        if (z3) {
            i7 = 16;
        } else {
            i7 = 73;
        }
        addView(xoVar2, g2i.d(-1, 20.0f, i10, i7, 35.0f, z3 ? 73 : 16, 0.0f));
        wf0Var.setAlpha(this.w);
        xoVar.setAlpha(this.w);
        xoVar2.setAlpha(this.w);
    }

    public final void a(mgc mgcVar, int i, boolean z, boolean z2) {
        int i2;
        boolean z3;
        boolean z4;
        float f;
        long j;
        String str;
        String str2;
        String str3;
        int i3;
        boolean z5;
        CharSequence charSequence;
        boolean z6;
        this.e = z;
        xo xoVar = this.a;
        if (mgcVar != null) {
            if (TextUtils.equals(this.r, mgcVar.emoji) && TextUtils.equals(this.s, mgcVar.title)) {
                charSequence = this.n;
            } else {
                charSequence = mgcVar.title;
                if (!TextUtils.isEmpty(mgcVar.emoji)) {
                    charSequence = wx3.m(mgcVar.emoji + " " + ((Object) charSequence), xoVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = mgcVar.emoji;
                this.s = mgcVar.title;
                this.n = charSequence;
            }
            if (this.h && !rf6.a0 && z2) {
                z6 = true;
            } else {
                z6 = false;
            }
            xoVar.c(charSequence, z6, true);
        }
        xo xoVar2 = this.b;
        if (mgcVar != null) {
            String str4 = mgcVar.address;
            if (this.h && !rf6.a0 && z2) {
                z5 = true;
            } else {
                z5 = false;
            }
            xoVar2.c(str4, z5, true);
        }
        int i4 = i % 7;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 != 4) {
                            if (i4 != 5) {
                                i2 = -1285237;
                            } else {
                                i2 = -12338729;
                            }
                        } else {
                            i2 = -7900675;
                        }
                    } else {
                        i2 = -13187226;
                    }
                } else {
                    i2 = -12214795;
                }
            } else {
                i2 = -868277;
            }
        } else {
            i2 = -1351584;
        }
        wf0 wf0Var = this.c;
        if (mgcVar != null && (str3 = mgcVar.icon) != null) {
            if (!"pin".equals(str3) && !"city".equals(mgcVar.icon) && !"country".equals(mgcVar.icon) && !mgcVar.icon.startsWith("emoji")) {
                wf0Var.p(mgcVar.icon, null, null);
            } else {
                if ("city".equals(mgcVar.icon)) {
                    i3 = 2131231648;
                } else if ("country".equals(mgcVar.icon)) {
                    i3 = 2131231649;
                } else {
                    i3 = 2131232570;
                }
                Drawable mutate = getResources().getDrawable(i3).mutate();
                bwe.x(this, mutate, ave.Wi, this.f, PorterDuff.Mode.MULTIPLY);
                in2 in2Var = new in2(ave.I(pm.M(42.0f), 0), mutate);
                int M = pm.M(42.0f);
                int M2 = pm.M(42.0f);
                in2Var.h = M;
                in2Var.n = M2;
                int M3 = pm.M(24.0f);
                int M4 = pm.M(24.0f);
                in2Var.e = M3;
                in2Var.f = M4;
                wf0Var.setImageDrawable(in2Var);
            }
        }
        this.d.getPaint().setColor(i2);
        setWillNotDraw(false);
        if (mgcVar == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        setClickable(z3);
        ValueAnimator valueAnimator = this.x;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (mgcVar == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        final float f2 = this.w;
        if (z4) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        final float f3 = f;
        final long abs = Math.abs(f2 - f3) * 150.0f;
        this.x = ValueAnimator.ofFloat(f2, f3);
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = (float) (SystemClock.elapsedRealtime() - elapsedRealtime);
                long j2 = abs;
                float f4 = 1.0f;
                float min = Math.min(Math.max(elapsedRealtime2 / ((float) j2), 0.0f), 1.0f);
                if (j2 > 0) {
                    f4 = min;
                }
                float V1 = pm.V1(f2, f3, f4);
                yg6 yg6Var = yg6.this;
                yg6Var.w = V1;
                yg6Var.c.setAlpha(V1);
                yg6Var.a.setAlpha(yg6Var.w);
                yg6Var.b.setAlpha(yg6Var.w);
                yg6Var.invalidate();
            }
        });
        ValueAnimator valueAnimator2 = this.x;
        if (z4) {
            j = Long.MAX_VALUE;
        } else {
            j = abs;
        }
        valueAnimator2.setDuration(j);
        this.x.start();
        wf0Var.setAlpha(f2);
        xoVar.setAlpha(f2);
        xoVar2.setAlpha(f2);
        try {
            try {
                if (mgcVar == null) {
                    setContentDescription(null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (mgcVar != null && !TextUtils.isEmpty(mgcVar.title)) {
                        sb.append(mgcVar.title);
                    }
                    if (mgcVar != null) {
                        str = mgcVar.address;
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append((CharSequence) str);
                    }
                    if (sb.length() > 0) {
                        str2 = sb.toString();
                    } else {
                        str2 = null;
                    }
                    setContentDescription(str2);
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            setContentDescription(null);
        }
        invalidate();
    }

    public wf0 getImageView() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Paint c;
        float M;
        float width;
        zm4 zm4Var = y;
        wue wueVar = this.f;
        if (zm4Var == null) {
            zm4 zm4Var2 = new zm4(getContext(), wueVar);
            y = zm4Var2;
            zm4Var2.setIsSingleCell(true);
        }
        if (getParent() instanceof ViewGroup) {
            i = ((ViewGroup) getParent()).indexOfChild(this);
        } else {
            i = 0;
        }
        zm4 zm4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M2 = pm.M(56.0f);
        zm4Var3.S = measuredWidth;
        zm4Var3.T = measuredHeight;
        zm4Var3.U = M2 * (-i);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(pm.M(2.0f), qp8.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            if (wueVar == null) {
                c = null;
            } else {
                c = wueVar.c("paintDivider");
            }
            if (c == null) {
                c = ave.h0;
            }
            Paint paint = c;
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(72.0f);
            }
            float height = getHeight() - 1;
            if (rf6.a0) {
                width = getWidth() - pm.M(72.0f);
            } else {
                width = getWidth();
            }
            canvas.drawLine(M, height, width, getHeight() - 1, paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + (this.e ? 1 : 0), 1073741824));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
