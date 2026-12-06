package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class y31 extends u21 {
    public final md0 a;
    public final db6 b;
    public final db6 c;
    public final LinearLayout d;

    public y31(nvb nvbVar, Context context, boolean z) {
        super(context, nvbVar);
        f31 f31Var;
        md0 md0Var = new md0(context, false);
        this.a = md0Var;
        md0Var.setStyle(11);
        md0Var.setAvatarsTextSize(ul.M(18.0f));
        addView(md0Var, n0f.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            f31Var = new f31(context, null, (byte) 1);
            this.b = f31Var;
            yt7.i(f31Var);
            f31Var.setTypeface(Typeface.SANS_SERIF);
            f31Var.setTextSize(1, 15.0f);
            f31Var.setEllipsize(TextUtils.TruncateAt.END);
            f31Var.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
            f31Var.setGravity(fg6.a0 ? 5 : 3);
            addView(f31Var, n0f.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, n0f.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            f31 f31Var2 = new f31(context, null, (byte) 2);
            this.b = f31Var2;
            yt7.i(f31Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            f31Var2.setTypeface(typeface);
            f31Var2.setTextSize(1, 14.0f);
            f31Var2.setTypeface(ul.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            f31Var2.setEllipsize(truncateAt);
            f31Var2.setMaxLines(1);
            linearLayout.addView(f31Var2);
            db6 db6Var = new db6(context, null);
            this.c = db6Var;
            db6Var.setTypeface(typeface);
            db6Var.setTextSize(1, 12.0f);
            db6Var.setEllipsize(truncateAt);
            db6Var.setSingleLine(false);
            db6Var.setMaxLines(3);
            qwb.G(db6Var, svb.vj, nvbVar);
            linearLayout.addView(db6Var, n0f.t(-2, -2, 0, 0, 0, 0, 0));
            f31Var = f31Var2;
        }
        qwb.G(f31Var, svb.vj, nvbVar);
        setTextColor(getThemedColor(svb.wj));
        setBackground(getThemedColor(svb.uj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        db6 db6Var = this.c;
        if (db6Var != null) {
            db6Var.setTextColor(i);
        }
    }
}
