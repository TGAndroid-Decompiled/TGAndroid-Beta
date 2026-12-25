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
public class z71 extends tj6 {
    private final Path P;
    public final RectF Q;
    public a81 R;
    public a81 S;

    public z71(Context context) {
        super(context, null);
        this.P = new Path();
        this.Q = new RectF();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.S != null && getMeasuredWidth() > 0) {
            SpannableString spannableString = new SpannableString(" btn");
            spannableString.setSpan(this.S, 1, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.ellipsize(getText(), getPaint(), (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - this.S.a()) - cn.M(4.0f), TextUtils.TruncateAt.END));
            spannableStringBuilder.append((CharSequence) spannableString);
            setText(spannableStringBuilder);
            this.S = null;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a81 a81Var;
        Runnable runnable;
        a81 a81Var2;
        Layout layout;
        int action = motionEvent.getAction();
        float x = motionEvent.getX() - getPaddingLeft();
        int y = ((int) motionEvent.getY()) - getPaddingTop();
        if ((getText() instanceof Spanned) && (layout = getLayout()) != null && y >= 0 && y < layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(y);
            Spanned spanned = (Spanned) getText();
            a81[] a81VarArr = (a81[]) spanned.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), a81.class);
            for (int i = 0; i < a81VarArr.length; i++) {
                a81Var = a81VarArr[i];
                layout.getSelectionPath(spanned.getSpanStart(a81Var), spanned.getSpanEnd(a81Var), this.P);
                Path path = this.P;
                RectF rectF = this.Q;
                path.computeBounds(rectF, true);
                if (rectF.contains(x, y)) {
                    break;
                }
            }
        }
        a81Var = null;
        if (action == 0) {
            this.R = a81Var;
            if (a81Var != null) {
                t71 t71Var = a81Var.e;
                if (t71Var == null) {
                    t71Var = new t71(this);
                    a81Var.e = t71Var;
                }
                t71Var.c(true);
                return true;
            }
        } else if (action != 1 && action != 3) {
            if (action == 2 && (a81Var2 = this.R) != null && a81Var2 != a81Var) {
                t71 t71Var2 = a81Var2.e;
                if (t71Var2 == null) {
                    t71Var2 = new t71(this);
                    a81Var2.e = t71Var2;
                }
                t71Var2.c(false);
                this.R = null;
            }
        } else {
            a81 a81Var3 = this.R;
            if (a81Var3 != null) {
                t71 t71Var3 = a81Var3.e;
                if (t71Var3 == null) {
                    t71Var3 = new t71(this);
                    a81Var3.e = t71Var3;
                }
                t71Var3.c(false);
                if (action == 1 && (runnable = this.R.d) != null) {
                    runnable.run();
                }
            }
            this.R = null;
        }
        if (this.R == null && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public z71(Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.P = new Path();
        this.Q = new RectF();
    }
}
