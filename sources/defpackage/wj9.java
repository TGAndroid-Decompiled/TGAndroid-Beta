package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class wj9 extends View {
    public final wo9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final zh7 e;
    public final zj9 f;

    public wj9(zj9 zj9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = zj9Var;
        this.b = i;
        int i2 = zj9Var.n;
        int d = m00.d(32.0f, gl.q.x, gl.M(240.0f));
        ysb ysbVar = zj9Var.r;
        ba9 ba9Var = new ba9(this, (byte) 8);
        zp9 zp9Var = new zp9(i2, d, ysbVar);
        SpannableStringBuilder l = zp9Var.l(pageButton.text, zp9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        wo9 wo9Var = new wo9(zp9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, ba9Var);
        this.a = wo9Var;
        this.e = new zh7(this, i, (byte) 14);
        wo9Var.e = wo9Var.i();
        setContentDescription(fr9.l(pageButton.text));
        setClickable(true);
        setLongClickable(true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        gl.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        wo9 wo9Var = this.a;
        canvas.translate(0.0f, (height - wo9Var.d()) / 2.0f);
        wo9Var.b(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        wo9 wo9Var = this.a;
        setMeasuredDimension(wo9Var.e, gl.M(8.0f) + wo9Var.d());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
