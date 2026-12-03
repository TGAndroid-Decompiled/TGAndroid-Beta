package defpackage;

import android.content.Context;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.MotionEvent;
public class w51 extends ma6 {
    private final Path M;
    public final RectF N;
    public x51 O;
    public x51 P;

    public w51(Context context) {
        super(context, null);
        this.M = new Path();
        this.N = new RectF();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.P != null && getMeasuredWidth() > 0) {
            SpannableString spannableString = new SpannableString(" btn");
            spannableString.setSpan(this.P, 1, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.ellipsize(getText(), getPaint(), (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - this.P.a()) - ol.M(4.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.append((CharSequence) spannableString);
            setText(spannableStringBuilder);
            this.P = null;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        x51 x51Var;
        Runnable runnable;
        x51 x51Var2;
        Layout layout;
        int action = motionEvent.getAction();
        float x = motionEvent.getX() - getPaddingLeft();
        int y = ((int) motionEvent.getY()) - getPaddingTop();
        if ((getText() instanceof Spanned) && (layout = getLayout()) != null && y >= 0 && y < layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(y);
            Spanned spanned = (Spanned) getText();
            x51[] x51VarArr = (x51[]) spanned.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), x51.class);
            for (int i = 0; i < x51VarArr.length; i++) {
                x51Var = x51VarArr[i];
                layout.getSelectionPath(spanned.getSpanStart(x51Var), spanned.getSpanEnd(x51Var), this.M);
                Path path = this.M;
                RectF rectF = this.N;
                path.computeBounds(rectF, true);
                if (rectF.contains(x, y)) {
                    break;
                }
            }
        }
        x51Var = null;
        if (action == 0) {
            this.O = x51Var;
            if (x51Var != null) {
                t51 t51Var = x51Var.e;
                if (t51Var == null) {
                    t51Var = new t51(this);
                    x51Var.e = t51Var;
                }
                t51Var.c(true);
                return true;
            }
        } else if (action != 1 && action != 3) {
            if (action == 2 && (x51Var2 = this.O) != null && x51Var2 != x51Var) {
                t51 t51Var2 = x51Var2.e;
                if (t51Var2 == null) {
                    t51Var2 = new t51(this);
                    x51Var2.e = t51Var2;
                }
                t51Var2.c(false);
                this.O = null;
            }
        } else {
            x51 x51Var3 = this.O;
            if (x51Var3 != null) {
                t51 t51Var3 = x51Var3.e;
                if (t51Var3 == null) {
                    t51Var3 = new t51(this);
                    x51Var3.e = t51Var3;
                }
                t51Var3.c(false);
                if (action == 1 && (runnable = this.O.d) != null) {
                    runnable.run();
                }
            }
            this.O = null;
        }
        if (this.O == null && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public w51(Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.M = new Path();
        this.N = new RectF();
    }
}
