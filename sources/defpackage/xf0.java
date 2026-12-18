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
public class xf0 extends View {
    public y2c H;
    private Path I;
    public ColorMatrixColorFilter J;
    public ImageReceiver a;
    public ImageReceiver b;
    public int c;
    public int d;
    public rm e;
    public ColorFilter f;
    public ld0 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public ValueAnimator y;

    public xf0(Context context) {
        super(context);
        this.c = -1;
        this.d = -1;
        this.x = true;
        ImageReceiver d = d();
        this.a = d;
        d.q1 = 0.0f;
        d.C1 = true;
        d.k1 = new l0(this, (byte) 28);
    }

    public final void b() {
        Bitmap m;
        if (this.r && this.b.m() == null && this.a.m() != null && (m = this.a.m()) != null && !m.isRecycled()) {
            this.b.e0(Utilities.D(m, false));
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
        float M = this.H.c + cm.M(18.0f);
        float f = (measuredWidth - M) / 2.0f;
        float f2 = measuredHeight / 2.0f;
        RectF rectF = cm.P;
        float M2 = cm.M(28.0f) / 2.0f;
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
        this.H.c(f + cm.M(9.0f), f2, 1.0f, -1, canvas);
        canvas.restore();
    }

    public final void f() {
        if (this.r) {
            if (this.b.m() != null && !this.b.m().isRecycled()) {
                this.b.m().recycle();
            }
            this.b.f0(null);
            b();
        }
    }

    public final void g(TLObject tLObject, ld0 ld0Var) {
        this.a.T(tLObject, ld0Var, null);
        f();
    }

    public rm getAnimatedEmojiDrawable() {
        return this.e;
    }

    public ld0 getAvatarDrawable() {
        ld0 ld0Var = this.h;
        if (ld0Var == null) {
            ld0 ld0Var2 = new ld0((f6c) null);
            this.h = ld0Var2;
            return ld0Var2;
        }
        return ld0Var;
    }

    public ImageReceiver getImageReceiver() {
        return this.a;
    }

    public int[] getRoundRadius() {
        return this.a.a1;
    }

    public final void h(int i, long j, qy5 qy5Var, qy5 qy5Var2, Object obj, String str, String str2, String str3) {
        this.a.Y(qy5Var, str, qy5Var2, str2, null, j, str3, obj, i);
        f();
    }

    public final void j(qy5 qy5Var, String str, qy5 qy5Var2, String str2, int i, Object obj) {
        l(qy5Var, str, qy5Var2, str2, null, null, i, obj);
    }

    public final void k(qy5 qy5Var, String str, qy5 qy5Var2, String str2, Drawable drawable, Object obj) {
        this.a.X(qy5Var, str, qy5Var2, str2, null, null, drawable, 0L, null, obj, 1);
        f();
    }

    public final void l(qy5 qy5Var, String str, qy5 qy5Var2, String str2, Drawable drawable, String str3, int i, Object obj) {
        this.a.Y(qy5Var, str, qy5Var2, str2, drawable, i, str3, obj, 0);
        f();
    }

    public final void m(qy5 qy5Var, String str, Drawable drawable, Object obj) {
        l(qy5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void o(qy5 qy5Var, String str, String str2, Drawable drawable, Object obj) {
        l(qy5Var, str, null, null, drawable, str2, 0, obj);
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
        rm rmVar = this.e;
        if (rmVar != null) {
            rmVar.b(this);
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
        rm rmVar = this.e;
        if (rmVar != null) {
            rmVar.o(this);
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver;
        int i;
        ColorFilter colorFilter;
        rm rmVar = this.e;
        if (rmVar != null) {
            imageReceiver = rmVar.k;
        } else {
            imageReceiver = this.a;
        }
        if (imageReceiver != null) {
            if (rmVar != null && (colorFilter = this.f) != null) {
                rmVar.setColorFilter(colorFilter);
            }
            int i2 = this.c;
            if (i2 != -1 && (i = this.d) != -1) {
                if (this.w) {
                    imageReceiver.h0(0.0f, 0.0f, i2, i);
                    if (this.s) {
                        this.b.h0(0.0f, 0.0f, this.c, this.d);
                    }
                } else {
                    int height = getHeight();
                    int i3 = this.d;
                    imageReceiver.h0((getWidth() - this.c) / 2, (height - i3) / 2, this.c, i3);
                    if (this.s) {
                        int height2 = getHeight();
                        int i4 = this.d;
                        this.b.h0((getWidth() - this.c) / 2, (height2 - i4) / 2, this.c, i4);
                    }
                }
            } else {
                imageReceiver.h0(0.0f, 0.0f, getWidth(), getHeight());
                if (this.s) {
                    this.b.h0(0.0f, 0.0f, getWidth(), getHeight());
                }
            }
            imageReceiver.g(canvas);
            if (this.s) {
                this.b.g(canvas);
            }
        }
    }

    public final void p(String str, String str2, Drawable drawable) {
        l(qy5.g(str), str2, null, null, drawable, null, 0, null);
    }

    public final void q(qy5 qy5Var, String str, Drawable drawable, Object obj) {
        l(qy5Var, str, null, null, drawable, null, 0, obj);
    }

    public final void r() {
        this.a.n0(0, 0, true);
    }

    public final void s(int i, int i2, boolean z) {
        this.a.n0(i, i2, true);
    }

    public void setAnimatedEmojiDrawable(rm rmVar) {
        rm rmVar2 = this.e;
        if (rmVar2 == rmVar) {
            return;
        }
        if (this.n && rmVar2 != null) {
            rmVar2.o(this);
        }
        this.e = rmVar;
        if (this.n && rmVar != null) {
            rmVar.b(this);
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
        wzb.b("You should call setBlurAllowed(...) only when detached!");
    }

    public void setBlurredText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.H = null;
            return;
        }
        this.H = new y2c(charSequence, 16.5f, cm.o());
        if (this.J == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.2f);
            cm.h(colorMatrix, -0.2f);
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
            wzb.b("You should call setBlurAllowed(...) before calling setHasBlur(true)!");
            return;
        }
        this.r = z;
        if (!z) {
            if (this.b.m() != null && !this.b.m().isRecycled()) {
                this.b.m().recycle();
            }
            this.b.f0(null);
        }
        b();
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.a.e0(bitmap);
        f();
    }

    public void setImageDrawable(Drawable drawable) {
        this.a.f0(drawable);
        f();
    }

    public void setImageResource(int i) {
        this.a.f0(getResources().getDrawable(i));
        invalidate();
        f();
    }

    public void setLayerNum(int i) {
        this.a.l0(i);
    }

    public void setRoundRadius(int i) {
        this.a.p0(i);
        if (this.s) {
            this.b.p0(i);
        }
        invalidate();
    }

    public final void t(int i, int i2, int i3, int i4) {
        this.a.q0(i, i2, i3, i4);
        if (this.s) {
            this.b.q0(i, i2, i3, i4);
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
