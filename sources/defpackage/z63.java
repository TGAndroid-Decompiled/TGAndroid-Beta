package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class z63 extends dq6 {
    public final int e;
    public final hse f;
    public final vre[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public z63(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, hse hseVar, vre[] vreVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = hseVar;
        this.h = vreVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        bwe.X(textView, ave.d5, null);
        qp8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        if (rf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, g2i.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        bwe.X(textView2, ave.h5, null);
        qp8.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (rf6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, g2i.d(-2, -1.0f, (rf6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        i01 i01Var = new i01(activity);
        this.c = i01Var;
        i01Var.setReportChanges(true);
        i01Var.setDelegate(new ej4(this, (byte) 15));
        i01Var.setImportantForAccessibility(2);
        addView(i01Var, g2i.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(i01Var.getSeekBarAccessibilityDelegate());
    }
}
