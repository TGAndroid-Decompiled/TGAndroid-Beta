package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class yea extends FrameLayout implements rle {
    public final oca H;
    public final sn I;
    public final sn J;
    public final sn K;
    public final uo L;
    public final qw9 a;
    public final int b;
    public int c;
    public final int d;
    public final bwa e;
    public final bwa f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final ule x;
    public boolean y;

    public yea(defpackage.ule r22, android.content.Context r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yea.<init>(ule, android.content.Context, boolean, boolean):void");
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        long j;
        yk6 h = zk6.f(this.d).h(this.n);
        if (h != null) {
            if (this.w) {
                String M0 = fj6.M0(2131744258, null);
                TLRPC.Message message = h.h.k;
                int i = message.edit_date;
                if (i != 0) {
                    j = i;
                } else {
                    j = message.date;
                }
                b(M0, fj6.D(j));
                return;
            }
            b(fj6.M0(2131744917, null), fj6.M0(2131744916, null));
            return;
        }
        b(fj6.M0(2131745141, null), fj6.M0(2131745136, null));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        int i = this.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public final void b(String str, String str2) {
        this.f.l(str, false);
        this.e.l(str2, false);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.r != null) {
            oca ocaVar = this.H;
            nm.r(ocaVar);
            nm.i3(ocaVar, 1000L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nm.r(this.H);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        int i;
        Paint V0;
        float M;
        int i2;
        boolean z = this.y;
        ule uleVar = this.x;
        if (z && (V0 = yle.V0(uleVar)) != null) {
            if (fj6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(73.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fj6.a0) {
                i2 = nm.M(73.0f);
            } else {
                i2 = 0;
            }
            float f3 = M;
            canvas2 = canvas;
            canvas2.drawRect(f3, measuredHeight, measuredWidth - i2, getMeasuredHeight(), V0);
        } else {
            canvas2 = canvas;
        }
        if (!this.w) {
            int i3 = this.d;
            yk6 h = zk6.f(i3).h(this.n);
            sn snVar = this.I;
            float f4 = snVar.c;
            int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
            sn snVar2 = this.J;
            if (h != null && (i = h.c) >= currentTime && h.d != Integer.MAX_VALUE) {
                f4 = Math.abs(i - currentTime) / h.d;
                f = snVar2.e(true);
            } else {
                snVar2.getClass();
                f = snVar2.f(false, 0.0f);
            }
            float f5 = f;
            float f6 = f4;
            if (f5 <= 0.0f) {
                return;
            }
            boolean z2 = fj6.a0;
            RectF rectF = this.r;
            if (z2) {
                rectF.set(nm.M(13.0f), (getMeasuredHeight() / 2.0f) - nm.M(15.0f), nm.M(43.0f), (getMeasuredHeight() / 2.0f) + nm.M(15.0f));
            } else {
                rectF.set(getMeasuredWidth() - nm.M(43.0f), (getMeasuredHeight() / 2.0f) - nm.M(15.0f), getMeasuredWidth() - nm.M(13.0f), (getMeasuredHeight() / 2.0f) + nm.M(15.0f));
            }
            canvas2.save();
            float V1 = nm.V1(0.6f, 1.0f, f5);
            canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
            int u0 = yle.u0(yle.bj, uleVar);
            yle.f2.setColor(u0);
            int alpha = yle.f2.getAlpha();
            float f7 = alpha;
            yle.f2.setAlpha((int) (0.2f * f7 * f5));
            canvas2.drawArc(this.r, -90.0f, 360.0f, false, yle.f2);
            yle.f2.setAlpha((int) (f7 * f5));
            canvas.drawArc(this.r, -90.0f, snVar.f(false, f6) * (-360.0f), false, yle.f2);
            yle.f2.setAlpha(alpha);
            uo uoVar = this.L;
            if (h != null) {
                uoVar.t(fj6.C(Math.abs(h.c - currentTime)), true, true);
            }
            int length = uoVar.i.length();
            if (length > 4) {
                f2 = 0.75f;
            } else if (length > 3) {
                f2 = 0.85f;
            } else {
                f2 = 1.0f;
            }
            float f8 = this.K.f(false, f2);
            canvas.scale(f8, f8, rectF.centerX(), rectF.centerY());
            uoVar.u(u0);
            uoVar.C = (int) (f5 * 255.0f);
            uoVar.setBounds((int) rectF.left, (int) (rectF.centerY() - nm.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + nm.M(12.0f)));
            uoVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(60.0f), 1073741824));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        float f;
        float f2;
        if (zk6.f(this.d).h(this.n) == null) {
            float f3 = 0.5f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            this.f.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.5f;
            }
            this.e.setAlpha(f2);
            if (z) {
                f3 = 1.0f;
            }
            this.h.setAlpha(f3);
        }
        if (this.s) {
            a();
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        qw9 qw9Var = this.a;
        if (qw9Var != null) {
            try {
                int i = this.b;
                if (i >= 0 && (u0 = yle.u0(i, this.x)) != this.c) {
                    this.c = u0;
                    yle.G1(qw9Var, u0, false);
                    yle.G1(qw9Var, u0, true);
                    ImageView imageView = this.h;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.L && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
