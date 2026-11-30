package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class w63 extends bn6 {
    public final int e;
    public final xnb f;
    public final lnb[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public w63(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, xnb xnbVar, lnb[] lnbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = xnbVar;
        this.h = lnbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        nrb.X(textView, pqb.j5, null);
        km8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (sc6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        if (sc6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, que.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        nrb.X(textView2, pqb.n5, null);
        km8.w(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (sc6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, que.d(-2, -1.0f, (sc6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        cz0 cz0Var = new cz0(activity);
        this.c = cz0Var;
        cz0Var.setReportChanges(true);
        cz0Var.setDelegate(new hk4(this, (byte) 15));
        cz0Var.setImportantForAccessibility(2);
        addView(cz0Var, que.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(cz0Var.getSeekBarAccessibilityDelegate());
    }
}
