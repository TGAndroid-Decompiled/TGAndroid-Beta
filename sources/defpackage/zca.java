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
public final class zca extends FrameLayout implements fwb {
    public final va7 E;
    public final gn F;
    public final gn G;
    public final gn H;
    public final ho I;
    public final pg0 a;
    public final int b;
    public int c;
    public final int d;
    public final qua e;
    public final qua f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final iwb x;
    public boolean y;

    public zca(defpackage.iwb r22, android.content.Context r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zca.<init>(iwb, android.content.Context, boolean, boolean):void");
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        long j;
        dj6 h = ej6.f(this.d).h(this.n);
        if (h != null) {
            if (this.w) {
                String M0 = kh6.M0(2131744428, null);
                TLRPC.Message message = h.h.k;
                int i = message.edit_date;
                if (i != 0) {
                    j = i;
                } else {
                    j = message.date;
                }
                b(M0, kh6.D(j));
                return;
            }
            b(kh6.M0(2131745058, null), kh6.M0(2131745057, null));
            return;
        }
        b(kh6.M0(2131745282, null), kh6.M0(2131745277, null));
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
            va7 va7Var = this.E;
            bm.r(va7Var);
            bm.g3(va7Var, 1000L);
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
        float e;
        float f;
        int i;
        Paint V0;
        float M;
        int i2;
        boolean z = this.y;
        iwb iwbVar = this.x;
        if (z && (V0 = nwb.V0("paintDivider", iwbVar)) != null) {
            if (kh6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(73.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (kh6.a0) {
                i2 = bm.M(73.0f);
            } else {
                i2 = 0;
            }
            float f2 = M;
            canvas2 = canvas;
            canvas2.drawRect(f2, measuredHeight, measuredWidth - i2, getMeasuredHeight(), V0);
        } else {
            canvas2 = canvas;
        }
        if (!this.w) {
            int i3 = this.d;
            dj6 h = ej6.f(i3).h(this.n);
            gn gnVar = this.F;
            float f3 = gnVar.c;
            int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
            gn gnVar2 = this.G;
            if (h != null && (i = h.c) >= currentTime && h.d != Integer.MAX_VALUE) {
                f3 = Math.abs(i - currentTime) / h.d;
                e = gnVar2.d(true);
            } else {
                gnVar2.getClass();
                e = gnVar2.e(false, 0.0f);
            }
            float f4 = e;
            float f5 = f3;
            if (f4 <= 0.0f) {
                return;
            }
            boolean z2 = kh6.a0;
            RectF rectF = this.r;
            if (z2) {
                rectF.set(bm.M(13.0f), (getMeasuredHeight() / 2.0f) - bm.M(15.0f), bm.M(43.0f), (getMeasuredHeight() / 2.0f) + bm.M(15.0f));
            } else {
                rectF.set(getMeasuredWidth() - bm.M(43.0f), (getMeasuredHeight() / 2.0f) - bm.M(15.0f), getMeasuredWidth() - bm.M(13.0f), (getMeasuredHeight() / 2.0f) + bm.M(15.0f));
            }
            canvas2.save();
            float U1 = bm.U1(0.6f, 1.0f, f4);
            canvas2.scale(U1, U1, rectF.centerX(), rectF.centerY());
            int w0 = nwb.w0(nwb.hj, iwbVar);
            nwb.l2.setColor(w0);
            int alpha = nwb.l2.getAlpha();
            float f6 = alpha;
            nwb.l2.setAlpha((int) (0.2f * f6 * f4));
            canvas2.drawArc(this.r, -90.0f, 360.0f, false, nwb.l2);
            nwb.l2.setAlpha((int) (f6 * f4));
            canvas.drawArc(this.r, -90.0f, gnVar.e(false, f5) * (-360.0f), false, nwb.l2);
            nwb.l2.setAlpha(alpha);
            ho hoVar = this.I;
            if (h != null) {
                hoVar.t(kh6.C(Math.abs(h.c - currentTime)), true, true);
            }
            int length = hoVar.i.length();
            if (length > 4) {
                f = 0.75f;
            } else if (length > 3) {
                f = 0.85f;
            } else {
                f = 1.0f;
            }
            float e2 = this.H.e(false, f);
            canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
            hoVar.u(w0);
            hoVar.C = (int) (f4 * 255.0f);
            hoVar.setBounds((int) rectF.left, (int) (rectF.centerY() - bm.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + bm.M(12.0f)));
            hoVar.draw(canvas);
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
        if (ej6.f(this.d).h(this.n) == null) {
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
        int w0;
        pg0 pg0Var = this.a;
        if (pg0Var != null) {
            try {
                int i = this.b;
                if (i >= 0 && (w0 = nwb.w0(i, this.x)) != this.c) {
                    this.c = w0;
                    nwb.H1(pg0Var, w0, false);
                    nwb.H1(pg0Var, w0, true);
                    ImageView imageView = this.h;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                mf4.g(e, true);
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
