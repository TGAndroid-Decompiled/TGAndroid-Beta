package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;
public final class xa1 extends TextView {
    public j96 a;
    public u96 b;
    public final q96 c;
    public final Paint d;

    public xa1(Context context, Paint paint) {
        super(context);
        this.d = paint;
        this.c = new q96(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        j96 j96Var = this.a;
        if (j96Var != null) {
            canvas.drawPath(j96Var, this.d);
        }
        if (this.c.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        float f;
        super.onMeasure(i, i2);
        if (getText() instanceof Spanned) {
            Spanned spanned = (Spanned) getText();
            jdc[] jdcVarArr = (jdc[]) spanned.getSpans(0, spanned.length(), jdc.class);
            if (jdcVarArr != null && jdcVarArr.length > 0) {
                j96 j96Var = new j96(true);
                this.a = j96Var;
                j96Var.n = false;
                for (int i5 = 0; i5 < jdcVarArr.length; i5++) {
                    int spanStart = spanned.getSpanStart(jdcVarArr[i5]);
                    int spanEnd = spanned.getSpanEnd(jdcVarArr[i5]);
                    this.a.d(getLayout(), spanStart, 0.0f);
                    if (getText() != null) {
                        i3 = getPaint().baselineShift;
                    } else {
                        i3 = 0;
                    }
                    j96 j96Var2 = this.a;
                    if (i3 != 0) {
                        if (i3 > 0) {
                            f = 5.0f;
                        } else {
                            f = -2.0f;
                        }
                        i4 = gl.M(f) + i3;
                    } else {
                        i4 = 0;
                    }
                    j96Var2.o = i4;
                    getLayout().getSelectionPath(spanStart, spanEnd, this.a);
                }
                this.a.n = true;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Layout layout = getLayout();
        int x = (int) (motionEvent.getX() - 0.0f);
        int y = (int) (motionEvent.getY() - 0.0f);
        int action = motionEvent.getAction();
        q96 q96Var = this.c;
        if (action == 0 || motionEvent.getAction() == 1) {
            int lineForVertical = layout.getLineForVertical(y);
            float f = x;
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            float lineLeft = layout.getLineLeft(lineForVertical);
            if (lineLeft <= f && layout.getLineWidth(lineForVertical) + lineLeft >= f && y >= 0 && y <= layout.getHeight()) {
                Spannable spannable = (Spannable) layout.getText();
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    q96Var.e(true);
                    if (motionEvent.getAction() == 0) {
                        u96 u96Var = new u96(clickableSpanArr[0], null, motionEvent.getX(), motionEvent.getY(), 0);
                        this.b = u96Var;
                        u96Var.d(771751935);
                        q96Var.a(this.b, null);
                        int spanStart = spannable.getSpanStart(this.b.i);
                        int spanEnd = spannable.getSpanEnd(this.b.i);
                        j96 b = this.b.b();
                        b.d(layout, spanStart, 0.0f);
                        layout.getSelectionPath(spanStart, spanEnd, b);
                        return true;
                    }
                    if (motionEvent.getAction() == 1) {
                        u96 u96Var2 = this.b;
                        if (u96Var2 != null) {
                            CharacterStyle characterStyle = u96Var2.i;
                            ClickableSpan clickableSpan = clickableSpanArr[0];
                            if (characterStyle == clickableSpan) {
                                clickableSpan.onClick(this);
                            }
                        }
                        this.b = null;
                    }
                    return true;
                }
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            q96Var.e(true);
            this.b = null;
        }
        return super.onTouchEvent(motionEvent);
    }
}
