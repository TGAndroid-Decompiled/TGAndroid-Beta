package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class xj9 extends View {
    public final yo9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final xh7 e;
    public final ak9 f;

    public xj9(ak9 ak9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = ak9Var;
        this.b = i;
        int i2 = ak9Var.n;
        int d = m00.d(32.0f, gl.q.x, gl.M(240.0f));
        atb atbVar = ak9Var.r;
        v89 v89Var = new v89(this, (byte) 10);
        bq9 bq9Var = new bq9(i2, d, atbVar);
        SpannableStringBuilder l = bq9Var.l(pageButton.text, bq9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        yo9 yo9Var = new yo9(bq9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, v89Var);
        this.a = yo9Var;
        this.e = new xh7(this, i, (byte) 14);
        yo9Var.e = yo9Var.i();
        setContentDescription(gr9.l(pageButton.text));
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
        yo9 yo9Var = this.a;
        canvas.translate(0.0f, (height - yo9Var.d()) / 2.0f);
        yo9Var.b(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        yo9 yo9Var = this.a;
        setMeasuredDimension(yo9Var.e, gl.M(8.0f) + yo9Var.d());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
