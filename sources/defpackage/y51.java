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
public class y51 extends n86 {
    private final Path M;
    public final RectF N;
    public z51 O;
    public z51 P;

    public y51(Context context) {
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
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.ellipsize(getText(), getPaint(), (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - this.P.a()) - hm.L(4.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.append((CharSequence) spannableString);
            setText(spannableStringBuilder);
            this.P = null;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        z51 z51Var;
        Runnable runnable;
        z51 z51Var2;
        Layout layout;
        int action = motionEvent.getAction();
        float x = motionEvent.getX() - getPaddingLeft();
        int y = ((int) motionEvent.getY()) - getPaddingTop();
        if ((getText() instanceof Spanned) && (layout = getLayout()) != null && y >= 0 && y < layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(y);
            Spanned spanned = (Spanned) getText();
            z51[] z51VarArr = (z51[]) spanned.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), z51.class);
            for (int i = 0; i < z51VarArr.length; i++) {
                z51Var = z51VarArr[i];
                layout.getSelectionPath(spanned.getSpanStart(z51Var), spanned.getSpanEnd(z51Var), this.M);
                Path path = this.M;
                RectF rectF = this.N;
                path.computeBounds(rectF, true);
                if (rectF.contains(x, y)) {
                    break;
                }
            }
        }
        z51Var = null;
        if (action == 0) {
            this.O = z51Var;
            if (z51Var != null) {
                v51 v51Var = z51Var.e;
                if (v51Var == null) {
                    v51Var = new v51(this);
                    z51Var.e = v51Var;
                }
                v51Var.c(true);
                return true;
            }
        } else if (action != 1 && action != 3) {
            if (action == 2 && (z51Var2 = this.O) != null && z51Var2 != z51Var) {
                v51 v51Var2 = z51Var2.e;
                if (v51Var2 == null) {
                    v51Var2 = new v51(this);
                    z51Var2.e = v51Var2;
                }
                v51Var2.c(false);
                this.O = null;
            }
        } else {
            z51 z51Var3 = this.O;
            if (z51Var3 != null) {
                v51 v51Var3 = z51Var3.e;
                if (v51Var3 == null) {
                    v51Var3 = new v51(this);
                    z51Var3.e = v51Var3;
                }
                v51Var3.c(false);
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

    public y51(Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.M = new Path();
        this.N = new RectF();
    }
}
