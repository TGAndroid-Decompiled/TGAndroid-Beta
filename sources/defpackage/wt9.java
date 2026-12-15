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
public final class wt9 extends zs9 {
    public final cu9 Z;
    public final cu9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public wt9(du9 du9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(du9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        cu9 cu9Var = new cu9(du9Var, spannableStringBuilder, this.c);
        this.Z = cu9Var;
        this.a0 = r2;
        cu9[] cu9VarArr = {cu9Var};
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + rect.bottom;
    }

    @Override
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override
    public final rwb[] M() {
        return this.a0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override
    public final void X(Canvas canvas) {
        cu9 cu9Var = this.Z;
        int i = cu9Var.f;
        du9 du9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, du9Var.C, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            cu9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        cu9Var.d(canvas, cu9Var.T);
        if (du9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            bn.drawAnimatedEmojis(canvas, cu9Var.b, cu9Var.F, 0.0f, cu9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        if (j0 != 0) {
            canvas.restore();
        }
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate((((float) (System.currentTimeMillis() % 2000)) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, du9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        int i2;
        cu9 cu9Var = this.Z;
        int i3 = cu9Var.f;
        du9 du9Var = this.a;
        int i4 = du9Var.C;
        TextPaint textPaint = du9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i4, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            cu9Var.c = (this.b.left + j0) - i3;
        }
        canvas.save();
        canvas.translate(j0 - i3, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        if (du9Var.D()) {
            i2 = eyb.Sc;
        } else {
            i2 = eyb.Rc;
        }
        textPaint.linkColor = eyb.u0(i2, du9Var.D);
        hp7.b(canvas, cu9Var.b, i, f, new qe8(this, this.Y, (byte) 25));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate((((float) (System.currentTimeMillis() % 2000)) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, du9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        cu9 cu9Var = this.Z;
        if (j0 == 0) {
            return cu9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = cu9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            cu9 cu9Var = this.Z;
            cu9Var.c = (i + j0) - cu9Var.f;
        }
    }

    public final int j0() {
        du9 du9Var = this.a;
        if (!du9Var.H()) {
            return 0;
        }
        int M = (du9Var.C + du9Var.T) - bm.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        int i;
        du9 du9Var = this.a;
        if (du9Var.D()) {
            i = eyb.Qc;
        } else {
            i = eyb.Pc;
        }
        int u0 = eyb.u0(i, du9Var.D);
        if (this.c0 != null && this.b0 == u0) {
            return;
        }
        this.b0 = u0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{eyb.p1(0.7f, u0), eyb.p1(0.25f, u0), eyb.p1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
        this.c0 = linearGradient;
        Paint paint = this.e0;
        paint.setShader(linearGradient);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        zs9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, rs9 rs9Var) {
        cu9 cu9Var = this.Z;
        if (cu9Var.o(characterStyle, rs9Var)) {
            Rect rect = this.b;
            rs9Var.e = (j0() + rect.left) - cu9Var.f;
            rs9Var.f = i + rect.top;
            return true;
        }
        return false;
    }
}
