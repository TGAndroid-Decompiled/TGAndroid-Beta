package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;
public final class y2b extends View implements kvb {
    public final if0 a;
    public final w2b b;
    public final zm c;
    public boolean d;
    public x2b e;
    public boolean f;
    public boolean h;

    public y2b(Context context) {
        super(context);
        ?? obj = new Object();
        obj.c = -16777216;
        obj.d = -1;
        this.b = obj;
        zm zmVar = new zm(new v2b(this, (byte) 0), 380L, n63.h);
        this.c = zmVar;
        if0 if0Var = new if0(context);
        this.a = if0Var;
        if0Var.setCallback(this);
        this.d = false;
        zmVar.e(false, 0.0f);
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
        this.c.d(z);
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
        float d = this.c.d(this.d);
        int E = er8.E(24.0f, getMeasuredWidth(), 2);
        canvas.save();
        canvas.translate(E, (getMeasuredHeight() - ul.M(24.0f)) / 2);
        canvas.scale(d, d, 0.0f, ul.M(12.0f));
        int M = ul.M(24.0f);
        int M2 = ul.M(24.0f);
        if0 if0Var = this.a;
        if0Var.setBounds(0, 0, M, M2);
        w2b w2bVar = this.b;
        int i = w2bVar.c;
        if (if0Var.f != i) {
            if0Var.f = i;
            if (if0Var.c != null) {
                if0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                if0Var.invalidateSelf();
            }
        }
        int i2 = w2bVar.d;
        if (if0Var.e != i2) {
            if0Var.e = i2;
            Drawable drawable = if0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                if0Var.invalidateSelf();
            }
        }
        int i3 = w2bVar.c | (-16777216);
        if (if0Var.h != i3) {
            if0Var.h = i3;
            if0Var.b.v(i3, false);
            if0Var.invalidateSelf();
        }
        if0Var.draw(canvas);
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
        if0 if0Var = this.a;
        if (if0Var.r != i2 || if0Var.c == null || if0Var.d == null) {
            zn znVar = if0Var.b;
            if (i2 >= 0) {
                str = Integer.toString(i2);
            } else {
                str = "!";
            }
            znVar.t(str, true, true);
            if0Var.r = i2;
            if (i2 < 0) {
                b = 18;
            } else {
                if (i2 <= 10) {
                    i = i2 - 1;
                } else {
                    i = (i2 / 10) + 8;
                }
                b = t1f.b(i, 0, 17);
            }
            Context context = if0Var.a;
            if (if0Var.n != b || if0Var.c == null || if0Var.d == null) {
                int i3 = b << 1;
                Drawable mutate = context.getResources().getDrawable(if0.s[i3]).mutate();
                if0Var.c = mutate;
                int i4 = if0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i4, mode);
                Drawable mutate2 = context.getResources().getDrawable(if0.s[i3 + 1]).mutate();
                if0Var.d = mutate2;
                mutate2.setColorFilter(if0Var.f, mode);
                if0Var.n = b;
                Drawable drawable = if0Var.c;
                if (drawable != null) {
                    drawable.setBounds(if0Var.getBounds());
                }
                Drawable drawable2 = if0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(if0Var.getBounds());
                }
            }
            if0Var.invalidateSelf();
        }
        setContentDescription(fg6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(x2b x2bVar) {
        this.e = x2bVar;
    }

    public void setParentExpanded(float f) {
        w2b w2bVar = this.b;
        w2bVar.e = f;
        w2bVar.a(w2bVar.a);
        invalidate();
    }

    public void setResourcesProvider(nvb nvbVar) {
        this.b.b = nvbVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override
    public final void updateColors() {
        try {
            w2b w2bVar = this.b;
            w2bVar.a(w2bVar.a);
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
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
