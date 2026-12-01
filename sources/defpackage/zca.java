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
public final class zca extends View implements vsb {
    public static final ara x;
    public ImageReceiver a;
    public bc0 b;
    public rf0 c;
    public Paint d;
    public Paint e;
    public tua f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        ara araVar = new ara(new dw9((byte) 21), new dw9((byte) 22));
        araVar.c = 100.0f;
        x = araVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (z) {
            tua tuaVar = this.f;
            if (tuaVar != null) {
                tuaVar.d();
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
                tua tuaVar2 = new tua(this, x);
                tuaVar2.b = f3;
                tuaVar2.c = true;
                this.f = tuaVar2;
                if (f < this.n) {
                    z3 = true;
                }
                final float f4 = f * 100.0f;
                this.s = z3;
                this.r = !z3;
                uua uuaVar = new uua(f4);
                uuaVar.i = f4;
                uuaVar.b(450.0f);
                uuaVar.a(1.0f);
                tuaVar2.m = uuaVar;
                this.f.b(new zt3() {
                    @Override
                    public final void a(tua tuaVar3, float f5, float f6) {
                        zca zcaVar = zca.this;
                        boolean z4 = z3;
                        if (z4) {
                            if (f5 > f3 / 2.0f || !zcaVar.s) {
                                return;
                            }
                        } else if (f5 < f4 / 2.0f || !zcaVar.r) {
                            return;
                        }
                        zcaVar.s = !z4;
                        zcaVar.r = z4;
                    }
                });
                this.f.a(new tw0(this, (byte) 10));
                this.f.h();
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            this.h = duration;
            duration.setInterpolator(q53.f);
            this.h.addUpdateListener(new w79(this, (byte) 27));
            this.h.addListener(new ya9(this, (byte) 12));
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
        this.a.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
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
        this.a.h(canvas, null);
        int i = (int) (this.n * 255.0f);
        paint.setAlpha(i);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, Math.min(getWidth(), getHeight()) / 2.0f, paint);
        canvas.save();
        paint2.setAlpha(i);
        float strokeWidth = paint2.getStrokeWidth() + gl.M(10.0f);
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
        this.a.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAvatar(TLObject tLObject) {
        String str;
        bc0 bc0Var = this.b;
        if (tLObject instanceof TLRPC.User) {
            str = ogc.k((TLRPC.User) tLObject, true);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.ChatInvite) {
            str = ((TLRPC.ChatInvite) tLObject).title;
        } else {
            str = "";
        }
        setContentDescription(ve6.a0("AccDescrSendAsPeer", null, 2131754770, str));
        bc0Var.k(tLObject);
        this.a.U(tLObject, bc0Var, null);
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
        this.d.setColor(ctb.w0(null, ctb.Uf, false));
        this.e.setColor(ctb.w0(null, ctb.Tf, false));
        if (this.c != null) {
            int p1 = ctb.p1(0.2f, ctb.w0(null, ctb.d6, false));
            if (p1 != this.w) {
                this.w = p1;
                ctb.F1(this.c, p1, true);
            }
            invalidate();
            return;
        }
        this.w = ctb.p1(0.2f, ctb.w0(null, ctb.d6, false));
        int M = gl.M(18.0f);
        int i = this.w;
        rf0 i0 = ctb.i0(M, M, M, M, 0, i, i);
        this.c = i0;
        i0.setCallback(this);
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
