package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class wyc extends TextView {
    public final inc a;
    public final t85 b;

    public wyc(Context context, t85 t85Var) {
        super(context);
        this.b = t85Var;
        this.a = new inc(this, (byte) 24);
    }

    public final void a() {
        String M0;
        inc incVar = this.a;
        removeCallbacks(incVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = kh6.a0(null, null, 2131742524, t85.a(k));
        } else {
            M0 = kh6.M0(2131742523, null);
        }
        setText(M0);
        if (k > 0 && isAttachedToWindow()) {
            postDelayed(incVar, 1000L);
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
