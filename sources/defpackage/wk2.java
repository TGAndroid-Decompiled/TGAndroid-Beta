package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class wk2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public wk2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = am.M(4.0f);
        int i = jwb.Di;
        int x0 = jwb.x0(null, i, false);
        int i2 = jwb.Fi;
        int x02 = jwb.x0(null, i2, false);
        Drawable i0 = jwb.i0(M, M, M, M, x0, x02, x02);
        dxb M2 = hxb.M(i);
        dxb M3 = hxb.M(i2);
        view.setBackground(i0);
        hxb.j(view, i0, M2, M3, null);
        addView(view, b1f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        ah4.w(textView, jwb.Hi, null, 1, 14.0f);
        addView(textView, b1f.e(-2, -2, 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(80.0f), 1073741824));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
