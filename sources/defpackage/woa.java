package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class woa extends FrameLayout {
    public final cg0 a;
    public final ooa b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final ule h;

    public woa(Context context, ule uleVar) {
        super(context);
        this.f = t9f.w0;
        this.h = uleVar;
        setWillNotDraw(false);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(28.0f));
        addView(cg0Var, euh.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        ane.X(textView, yle.d5, uleVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, euh.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new ooa(this, uleVar, (byte) 1);
        int i = yle.c6;
        Drawable W = yle.W(yle.v0(null, i, false), nm.M(2.0f), nm.M(2.0f));
        wme M = ane.M(i);
        setBackground(W);
        ane.j(this, W, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(103.0f), 1073741824));
    }

    public void setAsNewBotForumTopic(boolean z) {
        int i;
        if (z) {
            i = 2131744958;
        } else {
            i = 2131744957;
        }
        this.c.setText(fj6.M0(i, null));
        cg0 cg0Var = this.a;
        cg0Var.setAnimatedEmojiDrawable(null);
        it4 it4Var = new it4(it4.k[0]);
        r96 r96Var = new r96(1, null);
        r96Var.a("");
        r96Var.i = 1.8f;
        wo2 wo2Var = new wo2(it4Var, r96Var, 0, 0);
        wo2Var.x = true;
        cg0Var.setImageDrawable(wo2Var);
    }
}
