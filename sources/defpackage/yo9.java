package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.View;
public final class yo9 extends bo9 {
    public final ep9 c0;
    public final ep9[] d0;
    public int e0;
    public LinearGradient f0;
    public final Matrix g0;
    public final Paint h0;

    public yo9(fp9 fp9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(fp9Var, rect, i);
        this.g0 = new Matrix();
        this.h0 = new Paint(1);
        ep9 ep9Var = new ep9(fp9Var, spannableStringBuilder, this.c);
        this.c0 = ep9Var;
        this.d0 = r2;
        ep9[] ep9VarArr = {ep9Var};
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return this.c0.b.getHeight() + rect.top + rect.bottom;
    }

    @Override
    public final int K() {
        Rect rect = this.b;
        return this.c0.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return this.c0.r() + rect.left + rect.right;
    }

    @Override
    public final kte[] M() {
        return this.d0;
    }

    @Override
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override
    public final void W() {
        this.c0.h(this.b0);
    }

    @Override
    public final void X(Canvas canvas) {
        ep9 ep9Var = this.c0;
        int i = ep9Var.f;
        fp9 fp9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, fp9Var.C, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            ep9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        ep9Var.d(canvas, ep9Var.W);
        if (fp9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            pn.drawAnimatedEmojis(canvas, ep9Var.b, ep9Var.I, 0.0f, ep9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        if (j0 != 0) {
            canvas.restore();
        }
        k0();
        Matrix matrix = this.g0;
        matrix.reset();
        matrix.postTranslate((((float) (System.currentTimeMillis() % 2000)) / 2000.0f) * this.c, 0.0f);
        this.f0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, fp9Var.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        int i2;
        ep9 ep9Var = this.c0;
        int i3 = ep9Var.f;
        fp9 fp9Var = this.a;
        int i4 = fp9Var.C;
        TextPaint textPaint = fp9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i4, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            ep9Var.c = (this.b.left + j0) - i3;
        }
        canvas.save();
        canvas.translate(j0 - i3, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        if (fp9Var.D()) {
            i2 = ave.Sc;
        } else {
            i2 = ave.Rc;
        }
        textPaint.linkColor = ave.u0(i2, fp9Var.D);
        gm7.b(canvas, ep9Var.b, i, f, new ga8(this, this.b0, (byte) 28));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.g0;
        matrix.reset();
        matrix.postTranslate((((float) (System.currentTimeMillis() % 2000)) / 2000.0f) * this.c, 0.0f);
        this.f0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, fp9Var.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        ep9 ep9Var = this.c0;
        if (j0 == 0) {
            return ep9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = ep9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override
    public final Layout a() {
        return this.c0.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            ep9 ep9Var = this.c0;
            ep9Var.c = (i + j0) - ep9Var.f;
        }
    }

    public final int j0() {
        fp9 fp9Var = this.a;
        if (!fp9Var.H()) {
            return 0;
        }
        int M = (fp9Var.C + fp9Var.T) - pm.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.c0.r();
    }

    public final void k0() {
        int i;
        fp9 fp9Var = this.a;
        if (fp9Var.D()) {
            i = ave.Qc;
        } else {
            i = ave.Pc;
        }
        int u0 = ave.u0(i, fp9Var.D);
        if (this.f0 != null && this.e0 == u0) {
            return;
        }
        this.e0 = u0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{ave.q1(0.7f, u0), ave.q1(0.25f, u0), ave.q1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
        this.f0 = linearGradient;
        Paint paint = this.h0;
        paint.setShader(linearGradient);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bo9.n(spannableStringBuilder, this.c0, this.d0);
    }

    @Override
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, un9 un9Var) {
        ep9 ep9Var = this.c0;
        if (ep9Var.o(characterStyle, un9Var)) {
            Rect rect = this.b;
            un9Var.e = (j0() + rect.left) - ep9Var.f;
            un9Var.f = i + rect.top;
            return true;
        }
        return false;
    }
}
