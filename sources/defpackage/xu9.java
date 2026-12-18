package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class xu9 extends View {
    public final zz9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final do7 e;
    public final av9 f;

    public xu9(av9 av9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = av9Var;
        this.b = i;
        int i2 = av9Var.n;
        int d = y40.d(32.0f, cm.q.x, cm.M(240.0f));
        f6c f6cVar = av9Var.r;
        bb9 bb9Var = new bb9(this, (byte) 23);
        d1a d1aVar = new d1a(i2, d, f6cVar);
        SpannableStringBuilder l = d1aVar.l(pageButton.text, d1a.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        zz9 zz9Var = new zz9(d1aVar, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, bb9Var);
        this.a = zz9Var;
        this.e = new do7(this, i, (byte) 18);
        zz9Var.e = zz9Var.h();
        setContentDescription(i2a.l(pageButton.text));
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
        cm.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        zz9 zz9Var = this.a;
        canvas.translate(0.0f, (height - zz9Var.c()) / 2.0f);
        zz9Var.a(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        zz9 zz9Var = this.a;
        setMeasuredDimension(zz9Var.e, cm.M(8.0f) + zz9Var.c());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
