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
public final class yfa extends FrameLayout implements h0c {
    public final ke7 E;
    public final gn F;
    public final gn G;
    public final gn H;
    public final io I;
    public final tx9 a;
    public final int b;
    public int c;
    public final int d;
    public final xxa e;
    public final xxa f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final k0c x;
    public boolean y;

    public yfa(defpackage.k0c r22, android.content.Context r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yfa.<init>(k0c, android.content.Context, boolean, boolean):void");
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        long j;
        pk6 h = qk6.f(this.d).h(this.n);
        if (h != null) {
            if (this.w) {
                String M0 = wi6.M0(2131744319, null);
                TLRPC.Message message = h.h.k;
                int i = message.edit_date;
                if (i != 0) {
                    j = i;
                } else {
                    j = message.date;
                }
                b(M0, wi6.D(j));
                return;
            }
            b(wi6.M0(2131744978, null), wi6.M0(2131744977, null));
            return;
        }
        b(wi6.M0(2131745202, null), wi6.M0(2131745197, null));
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
            ke7 ke7Var = this.E;
            bm.r(ke7Var);
            bm.h3(ke7Var, 1000L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.E);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        int i;
        Paint U0;
        float M;
        int i2;
        boolean z = this.y;
        k0c k0cVar = this.x;
        if (z && (U0 = p0c.U0(k0cVar)) != null) {
            if (wi6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(73.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (wi6.a0) {
                i2 = bm.M(73.0f);
            } else {
                i2 = 0;
            }
            float f3 = M;
            canvas2 = canvas;
            canvas2.drawRect(f3, measuredHeight, measuredWidth - i2, getMeasuredHeight(), U0);
        } else {
            canvas2 = canvas;
        }
        if (!this.w) {
            int i3 = this.d;
            pk6 h = qk6.f(i3).h(this.n);
            gn gnVar = this.F;
            float f4 = gnVar.c;
            int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
            gn gnVar2 = this.G;
            if (h != null && (i = h.c) >= currentTime && h.d != Integer.MAX_VALUE) {
                f4 = Math.abs(i - currentTime) / h.d;
                f = gnVar2.e(true);
            } else {
                gnVar2.getClass();
                f = gnVar2.f(false, 0.0f);
            }
            float f5 = f;
            float f6 = f4;
            if (f5 <= 0.0f) {
                return;
            }
            boolean z2 = wi6.a0;
            RectF rectF = this.r;
            if (z2) {
                rectF.set(bm.M(13.0f), (getMeasuredHeight() / 2.0f) - bm.M(15.0f), bm.M(43.0f), (getMeasuredHeight() / 2.0f) + bm.M(15.0f));
            } else {
                rectF.set(getMeasuredWidth() - bm.M(43.0f), (getMeasuredHeight() / 2.0f) - bm.M(15.0f), getMeasuredWidth() - bm.M(13.0f), (getMeasuredHeight() / 2.0f) + bm.M(15.0f));
            }
            canvas2.save();
            float V1 = bm.V1(0.6f, 1.0f, f5);
            canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
            int u0 = p0c.u0(p0c.bj, k0cVar);
            p0c.f2.setColor(u0);
            int alpha = p0c.f2.getAlpha();
            float f7 = alpha;
            p0c.f2.setAlpha((int) (0.2f * f7 * f5));
            canvas2.drawArc(this.r, -90.0f, 360.0f, false, p0c.f2);
            p0c.f2.setAlpha((int) (f7 * f5));
            canvas.drawArc(this.r, -90.0f, gnVar.f(false, f6) * (-360.0f), false, p0c.f2);
            p0c.f2.setAlpha(alpha);
            io ioVar = this.I;
            if (h != null) {
                ioVar.t(wi6.C(Math.abs(h.c - currentTime)), true, true);
            }
            int length = ioVar.i.length();
            if (length > 4) {
                f2 = 0.75f;
            } else if (length > 3) {
                f2 = 0.85f;
            } else {
                f2 = 1.0f;
            }
            float f8 = this.H.f(false, f2);
            canvas.scale(f8, f8, rectF.centerX(), rectF.centerY());
            ioVar.u(u0);
            ioVar.C = (int) (f5 * 255.0f);
            ioVar.setBounds((int) rectF.left, (int) (rectF.centerY() - bm.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + bm.M(12.0f)));
            ioVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), 1073741824));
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
        if (qk6.f(this.d).h(this.n) == null) {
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
        tx9 tx9Var = this.a;
        if (tx9Var != null) {
            try {
                int i = this.b;
                if (i >= 0 && (u0 = p0c.u0(i, this.x)) != this.c) {
                    this.c = u0;
                    p0c.F1(tx9Var, u0, false);
                    p0c.F1(tx9Var, u0, true);
                    ImageView imageView = this.h;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.I && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
