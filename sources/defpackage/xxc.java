package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class xxc extends TextView {
    public final nnc a;
    public final i75 b;

    public xxc(Context context, i75 i75Var) {
        super(context);
        this.b = i75Var;
        this.a = new nnc(this, (byte) 18);
    }

    public final void a() {
        String M0;
        nnc nncVar = this.a;
        removeCallbacks(nncVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = ag6.a0(null, null, 2131742532, i75.a(k));
        } else {
            M0 = ag6.M0(2131742531, null);
        }
        setText(M0);
        if (k > 0 && isAttachedToWindow()) {
            postDelayed(nncVar, 1000L);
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
