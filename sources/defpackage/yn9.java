package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class yn9 extends View {
    public final at9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final ki7 e;
    public final bo9 f;

    public yn9(bo9 bo9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = bo9Var;
        this.b = i;
        int i2 = bo9Var.n;
        int d = o40.d(32.0f, bm.q.x, bm.M(240.0f));
        ayb aybVar = bo9Var.r;
        j49 j49Var = new j49(this, (byte) 21);
        du9 du9Var = new du9(i2, d, aybVar);
        SpannableStringBuilder l = du9Var.l(pageButton.text, du9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        at9 at9Var = new at9(du9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, j49Var);
        this.a = at9Var;
        this.e = new ki7(this, i, (byte) 18);
        at9Var.e = at9Var.i();
        setContentDescription(iv9.l(pageButton.text));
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
        at9 at9Var = this.a;
        canvas.translate(0.0f, (height - at9Var.d()) / 2.0f);
        at9Var.b(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        at9 at9Var = this.a;
        setMeasuredDimension(at9Var.e, bm.M(8.0f) + at9Var.d());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yn9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
