package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zoa extends View implements c6c {
    public static final q3b x;
    public ImageReceiver a;
    public ld0 b;
    public w2a c;
    public Paint d;
    public Paint e;
    public j7b f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        q3b q3bVar = new q3b(new ffa((byte) 1), new ffa((byte) 2));
        q3bVar.c = 100.0f;
        x = q3bVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (z) {
            j7b j7bVar = this.f;
            if (j7bVar != null) {
                j7bVar.d();
            }
            ValueAnimator valueAnimator = this.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            final boolean z3 = false;
            this.s = false;
            this.r = false;
            float f2 = this.n;
            if (z2) {
                final float f3 = f2 * 100.0f;
                j7b j7bVar2 = new j7b(this, x);
                j7bVar2.b = f3;
                j7bVar2.c = true;
                this.f = j7bVar2;
                if (f < this.n) {
                    z3 = true;
                }
                final float f4 = f * 100.0f;
                this.s = z3;
                this.r = !z3;
                k7b k7bVar = new k7b(f4);
                k7bVar.i = f4;
                k7bVar.b(450.0f);
                k7bVar.a(1.0f);
                j7bVar2.m = k7bVar;
                this.f.b(new ey3() {
                    @Override
                    public final void a(j7b j7bVar3, float f5, float f6) {
                        zoa zoaVar = zoa.this;
                        boolean z4 = z3;
                        if (z4) {
                            if (f5 > f3 / 2.0f || !zoaVar.s) {
                                return;
                            }
                        } else if (f5 < f4 / 2.0f || !zoaVar.r) {
                            return;
                        }
                        zoaVar.s = !z4;
                        zoaVar.r = z4;
                    }
                });
                this.f.a(new ey0(this, (byte) 10));
                this.f.h();
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            this.h = duration;
            duration.setInterpolator(i83.f);
            this.h.addUpdateListener(new vha(this, (byte) 5));
            this.h.addListener(new t79(this, (byte) 19));
            this.h.start();
            return;
        }
        this.n = f;
        invalidate();
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.c.setState(getDrawableState());
    }

    public float getProgress() {
        return this.n;
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.c.jumpToCurrentState();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint paint = this.d;
        Paint paint2 = this.e;
        canvas.save();
        float f = 1.0f;
        if (this.r) {
            f = 1.0f - this.n;
        } else if (this.s) {
            f = this.n;
        }
        canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
        super.onDraw(canvas);
        this.a.g(canvas);
        int i = (int) (this.n * 255.0f);
        paint.setAlpha(i);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, Math.min(getWidth(), getHeight()) / 2.0f, paint);
        canvas.save();
        paint2.setAlpha(i);
        float strokeWidth = paint2.getStrokeWidth() + cm.M(10.0f);
        canvas.drawLine(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth, paint2);
        canvas.drawLine(strokeWidth, getHeight() - strokeWidth, getWidth() - strokeWidth, strokeWidth, paint2);
        canvas.restore();
        this.c.setBounds(0, 0, getWidth(), getHeight());
        this.c.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getLayoutParams().width, 1073741824), View.MeasureSpec.makeMeasureSpec(getLayoutParams().height, 1073741824));
        this.a.h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAvatar(TLObject tLObject) {
        String str;
        ld0 ld0Var = this.b;
        if (tLObject instanceof TLRPC.User) {
            str = muc.k((TLRPC.User) tLObject, true);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.ChatInvite) {
            str = ((TLRPC.ChatInvite) tLObject).title;
        } else {
            str = "";
        }
        setContentDescription(on6.a0("AccDescrSendAsPeer", null, 2131754770, str));
        ld0Var.k(tLObject);
        this.a.T(tLObject, ld0Var, null);
    }

    public void setProgress(float f) {
        boolean z;
        if (f != 0.0f) {
            z = true;
        } else {
            z = false;
        }
        a(true, z, f);
    }

    @Override
    public final void updateColors() {
        this.d.setColor(j6c.v0(null, j6c.Of, false));
        this.e.setColor(j6c.v0(null, j6c.Nf, false));
        if (this.c != null) {
            int p1 = j6c.p1(0.2f, j6c.v0(null, j6c.X5, false));
            if (p1 != this.w) {
                this.w = p1;
                j6c.F1(this.c, p1, true);
            }
            invalidate();
            return;
        }
        this.w = j6c.p1(0.2f, j6c.v0(null, j6c.X5, false));
        int M = cm.M(18.0f);
        int i = this.w;
        w2a g0 = j6c.g0(M, M, M, M, 0, i, i);
        this.c = g0;
        g0.setCallback(this);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && this.c != drawable) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
