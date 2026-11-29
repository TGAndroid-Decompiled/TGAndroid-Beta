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
import org.telegram.tgnet.TLRPC;
public final class xe6 extends FrameLayout {
    public static xl4 y;
    public final jo a;
    public final jo b;
    public final df0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final wqb f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public xe6(Context context, wqb wqbVar) {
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
        this.f = wqbVar;
        df0 df0Var = new df0(context);
        this.c = df0Var;
        ShapeDrawable K = brb.K(hm.L(42.0f), -1);
        this.d = K;
        df0Var.setBackground(K);
        df0Var.u(hm.L(30.0f), hm.L(30.0f));
        boolean z = nd6.a0;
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
        addView(df0Var, dve.d(42, 42.0f, i8, f, 11.0f, f2, 0.0f));
        jo joVar = new jo(context, true, true, true);
        this.a = joVar;
        r53 r53Var = r53.h;
        joVar.b(0.4f, 350L, r53Var);
        joVar.setScaleProperty(0.6f);
        joVar.setTextSize(hm.L(16.0f));
        joVar.setEllipsizeByGradient(true);
        asb.U(joVar, brb.G6, wqbVar);
        joVar.setTypeface(hm.o());
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        joVar.setGravity(i2);
        joVar.getDrawable().N = hm.q.x;
        op7.i(joVar);
        boolean z2 = nd6.a0;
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
        addView(joVar, dve.d(-1, 22.0f, i9, f3, 10.0f, i5, 0.0f));
        jo joVar2 = new jo(context, true, true, true);
        this.b = joVar2;
        joVar2.setScaleProperty(0.6f);
        joVar2.b(0.4f, 350L, r53Var);
        joVar2.setTextSize(hm.L(14.0f));
        joVar2.setEllipsizeByGradient(true);
        asb.U(joVar2, brb.A6, wqbVar);
        if (nd6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        joVar2.setGravity(i6);
        boolean z3 = nd6.a0;
        int i10 = (z3 ? 5 : 3) | 48;
        if (z3) {
            i7 = 16;
        } else {
            i7 = 73;
        }
        addView(joVar2, dve.d(-1, 20.0f, i10, i7, 35.0f, z3 ? 73 : 16, 0.0f));
        df0Var.setAlpha(this.w);
        joVar.setAlpha(this.w);
        joVar2.setAlpha(this.w);
    }

    public final void a(TLRPC.TL_messageMediaVenue tL_messageMediaVenue, int i, boolean z, boolean z2) {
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
        jo joVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = uw3.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), joVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            if (this.h && !nd6.a0 && z2) {
                z6 = true;
            } else {
                z6 = false;
            }
            joVar.c(charSequence, z6, true);
        }
        jo joVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            String str4 = tL_messageMediaVenue.address;
            if (this.h && !nd6.a0 && z2) {
                z5 = true;
            } else {
                z5 = false;
            }
            joVar2.c(str4, z5, true);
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
        df0 df0Var = this.c;
        if (tL_messageMediaVenue != null && (str3 = tL_messageMediaVenue.icon) != null) {
            if (!"pin".equals(str3) && !"city".equals(tL_messageMediaVenue.icon) && !"country".equals(tL_messageMediaVenue.icon) && !tL_messageMediaVenue.icon.startsWith("emoji")) {
                df0Var.p(tL_messageMediaVenue.icon, null, null);
            } else {
                if ("city".equals(tL_messageMediaVenue.icon)) {
                    i3 = 2131231643;
                } else if ("country".equals(tL_messageMediaVenue.icon)) {
                    i3 = 2131231644;
                } else {
                    i3 = 2131232556;
                }
                Drawable mutate = getResources().getDrawable(i3).mutate();
                asb.x(this, mutate, brb.ej, this.f, PorterDuff.Mode.MULTIPLY);
                go2 go2Var = new go2(brb.K(hm.L(42.0f), 0), mutate);
                int L = hm.L(42.0f);
                int L2 = hm.L(42.0f);
                go2Var.h = L;
                go2Var.n = L2;
                int L3 = hm.L(24.0f);
                int L4 = hm.L(24.0f);
                go2Var.e = L3;
                go2Var.f = L4;
                df0Var.setImageDrawable(go2Var);
            }
        }
        this.d.getPaint().setColor(i2);
        setWillNotDraw(false);
        if (tL_messageMediaVenue == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        setClickable(z3);
        ValueAnimator valueAnimator = this.x;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (tL_messageMediaVenue == null) {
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
                float R1 = hm.R1(f2, f3, f4);
                xe6 xe6Var = xe6.this;
                xe6Var.w = R1;
                xe6Var.c.setAlpha(R1);
                xe6Var.a.setAlpha(xe6Var.w);
                xe6Var.b.setAlpha(xe6Var.w);
                xe6Var.invalidate();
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
        df0Var.setAlpha(f2);
        joVar.setAlpha(f2);
        joVar2.setAlpha(f2);
        try {
            try {
                if (tL_messageMediaVenue == null) {
                    setContentDescription(null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (tL_messageMediaVenue != null && !TextUtils.isEmpty(tL_messageMediaVenue.title)) {
                        sb.append(tL_messageMediaVenue.title);
                    }
                    if (tL_messageMediaVenue != null) {
                        str = tL_messageMediaVenue.address;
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

    public df0 getImageView() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Paint d;
        float L;
        float width;
        xl4 xl4Var = y;
        wqb wqbVar = this.f;
        if (xl4Var == null) {
            xl4 xl4Var2 = new xl4(getContext(), wqbVar);
            y = xl4Var2;
            xl4Var2.setIsSingleCell(true);
        }
        if (getParent() instanceof ViewGroup) {
            i = ((ViewGroup) getParent()).indexOfChild(this);
        } else {
            i = 0;
        }
        xl4 xl4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int L2 = hm.L(56.0f);
        xl4Var3.P = measuredWidth;
        xl4Var3.Q = measuredHeight;
        xl4Var3.R = L2 * (-i);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(hm.L(2.0f), um8.D(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            if (wqbVar == null) {
                d = null;
            } else {
                d = wqbVar.d("paintDivider");
            }
            if (d == null) {
                d = brb.j0;
            }
            Paint paint = d;
            if (nd6.a0) {
                L = 0.0f;
            } else {
                L = hm.L(72.0f);
            }
            float height = getHeight() - 1;
            if (nd6.a0) {
                width = getWidth() - hm.L(72.0f);
            } else {
                width = getWidth();
            }
            canvas.drawLine(L, height, width, getHeight() - 1, paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(64.0f) + (this.e ? 1 : 0), 1073741824));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
