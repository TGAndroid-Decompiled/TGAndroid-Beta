package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class xn9 extends View {
    public final zs9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final ji7 e;
    public final ao9 f;

    public xn9(ao9 ao9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = ao9Var;
        this.b = i;
        int i2 = ao9Var.n;
        int d = o40.d(32.0f, bm.q.x, bm.M(240.0f));
        yxb yxbVar = ao9Var.r;
        i49 i49Var = new i49(this, (byte) 21);
        cu9 cu9Var = new cu9(i2, d, yxbVar);
        SpannableStringBuilder l = cu9Var.l(pageButton.text, cu9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        zs9 zs9Var = new zs9(cu9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, i49Var);
        this.a = zs9Var;
        this.e = new ji7(this, i, (byte) 18);
        zs9Var.e = zs9Var.i();
        setContentDescription(hv9.l(pageButton.text));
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
        zs9 zs9Var = this.a;
        canvas.translate(0.0f, (height - zs9Var.d()) / 2.0f);
        zs9Var.b(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        zs9 zs9Var = this.a;
        setMeasuredDimension(zs9Var.e, bm.M(8.0f) + zs9Var.d());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
