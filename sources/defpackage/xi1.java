package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class xi1 extends me8 {
    public final yi1 H;

    public xi1(yi1 yi1Var, Context context, int i, long j, k0c k0cVar) {
        super(i, j, k0cVar, context);
        this.H = yi1Var;
    }

    @Override
    public final void b(int i, boolean z) {
        super.b(i, z);
        yi1 yi1Var = this.H;
        TextView textView = yi1Var.d;
        if (textView != null) {
            textView.setTextColor(yi1Var.b.h.getTextColor());
        }
    }
}
