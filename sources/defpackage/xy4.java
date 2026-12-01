package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class xy4 extends View {
    public final wy4 a;

    public xy4(Context context) {
        super(context);
        wy4 wy4Var = new wy4();
        this.a = wy4Var;
        wy4Var.r = this;
        wy4Var.d.p0(this);
    }

    public wy4 getDrawable() {
        return this.a;
    }

    public TextPaint getTextPaint() {
        return this.a.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.d.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wy4 wy4Var = this.a;
        wy4Var.d.K();
        gm.release((View) null, wy4Var.q);
        wy4Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        wy4 wy4Var = this.a;
        wy4Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        wy4Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        wy4 wy4Var = this.a;
        wy4Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + wy4Var.t, getPaddingBottom() + getPaddingTop() + wy4Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        wy4 wy4Var = this.a;
        wy4Var.m = charSequence;
        wy4Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
