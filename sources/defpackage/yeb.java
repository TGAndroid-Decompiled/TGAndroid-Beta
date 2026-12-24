package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;
public final class yeb extends View implements e8c {
    public final ah0 a;
    public final web b;
    public final io c;
    public boolean d;
    public xeb e;
    public boolean f;
    public boolean h;

    public yeb(Context context) {
        super(context);
        ?? obj = new Object();
        obj.c = -16777216;
        obj.d = -1;
        this.b = obj;
        io ioVar = new io(new veb(this, (byte) 0), 380L, m93.h);
        this.c = ioVar;
        ah0 ah0Var = new ah0(context);
        this.a = ah0Var;
        ah0Var.setCallback(this);
        this.d = false;
        ioVar.f(false, 0.0f);
        a();
    }

    public final void a() {
        boolean z;
        if (this.h && this.f) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        this.c.e(z);
        setEnabled(this.d);
        setClickable(this.d);
        invalidate();
    }

    public float getVisibilityFactor() {
        return this.c.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.getClass();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.getClass();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float e = this.c.e(this.d);
        int E = j19.E(24.0f, getMeasuredWidth(), 2);
        canvas.save();
        canvas.translate(E, (getMeasuredHeight() - cn.M(24.0f)) / 2);
        canvas.scale(e, e, 0.0f, cn.M(12.0f));
        int M = cn.M(24.0f);
        int M2 = cn.M(24.0f);
        ah0 ah0Var = this.a;
        ah0Var.setBounds(0, 0, M, M2);
        web webVar = this.b;
        int i = webVar.c;
        if (ah0Var.f != i) {
            ah0Var.f = i;
            if (ah0Var.c != null) {
                ah0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                ah0Var.invalidateSelf();
            }
        }
        int i2 = webVar.d;
        if (ah0Var.e != i2) {
            ah0Var.e = i2;
            Drawable drawable = ah0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                ah0Var.invalidateSelf();
            }
        }
        int i3 = webVar.c | (-16777216);
        if (ah0Var.h != i3) {
            ah0Var.h = i3;
            ah0Var.b.v(i3, false);
            ah0Var.invalidateSelf();
        }
        ah0Var.draw(canvas);
        canvas.restore();
    }

    public void set(TL_stars.Tl_starsRating tl_starsRating) {
        boolean z;
        String str;
        int i;
        int b;
        if (tl_starsRating != null) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        a();
        if (tl_starsRating == null) {
            return;
        }
        int i2 = tl_starsRating.level;
        ah0 ah0Var = this.a;
        if (ah0Var.r != i2 || ah0Var.c == null || ah0Var.d == null) {
            jp jpVar = ah0Var.b;
            if (i2 >= 0) {
                str = Integer.toString(i2);
            } else {
                str = "!";
            }
            jpVar.t(str, true, true);
            ah0Var.r = i2;
            if (i2 < 0) {
                b = 18;
            } else {
                if (i2 <= 10) {
                    i = i2 - 1;
                } else {
                    i = (i2 / 10) + 8;
                }
                b = qhf.b(i, 0, 17);
            }
            Context context = ah0Var.a;
            if (ah0Var.n != b || ah0Var.c == null || ah0Var.d == null) {
                int i3 = b << 1;
                Drawable mutate = context.getResources().getDrawable(ah0.s[i3]).mutate();
                ah0Var.c = mutate;
                int i4 = ah0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i4, mode);
                Drawable mutate2 = context.getResources().getDrawable(ah0.s[i3 + 1]).mutate();
                ah0Var.d = mutate2;
                mutate2.setColorFilter(ah0Var.f, mode);
                ah0Var.n = b;
                Drawable drawable = ah0Var.c;
                if (drawable != null) {
                    drawable.setBounds(ah0Var.getBounds());
                }
                Drawable drawable2 = ah0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(ah0Var.getBounds());
                }
            }
            ah0Var.invalidateSelf();
        }
        setContentDescription(xo6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(xeb xebVar) {
        this.e = xebVar;
    }

    public void setParentExpanded(float f) {
        web webVar = this.b;
        webVar.e = f;
        webVar.a(webVar.a);
        invalidate();
    }

    public void setResourcesProvider(h8c h8cVar) {
        this.b.b = h8cVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override
    public final void updateColors() {
        try {
            web webVar = this.b;
            webVar.a(webVar.a);
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.a) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
