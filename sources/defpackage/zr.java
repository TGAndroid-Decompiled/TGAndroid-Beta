package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class zr extends u21 {
    public zr(LaunchActivity launchActivity, s66 s66Var) {
        super(launchActivity, null);
        es esVar = new es(getContext());
        TextView textView = new TextView(getContext());
        addView(esVar, n0f.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        qwb.X(textView, svb.wj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, n0f.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        esVar.setImageDrawable(launchActivity.getDrawable(s66Var.b));
        esVar.setOuterPadding(ul.M(8.0f));
        esVar.setBackgroundOuterPadding(ul.M(24.0f));
        esVar.setForeground(s66Var.c);
        to9.r(null, null, 2131754223, new Object[]{fg6.M0(s66Var.d, null)}, textView);
    }
}
