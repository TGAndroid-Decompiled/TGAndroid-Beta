package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;
public final class zg9 extends FrameLayout {
    public final rd6 a;
    public final ud6 b;
    public final CheckBoxSquare c;

    public zg9(Context context, k0c k0cVar) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(checkBoxSquare, n6f.d(18, 18.0f, i | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        rd6 rd6Var = new rd6(this);
        this.a = rd6Var;
        ud6 ud6Var = new ud6(context, rd6Var, k0cVar);
        this.b = ud6Var;
        r1c.X(ud6Var, p0c.A6, k0cVar);
        r1c.G(ud6Var, p0c.D6, k0cVar);
        ud6Var.setTextSize(1, 15.0f);
        ud6Var.setMaxLines(2);
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ud6Var.setGravity(i2 | 16);
        ud6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = wi6.a0;
        int i3 = (z ? 5 : 3) | 48;
        if (z) {
            f = 16.0f;
        } else {
            f = 58.0f;
        }
        if (z) {
            f2 = 58.0f;
        } else {
            f2 = 16.0f;
        }
        addView(ud6Var, n6f.d(-1, -1.0f, i3, f, 21.0f, f2, 21.0f));
        setWillNotDraw(false);
    }

    public CheckBoxSquare getCheckBox() {
        return this.c;
    }

    public TextView getTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        rd6 rd6Var = this.a;
        if (rd6Var != null) {
            canvas.save();
            ud6 ud6Var = this.b;
            canvas.translate(ud6Var.getLeft(), ud6Var.getTop());
            if (rd6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    public void setChecked(boolean z) {
        this.c.a(z, true);
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
