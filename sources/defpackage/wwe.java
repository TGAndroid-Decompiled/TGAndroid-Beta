package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class wwe extends TextView {
    public final mre a;
    public final df5 b;

    public wwe(Context context, df5 df5Var) {
        super(context);
        this.b = df5Var;
        this.a = new mre(this, (byte) 10);
    }

    public final void a() {
        String M0;
        mre mreVar = this.a;
        removeCallbacks(mreVar);
        int o = this.b.o();
        if (o > 0) {
            M0 = qo6.a0(null, null, 2131742379, df5.c(o));
        } else {
            M0 = qo6.M0(2131742378, null);
        }
        setText(M0);
        if (o > 0 && isAttachedToWindow()) {
            postDelayed(mreVar, 1000L);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        removeCallbacks(this.a);
        super.onDetachedFromWindow();
    }
}
