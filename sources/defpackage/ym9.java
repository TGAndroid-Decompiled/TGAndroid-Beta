package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class ym9 extends View {
    public final yr9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final xh7 e;
    public final bn9 f;

    public ym9(bn9 bn9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = bn9Var;
        this.b = i;
        int i2 = bn9Var.n;
        int d = k10.d(32.0f, bm.q.x, bm.M(240.0f));
        iwb iwbVar = bn9Var.r;
        o39 o39Var = new o39(this, (byte) 20);
        bt9 bt9Var = new bt9(i2, d, iwbVar);
        SpannableStringBuilder l = bt9Var.l(pageButton.text, bt9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        yr9 yr9Var = new yr9(bt9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, o39Var);
        this.a = yr9Var;
        this.e = new xh7(this, i, (byte) 18);
        yr9Var.e = yr9Var.i();
        setContentDescription(hu9.l(pageButton.text));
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
        bm.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        yr9 yr9Var = this.a;
        canvas.translate(0.0f, (height - yr9Var.d()) / 2.0f);
        yr9Var.b(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        yr9 yr9Var = this.a;
        setMeasuredDimension(yr9Var.e, bm.M(8.0f) + yr9Var.d());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
