package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class zi1 extends zb8 {
    public final aj1 H;

    public zi1(aj1 aj1Var, Context context, int i, long j, iwb iwbVar) {
        super(i, j, iwbVar, context);
        this.H = aj1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        aj1 aj1Var = this.H;
        TextView textView = aj1Var.d;
        if (textView != null) {
            textView.setTextColor(aj1Var.b.h.getTextColor());
        }
    }
}
