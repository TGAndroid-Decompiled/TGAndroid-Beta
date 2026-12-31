package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public class wf0 extends View {
    public ore H;
    private Path I;
    public ColorMatrixColorFilter J;
    public ImageReceiver a;
    public ImageReceiver b;
    public int c;
    public int d;
    public en e;
    public ColorFilter f;
    public nd0 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public ValueAnimator y;

    public wf0(Context context) {
        super(context);
        this.c = -1;
        this.d = -1;
        this.x = true;
        ImageReceiver d = d();
        this.a = d;
        d.q1 = 0.0f;
        d.C1 = true;
        d.k1 = new uf0(this, (byte) 0);
    }

    public final void b() {
        Bitmap m;
        if (this.r && this.b.m() == null && this.a.m() != null && (m = this.a.m()) != null && !m.isRecycled()) {
            this.b.d0(Utilities.E(m, false));
            invalidate();
        }
    }

    public final void c() {
        this.a.f();
    }

    public ImageReceiver d() {
        return new ImageReceiver(this);
    }

    public final void e(Canvas canvas) {
        float measuredWidth;
        float measuredHeight;
        int i;
        if (this.H == null) {
            return;
        }
        Path path = this.I;
        if (path == null) {
            this.I = new Path();
        } else {
            path.rewind();
        }
        int i2 = this.c;
        if (i2 != -1 && (i = this.d) != -1) {
            measuredWidth = i2;
            measuredHeight = i;
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        float M = this.H.c + pm.M(18.0f);
        float f = (measuredWidth - M) / 2.0f;
        float f2 = measuredHeight / 2.0f;
        RectF rectF = pm.P;
        float M2 = pm.M(28.0f) / 2.0f;
        rectF.set(f, f2 - M2, M + f, f2 + M2);
        this.I.addRoundRect(rectF, M2, M2, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.I);
        ImageReceiver imageReceiver = this.b;
        if (imageReceiver != null && this.s) {
            imageReceiver.r1 = this.J;
            float alpha = imageReceiver.getAlpha();
            this.b.setAlpha(1.0f);
            this.b.g(canvas);
            this.b.setAlpha(alpha);
            this.b.r1 = null;
        }
        this.H.c(f + pm.M(9.0f), f2, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final void f() {
        if (this.r) {
            if (this.b.m() != null && !this.b.m().isRecycled()) {
                this.b.m().recycle();
            }
            this.b.e0(null);
            b();
        }
    }

    public final void g(TLObject tLObject, nd0 nd0Var) {
        this.a.S(tLObject, nd0Var, null);
        f();
    }

    public en getAnimatedEmojiDrawable() {
        return this.e;
    }

    public nd0 getAvatarDrawable() {
        nd0 nd0Var = this.h;
        if (nd0Var == null) {
            nd0 nd0Var2 = new nd0((wue) null);
            this.h = nd0Var2;
            return nd0Var2;
        }
        return nd0Var;
    }

    public ImageReceiver getImageReceiver() {
        return this.a;
    }

    public int[] getRoundRadius() {
        return this.a.a1;
    }

    public final void h(int i, long j, tq5 tq5Var, tq5 tq5Var2, Object obj, String str, String str2, String str3) {
        this.a.X(tq5Var, str, tq5Var2, str2, null, j, str3, obj, i);
        f();
    }

    public final void j(tq5 tq5Var, String str, tq5 tq5Var2, String str2, int i, Object obj) {
        l(tq5Var, str, tq5Var2, str2, null, null, i, obj);
    }

    public final void k(tq5 tq5Var, String str, tq5 tq5Var2, String str2, Drawable drawable, Object obj) {
        this.a.W(tq5Var, str, tq5Var2, str2, null, null, drawable, 0L, null, obj, 1);
        f();
    }

    public final void l(tq5 tq5Var, String str, tq5 tq5Var2, String str2, Drawable drawable, String str3, int i, Object obj) {
        this.a.X(tq5Var, str, tq5Var2, str2, drawable, i, str3, obj, 0);
        f();
    }

    public final void n(tq5 tq5Var, String str, Drawable drawable, Object obj) {
        l(tq5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void o(tq5 tq5Var, String str, String str2, Drawable drawable, Object obj) {
        l(tq5Var, str, null, null, drawable, str2, 0, obj);
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
        if (this.x) {
            this.a.H();
        }
        if (this.s) {
            this.b.H();
        }
        en enVar = this.e;
        if (enVar != null) {
            enVar.b(this);
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        if (this.x) {
            this.a.J();
        }
        if (this.s) {
            this.b.J();
        }
        en enVar = this.e;
        if (enVar != null) {
            enVar.o(this);
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver;
        int i;
        ColorFilter colorFilter;
        en enVar = this.e;
        if (enVar != null) {
            imageReceiver = enVar.k;
        } else {
            imageReceiver = this.a;
        }
        if (imageReceiver != null) {
            if (enVar != null && (colorFilter = this.f) != null) {
                enVar.setColorFilter(colorFilter);
            }
            int i2 = this.c;
            if (i2 != -1 && (i = this.d) != -1) {
                if (this.w) {
                    imageReceiver.g0(0.0f, 0.0f, i2, i);
                    if (this.s) {
                        this.b.g0(0.0f, 0.0f, this.c, this.d);
                    }
                } else {
                    int height = getHeight();
                    int i3 = this.d;
                    imageReceiver.g0((getWidth() - this.c) / 2, (height - i3) / 2, this.c, i3);
                    if (this.s) {
                        int height2 = getHeight();
                        int i4 = this.d;
                        this.b.g0((getWidth() - this.c) / 2, (height2 - i4) / 2, this.c, i4);
                    }
                }
            } else {
                imageReceiver.g0(0.0f, 0.0f, getWidth(), getHeight());
                if (this.s) {
                    this.b.g0(0.0f, 0.0f, getWidth(), getHeight());
                }
            }
            imageReceiver.g(canvas);
            if (this.s) {
                this.b.g(canvas);
            }
        }
    }

    public final void p(String str, String str2, Drawable drawable) {
        l(tq5.g(str), str2, null, null, drawable, null, 0, null);
    }

    public final void q(tq5 tq5Var, String str, Drawable drawable, Object obj) {
        l(tq5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void r() {
        this.a.m0(0, 0, true);
    }

    public final void s(int i, int i2, boolean z) {
        this.a.m0(i, i2, true);
    }

    public void setAnimatedEmojiDrawable(en enVar) {
        en enVar2 = this.e;
        if (enVar2 == enVar) {
            return;
        }
        if (this.n && enVar2 != null) {
            enVar2.o(this);
        }
        this.e = enVar;
        if (this.n && enVar != null) {
            enVar.b(this);
        }
        invalidate();
    }

    public void setAspectFit(boolean z) {
        this.a.V0 = z;
    }

    public void setBlurAllowed(boolean z) {
        if (!this.n) {
            this.s = z;
            if (z) {
                this.b = new ImageReceiver(null);
                return;
            }
            return;
        }
        une.b("You should call setBlurAllowed(...) only when detached!");
    }

    public void setBlurredText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.H = null;
            return;
        }
        this.H = new ore(charSequence, 16.5f, pm.o());
        if (this.J == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.2f);
            pm.h(colorMatrix, -0.2f);
            this.J = new ColorMatrixColorFilter(colorMatrix);
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.a.r1 = colorFilter;
    }

    public void setEmojiColorFilter(ColorFilter colorFilter) {
        this.f = colorFilter;
        invalidate();
    }

    public void setHasBlur(boolean z) {
        if (z && !this.s) {
            une.b("You should call setBlurAllowed(...) before calling setHasBlur(true)!");
            return;
        }
        this.r = z;
        if (!z) {
            if (this.b.m() != null && !this.b.m().isRecycled()) {
                this.b.m().recycle();
            }
            this.b.e0(null);
        }
        b();
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.a.d0(bitmap);
        f();
    }

    public void setImageDrawable(Drawable drawable) {
        this.a.e0(drawable);
        f();
    }

    public void setImageResource(int i) {
        this.a.e0(getResources().getDrawable(i));
        invalidate();
        f();
    }

    public void setLayerNum(int i) {
        this.a.k0(i);
    }

    public void setRoundRadius(int i) {
        this.a.o0(i);
        if (this.s) {
            this.b.o0(i);
        }
        invalidate();
    }

    public final void t(int i, int i2, int i3, int i4) {
        this.a.p0(i, i2, i3, i4);
        if (this.s) {
            this.b.p0(i, i2, i3, i4);
        }
        invalidate();
    }

    public final void u(int i, int i2) {
        this.c = i;
        this.d = i2;
        invalidate();
    }

    @Override
    public boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a.s() && drawable != this.a.W && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
