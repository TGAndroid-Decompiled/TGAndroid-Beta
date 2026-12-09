package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_keyboard;
public final class yr9 {
    public static final Paint C;
    public final int B;
    public final at9 a;
    public final boolean b;
    public final TL_keyboard.PageButton c;
    public int d;
    public int e;
    public final boolean f;
    public final boolean h;
    public final Drawable i;
    public final int j;
    public final int k;
    public final int l;
    public final PorterDuffColorFilter m;
    public PorterDuffColorFilter n;
    public int o;
    public final bt9 p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final Runnable t;
    public boolean u;
    public float v;
    public ValueAnimator w;
    public qg6 x;
    public boolean y;
    public final Paint g = new Paint(1);
    public final RectF z = new RectF();
    public final RectF A = new RectF();

    static {
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT);
        Paint paint = new Paint();
        C = paint;
        paint.setXfermode(porterDuffXfermode);
    }

    public yr9(defpackage.bt9 r17, int r18, android.text.SpannableStringBuilder r19, org.telegram.tgnet.tl.TL_keyboard.PageButton r20, org.telegram.tgnet.tl.TL_keyboard.InlineButtonType r21, org.telegram.tgnet.tl.TL_keyboard.RichButtonStyle r22, boolean r23, boolean r24, boolean r25, boolean r26, boolean r27, java.lang.Boolean r28, java.lang.Runnable r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yr9.<init>(bt9, int, android.text.SpannableStringBuilder, org.telegram.tgnet.tl.TL_keyboard$PageButton, org.telegram.tgnet.tl.TL_keyboard$InlineButtonType, org.telegram.tgnet.tl.TL_keyboard$RichButtonStyle, boolean, boolean, boolean, boolean, boolean, java.lang.Boolean, java.lang.Runnable):void");
    }

    public final void a(View view) {
        this.a.k(view);
    }

    public final void b(Canvas canvas) {
        float f;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z2;
        Canvas canvas2;
        int i5;
        float f2;
        int i6;
        int i7;
        float f3;
        float f4;
        PorterDuffColorFilter porterDuffColorFilter;
        if (this.u) {
            float f5 = this.v;
            if (f5 != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / bm.r) / 100.0f) + f5;
                this.v = min;
                this.v = Utilities.i(min, 1.0f, 0.0f);
                this.t.run();
            }
        }
        boolean z3 = this.f;
        if (z3) {
            f = 0.09f;
        } else {
            f = 0.04f;
        }
        float f6 = ((1.0f - this.v) * f) + (1.0f - f);
        canvas.save();
        if (f6 != 1.0f) {
            canvas.scale(f6, f6, this.e / 2.0f, d() / 2.0f);
        }
        boolean z4 = this.h;
        boolean z5 = true;
        boolean z6 = this.s;
        if (z4 && !z6) {
            z = true;
        } else {
            z = false;
        }
        int i8 = this.j;
        int i9 = this.k;
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, this.e, d(), null);
            i4 = i8;
            i3 = i9;
        } else {
            if (this.u) {
                i = i9;
                i2 = i;
            } else {
                i = i8;
                i2 = i9;
            }
            Paint paint = this.g;
            paint.setColor(i);
            if (!z6) {
                i3 = i2;
                i4 = i8;
                canvas.drawRoundRect(0.0f, 0.0f, this.e, d(), d() / 2.0f, d() / 2.0f, paint);
            } else {
                i3 = i2;
                i4 = i8;
            }
            c(canvas);
        }
        canvas.save();
        int j = j();
        int k = k();
        if (l() > Math.max(1, k() - j())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            canvas2 = canvas;
            canvas2.saveLayer(j, -bm.M(10.0f), k, bm.M(10.0f) + d(), null);
        } else {
            canvas2 = canvas;
        }
        canvas2.clipRect(j, -bm.M(10.0f), k, bm.M(10.0f) + d());
        canvas2.save();
        at9 at9Var = this.a;
        StaticLayout staticLayout = at9Var.b;
        ArrayList arrayList = at9Var.x;
        StaticLayout staticLayout2 = at9Var.b;
        int i10 = at9Var.f;
        if (staticLayout != null && staticLayout.getLineCount() > 0) {
            i5 = staticLayout.getLineBaseline(0);
        } else {
            i5 = -1;
        }
        if (at9Var.s <= 0) {
            z5 = false;
        }
        if (z5) {
            canvas2.translate(m() - i10, (d() - staticLayout2.getHeight()) / 2.0f);
        } else if (i5 > 0) {
            if (z3) {
                canvas2.translate(m() - i10, (-i5) + ((d() * 43) / 56));
            } else {
                canvas2.translate(m() - i10, (-i5) + ((d() * 65) / 102));
            }
        } else {
            canvas2.translate(m() - i10, ((d() - staticLayout2.getHeight()) / 2.0f) - bm.M(1.0f));
        }
        at9Var.d(canvas2, at9Var.T);
        bt9 bt9Var = this.p;
        if (bt9Var.E()) {
            if (z5) {
                f4 = 0.0f;
            } else if (z6) {
                f4 = 0.66f;
            } else {
                f4 = 2.0f;
            }
            canvas2.translate(0.0f, bm.M(f4));
            StaticLayout staticLayout3 = at9Var.b;
            if (z6) {
                int i11 = staticLayout3.getPaint().linkColor;
                if (this.o != i11 || (porterDuffColorFilter = this.n) == null) {
                    this.o = i11;
                    porterDuffColorFilter = new PorterDuffColorFilter(i11, PorterDuff.Mode.SRC_IN);
                    this.n = porterDuffColorFilter;
                }
                f2 = 2.0f;
                i6 = k;
                bn.drawAnimatedEmojis(canvas2, at9Var.b, at9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                canvas2 = canvas;
            } else {
                f2 = 2.0f;
                i6 = k;
                canvas2 = canvas;
                bn.drawAnimatedEmojis(canvas2, staticLayout3, at9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, this.m);
            }
        } else {
            f2 = 2.0f;
            i6 = k;
        }
        canvas2.restore();
        if (z2) {
            RectF rectF = this.A;
            rectF.set(i6 - bm.M(8.0f), 0.0f, i6, d());
            bt9Var.z.r(canvas2, rectF, 2, 1.0f);
            canvas2.restore();
        }
        canvas2.restore();
        Drawable drawable = this.i;
        if (drawable != null) {
            float M = this.e - bm.M(12.33f);
            if (z3) {
                f3 = 9.33f;
            } else {
                f3 = 11.66f;
            }
            mt3.d(drawable, M, bm.M(f3), 17);
            drawable.draw(canvas2);
        }
        if (z) {
            if (this.u) {
                i7 = i3;
            } else {
                i7 = i4;
            }
            Paint paint2 = C;
            paint2.setColor(i7);
            canvas2.drawRoundRect(0.0f, 0.0f, this.e, d(), d() / f2, d() / f2, paint2);
            canvas.restore();
            c(canvas);
        }
        canvas.restore();
    }

    public final void c(Canvas canvas) {
        boolean z;
        vd2 vd2Var;
        TL_keyboard.PageButton pageButton = this.c;
        if (pageButton != null && (vd2Var = this.p.E) != null && vd2Var.O0(pageButton)) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.y;
        Runnable runnable = this.t;
        if (z2 != z) {
            this.y = z;
            qg6 qg6Var = this.x;
            if (z) {
                if (qg6Var == null) {
                    qg6 qg6Var2 = new qg6();
                    this.x = qg6Var2;
                    qg6Var2.D = true;
                    qg6Var2.x.setStrokeWidth(bm.O(1.25f));
                } else {
                    qg6Var.b = -1L;
                    qg6Var.c = -1L;
                }
            } else if (qg6Var != null) {
                qg6Var.a();
            }
            runnable.run();
        }
        qg6 qg6Var3 = this.x;
        if (qg6Var3 != null) {
            if (z || qg6Var3.d()) {
                float strokeWidth = this.x.x.getStrokeWidth();
                RectF rectF = this.z;
                rectF.set(0.0f, 0.0f, this.e, d());
                float f = strokeWidth / 2.0f;
                rectF.inset(f, f);
                this.x.h((d() / 2.0f) - f);
                this.x.e(rectF);
                qg6 qg6Var4 = this.x;
                int i = this.l;
                qg6Var4.g(nwb.r1(0.07f, i), nwb.r1(0.175f, i), nwb.r1(0.175f, i), nwb.r1(0.42f, i));
                this.x.setAlpha(255);
                this.x.draw(canvas);
                runnable.run();
            }
        }
    }

    public final int d() {
        float f;
        boolean z = this.f;
        bt9 bt9Var = this.p;
        if (z) {
            f = bt9Var.M * 1.166666f;
        } else {
            f = bt9Var.M + 18;
        }
        return bm.M(f);
    }

    public final int e() {
        if (this.i != null) {
            return (bm.M(11.66f) / 2) + bm.M(12.33f);
        }
        return 0;
    }

    public final int f() {
        return Math.min(i(), e() + d());
    }

    public final int g() {
        float f;
        if (this.s) {
            return 0;
        }
        boolean z = this.q;
        boolean z2 = this.f;
        if (z && z2) {
            return bm.M(4.0f);
        }
        if (z2) {
            return bm.M(7.0f);
        }
        if (this.i != null) {
            f = 26.0f;
        } else {
            f = 20.0f;
        }
        return bm.M(f);
    }

    public final int h() {
        float f;
        int i = 0;
        if (this.s) {
            return 0;
        }
        boolean z = this.r;
        Drawable drawable = this.i;
        boolean z2 = this.f;
        if (z && z2) {
            if (drawable != null) {
                i = 14;
            }
            return bm.M(i + 4);
        } else if (z2) {
            if (drawable != null) {
                i = 14;
            }
            return bm.M(i + 7);
        } else {
            if (drawable != null) {
                f = 26.0f;
            } else {
                f = 20.0f;
            }
            return bm.M(f);
        }
    }

    public final int i() {
        int g = g() + l();
        return Math.min(this.B, h() + g);
    }

    public final int j() {
        if (this.s) {
            return 0;
        }
        if (this.f) {
            return g();
        }
        return bm.M(8.0f);
    }

    public final int k() {
        int max;
        if (this.s) {
            return this.e;
        }
        int i = this.e;
        if (this.f) {
            max = h();
        } else {
            max = Math.max(bm.M(8.0f), e());
        }
        return i - max;
    }

    public final int l() {
        at9 at9Var = this.a;
        return at9Var.h - at9Var.f;
    }

    public final float m() {
        if (this.f) {
            return g();
        }
        if (l() > Math.max(1, k() - j())) {
            return j();
        }
        int i = this.e;
        if (this.i == null) {
            return (i - l()) / 2.0f;
        }
        return Math.max(Math.min((i - l()) / 2.0f, (this.e - e()) - l()), bm.M(8.0f));
    }

    public final void n(boolean z) {
        float f;
        long j;
        if (this.u != z) {
            this.u = z;
            this.t.run();
            if (z) {
                ValueAnimator valueAnimator = this.w;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.w.cancel();
                    this.w = null;
                    return;
                }
                return;
            }
            float f2 = this.v;
            if (f2 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, 0.0f);
                this.w = ofFloat;
                ofFloat.addUpdateListener(new f09(this, (byte) 15));
                this.w.addListener(new h39(this, (byte) 7));
                ValueAnimator valueAnimator2 = this.w;
                boolean z2 = this.f;
                if (z2) {
                    f = 3.5f;
                } else {
                    f = 2.0f;
                }
                valueAnimator2.setInterpolator(new OvershootInterpolator(f));
                ValueAnimator valueAnimator3 = this.w;
                if (z2) {
                    j = 420;
                } else {
                    j = 350;
                }
                valueAnimator3.setDuration(j);
                this.w.start();
            }
        }
    }
}
