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
public final class xla extends FrameLayout implements c6c {
    public final zi7 H;
    public final hn I;
    public final hn J;
    public final hn K;
    public final jo L;
    public final w2a a;
    public final int b;
    public int c;
    public final int d;
    public final t3b e;
    public final t3b f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final f6c x;
    public boolean y;

    public xla(defpackage.f6c r22, android.content.Context r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xla.<init>(f6c, android.content.Context, boolean, boolean):void");
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        long j;
        ip6 h = jp6.f(this.d).h(this.n);
        if (h != null) {
            if (this.w) {
                String M0 = on6.M0(2131744362, null);
                TLRPC.Message message = h.h.k;
                int i = message.edit_date;
                if (i != 0) {
                    j = i;
                } else {
                    j = message.date;
                }
                b(M0, on6.D(j));
                return;
            }
            b(on6.M0(2131744992, null), on6.M0(2131744991, null));
            return;
        }
        b(on6.M0(2131745216, null), on6.M0(2131745211, null));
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
            zi7 zi7Var = this.H;
            cm.r(zi7Var);
            cm.g3(zi7Var, 1000L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cm.r(this.H);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e;
        float f;
        int i;
        Paint T0;
        float M;
        int i2;
        boolean z = this.y;
        f6c f6cVar = this.x;
        if (z && (T0 = j6c.T0(f6cVar)) != null) {
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(73.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i2 = cm.M(73.0f);
            } else {
                i2 = 0;
            }
            float f2 = M;
            canvas2 = canvas;
            canvas2.drawRect(f2, measuredHeight, measuredWidth - i2, getMeasuredHeight(), T0);
        } else {
            canvas2 = canvas;
        }
        if (!this.w) {
            int i3 = this.d;
            ip6 h = jp6.f(i3).h(this.n);
            hn hnVar = this.I;
            float f3 = hnVar.c;
            int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
            hn hnVar2 = this.J;
            if (h != null && (i = h.c) >= currentTime && h.d != Integer.MAX_VALUE) {
                f3 = Math.abs(i - currentTime) / h.d;
                e = hnVar2.d(true);
            } else {
                hnVar2.getClass();
                e = hnVar2.e(false, 0.0f);
            }
            float f4 = e;
            float f5 = f3;
            if (f4 <= 0.0f) {
                return;
            }
            boolean z2 = on6.a0;
            RectF rectF = this.r;
            if (z2) {
                rectF.set(cm.M(13.0f), (getMeasuredHeight() / 2.0f) - cm.M(15.0f), cm.M(43.0f), (getMeasuredHeight() / 2.0f) + cm.M(15.0f));
            } else {
                rectF.set(getMeasuredWidth() - cm.M(43.0f), (getMeasuredHeight() / 2.0f) - cm.M(15.0f), getMeasuredWidth() - cm.M(13.0f), (getMeasuredHeight() / 2.0f) + cm.M(15.0f));
            }
            canvas2.save();
            float U1 = cm.U1(0.6f, 1.0f, f4);
            canvas2.scale(U1, U1, rectF.centerX(), rectF.centerY());
            int u0 = j6c.u0(j6c.bj, f6cVar);
            j6c.f2.setColor(u0);
            int alpha = j6c.f2.getAlpha();
            float f6 = alpha;
            j6c.f2.setAlpha((int) (0.2f * f6 * f4));
            canvas2.drawArc(this.r, -90.0f, 360.0f, false, j6c.f2);
            j6c.f2.setAlpha((int) (f6 * f4));
            canvas.drawArc(this.r, -90.0f, hnVar.e(false, f5) * (-360.0f), false, j6c.f2);
            j6c.f2.setAlpha(alpha);
            jo joVar = this.L;
            if (h != null) {
                joVar.t(on6.C(Math.abs(h.c - currentTime)), true, true);
            }
            int length = joVar.i.length();
            if (length > 4) {
                f = 0.75f;
            } else if (length > 3) {
                f = 0.85f;
            } else {
                f = 1.0f;
            }
            float e2 = this.K.e(false, f);
            canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
            joVar.u(u0);
            joVar.C = (int) (f4 * 255.0f);
            joVar.setBounds((int) rectF.left, (int) (rectF.centerY() - cm.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + cm.M(12.0f)));
            joVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(60.0f), 1073741824));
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
        if (jp6.f(this.d).h(this.n) == null) {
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
        w2a w2aVar = this.a;
        if (w2aVar != null) {
            try {
                int i = this.b;
                if (i >= 0 && (u0 = j6c.u0(i, this.x)) != this.c) {
                    this.c = u0;
                    j6c.F1(w2aVar, u0, false);
                    j6c.F1(w2aVar, u0, true);
                    ImageView imageView = this.h;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                pj4.g(e, true);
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
