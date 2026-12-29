package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class wo9 extends View {
    public final ut9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final yl7 e;
    public final zo9 f;

    public wo9(zo9 zo9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = zo9Var;
        this.b = i;
        int i2 = zo9Var.n;
        int d = h50.d(32.0f, nm.q.x, nm.M(240.0f));
        ule uleVar = zo9Var.r;
        um9 um9Var = new um9(this, (byte) 3);
        xu9 xu9Var = new xu9(i2, d, uleVar);
        SpannableStringBuilder l = xu9Var.l(pageButton.text, xu9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        ut9 ut9Var = new ut9(xu9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, um9Var);
        this.a = ut9Var;
        this.e = new yl7(this, i, (byte) 18);
        ut9Var.e = ut9Var.h();
        setContentDescription(dw9.l(pageButton.text));
        setClickable(true);
        setLongClickable(true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a.k(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        nm.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        ut9 ut9Var = this.a;
        canvas.translate(0.0f, (height - ut9Var.c()) / 2.0f);
        ut9Var.a(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ut9 ut9Var = this.a;
        setMeasuredDimension(ut9Var.e, nm.M(8.0f) + ut9Var.c());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wo9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
