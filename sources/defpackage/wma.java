package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class wma extends FrameLayout {
    public final lf0 a;
    public final oma b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final iwb h;

    public wma(Context context, iwb iwbVar) {
        super(context);
        this.f = njc.t0;
        this.h = iwbVar;
        setWillNotDraw(false);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(bm.M(28.0f));
        addView(lf0Var, k1f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        lxb.X(textView, nwb.j5, iwbVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, k1f.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new oma(this, iwbVar, (byte) 1);
        int i = nwb.i6;
        Drawable Y = nwb.Y(nwb.x0(null, i, false), bm.M(2.0f), bm.M(2.0f));
        hxb M = lxb.M(i);
        setBackground(Y);
        lxb.j(this, Y, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(103.0f), 1073741824));
    }

    public void setAsNewBotForumTopic(boolean z) {
        int i;
        if (z) {
            i = 2131745099;
        } else {
            i = 2131745098;
        }
        this.c.setText(kh6.M0(i, null));
        lf0 lf0Var = this.a;
        lf0Var.setAnimatedEmojiDrawable(null);
        yr4 yr4Var = new yr4(yr4.k[0]);
        l86 l86Var = new l86(1, null);
        l86Var.a("");
        l86Var.i = 1.8f;
        zo2 zo2Var = new zo2(yr4Var, l86Var, 0, 0);
        zo2Var.x = true;
        lf0Var.setImageDrawable(zo2Var);
    }
}
