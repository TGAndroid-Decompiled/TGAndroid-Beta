package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class w83 extends tr6 {
    public final int e;
    public final wtb f;
    public final ktb[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public w83(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, wtb wtbVar, ktb[] ktbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = wtbVar;
        this.h = ktbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        lxb.X(textView, nwb.j5, null);
        js8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        if (kh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, k1f.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        lxb.X(textView2, nwb.n5, null);
        js8.w(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (kh6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, k1f.d(-2, -1.0f, (kh6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        k01 k01Var = new k01(activity);
        this.c = k01Var;
        k01Var.setReportChanges(true);
        k01Var.setDelegate(new wr3(this, (byte) 18));
        k01Var.setImportantForAccessibility(2);
        addView(k01Var, k1f.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(k01Var.getSeekBarAccessibilityDelegate());
    }
}
