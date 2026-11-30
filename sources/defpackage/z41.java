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
public class z41 extends v86 {
    private final Path M;
    public final RectF N;
    public a51 O;
    public a51 P;

    public z41(Context context) {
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
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.ellipsize(getText(), getPaint(), (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - this.P.a()) - hl.M(4.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.append((CharSequence) spannableString);
            setText(spannableStringBuilder);
            this.P = null;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a51 a51Var;
        Runnable runnable;
        a51 a51Var2;
        Layout layout;
        int action = motionEvent.getAction();
        float x = motionEvent.getX() - getPaddingLeft();
        int y = ((int) motionEvent.getY()) - getPaddingTop();
        if ((getText() instanceof Spanned) && (layout = getLayout()) != null && y >= 0 && y < layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(y);
            Spanned spanned = (Spanned) getText();
            a51[] a51VarArr = (a51[]) spanned.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), a51.class);
            for (int i = 0; i < a51VarArr.length; i++) {
                a51Var = a51VarArr[i];
                layout.getSelectionPath(spanned.getSpanStart(a51Var), spanned.getSpanEnd(a51Var), this.M);
                Path path = this.M;
                RectF rectF = this.N;
                path.computeBounds(rectF, true);
                if (rectF.contains(x, y)) {
                    break;
                }
            }
        }
        a51Var = null;
        if (action == 0) {
            this.O = a51Var;
            if (a51Var != null) {
                w41 w41Var = a51Var.e;
                if (w41Var == null) {
                    w41Var = new w41(this);
                    a51Var.e = w41Var;
                }
                w41Var.c(true);
                return true;
            }
        } else if (action != 1 && action != 3) {
            if (action == 2 && (a51Var2 = this.O) != null && a51Var2 != a51Var) {
                w41 w41Var2 = a51Var2.e;
                if (w41Var2 == null) {
                    w41Var2 = new w41(this);
                    a51Var2.e = w41Var2;
                }
                w41Var2.c(false);
                this.O = null;
            }
        } else {
            a51 a51Var3 = this.O;
            if (a51Var3 != null) {
                w41 w41Var3 = a51Var3.e;
                if (w41Var3 == null) {
                    w41Var3 = new w41(this);
                    a51Var3.e = w41Var3;
                }
                w41Var3.c(false);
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

    public z41(Context context, trb trbVar) {
        super(context, trbVar);
        this.M = new Path();
        this.N = new RectF();
    }
}
