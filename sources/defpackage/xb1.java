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
public final class xb1 extends TextView {
    public wc6 a;
    public hd6 b;
    public final dd6 c;
    public final Paint d;

    public xb1(Context context, Paint paint) {
        super(context);
        this.d = paint;
        this.c = new dd6(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        wc6 wc6Var = this.a;
        if (wc6Var != null) {
            canvas.drawPath(wc6Var, this.d);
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
            mic[] micVarArr = (mic[]) spanned.getSpans(0, spanned.length(), mic.class);
            if (micVarArr != null && micVarArr.length > 0) {
                wc6 wc6Var = new wc6(true);
                this.a = wc6Var;
                wc6Var.n = false;
                for (int i5 = 0; i5 < micVarArr.length; i5++) {
                    int spanStart = spanned.getSpanStart(micVarArr[i5]);
                    int spanEnd = spanned.getSpanEnd(micVarArr[i5]);
                    this.a.d(getLayout(), spanStart, 0.0f);
                    if (getText() != null) {
                        i3 = getPaint().baselineShift;
                    } else {
                        i3 = 0;
                    }
                    wc6 wc6Var2 = this.a;
                    if (i3 != 0) {
                        if (i3 > 0) {
                            f = 5.0f;
                        } else {
                            f = -2.0f;
                        }
                        i4 = bm.M(f) + i3;
                    } else {
                        i4 = 0;
                    }
                    wc6Var2.o = i4;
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
        dd6 dd6Var = this.c;
        if (action == 0 || motionEvent.getAction() == 1) {
            int lineForVertical = layout.getLineForVertical(y);
            float f = x;
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            float lineLeft = layout.getLineLeft(lineForVertical);
            if (lineLeft <= f && layout.getLineWidth(lineForVertical) + lineLeft >= f && y >= 0 && y <= layout.getHeight()) {
                Spannable spannable = (Spannable) layout.getText();
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    dd6Var.e(true);
                    if (motionEvent.getAction() == 0) {
                        hd6 hd6Var = new hd6(clickableSpanArr[0], null, motionEvent.getX(), motionEvent.getY(), 0);
                        this.b = hd6Var;
                        hd6Var.d(771751935);
                        dd6Var.a(this.b, null);
                        int spanStart = spannable.getSpanStart(this.b.i);
                        int spanEnd = spannable.getSpanEnd(this.b.i);
                        wc6 b = this.b.b();
                        b.d(layout, spanStart, 0.0f);
                        layout.getSelectionPath(spanStart, spanEnd, b);
                        return true;
                    }
                    if (motionEvent.getAction() == 1) {
                        hd6 hd6Var2 = this.b;
                        if (hd6Var2 != null) {
                            CharacterStyle characterStyle = hd6Var2.i;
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
            dd6Var.e(true);
            this.b = null;
        }
        return super.onTouchEvent(motionEvent);
    }
}
