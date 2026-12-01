package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class yy4 extends View {
    public final xy4 a;

    public yy4(Context context) {
        super(context);
        xy4 xy4Var = new xy4();
        this.a = xy4Var;
        xy4Var.r = this;
        xy4Var.d.p0(this);
    }

    public xy4 getDrawable() {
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
        xy4 xy4Var = this.a;
        xy4Var.d.K();
        gm.release((View) null, xy4Var.q);
        xy4Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        xy4 xy4Var = this.a;
        xy4Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        xy4Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        xy4 xy4Var = this.a;
        xy4Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + xy4Var.t, getPaddingBottom() + getPaddingTop() + xy4Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        xy4 xy4Var = this.a;
        xy4Var.m = charSequence;
        xy4Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
