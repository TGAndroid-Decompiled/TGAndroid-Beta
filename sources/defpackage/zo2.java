package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class zo2 extends FrameLayout {
    public final ImageView a;
    public final uo b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public int f;
    public float h;
    public ValueAnimator n;

    public zo2(Context context, bn0 bn0Var) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.h = 1.0f;
        u0i.a(this);
        uo uoVar = new uo(false, true, true);
        this.b = uoVar;
        uoVar.u(-9866632);
        uoVar.w(nm.M(9.0f));
        uoVar.setCallback(this);
        uoVar.x(nm.r1("fonts/num.otf"));
        uoVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        FrameLayout frameLayout = new FrameLayout(context);
        xnb xnbVar = new xnb();
        xnbVar.a = bn0Var;
        xnbVar.a();
        xnbVar.g.setColor(-14670806);
        xnbVar.invalidateSelf();
        xnbVar.f = nm.M(1.0f);
        frameLayout.setBackground(xnbVar);
        addView(frameLayout, euh.e(40, 40, 17));
        ImageView l = sh4.l(context, 2131231791);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        l.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(l, euh.e(20, 20, 17));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231792);
        imageView.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(imageView, euh.e(20, 20, 17));
        imageView.setPivotX(nm.M(10.27f));
        imageView.setPivotY(nm.M(9.58f));
    }

    public final void a(boolean z, boolean z2) {
        if (z2 && this.e == z) {
            return;
        }
        this.e = z;
        float f = 180.0f;
        ImageView imageView = this.a;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (z) {
                f = 0.0f;
            }
            nu8.u(animate.rotation(f), i63.h, 420L);
            return;
        }
        if (z) {
            f = 0.0f;
        }
        imageView.setRotation(f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        float f = this.h;
        uo uoVar = this.b;
        float i = uoVar.i() * f;
        float max = Math.max(nm.M(12.0f), uoVar.c() + nm.M(6.0f));
        canvas.save();
        RectF rectF = nm.P;
        rectF.set(getWidth() - max, 0.0f, getWidth(), nm.M(13.0f));
        canvas.scale(i, i, rectF.centerX(), rectF.centerY());
        rectF.inset(-nm.M(2.0f), -nm.M(2.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.d);
        rectF.set(getWidth() - max, 0.0f, getWidth(), nm.M(13.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.c);
        canvas.translate(((max - uoVar.c()) / 2.0f) + rectF.left, nm.M(7.0f));
        uoVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    public void setCount(int i) {
        String E;
        if (i <= 0) {
            E = "";
        } else {
            E = fj6.E(i, ',');
        }
        this.b.t(E, true, true);
        if (this.f != i) {
            ValueAnimator valueAnimator = this.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.n = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.n = ofFloat;
            ofFloat.addUpdateListener(new jt1(this, (byte) 18));
            this.n.addListener(new dh2(this, (byte) 4));
            h50.p(2.5f, this.n);
            this.n.setDuration(200L);
            this.n.start();
            this.f = i;
        }
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
