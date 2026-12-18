package defpackage;

import android.content.Context;
import android.widget.TextView;
public abstract class ymf {
    public static mi6 a(Context context, float f, int i, boolean z, f6c f6cVar) {
        int i2 = j6c.Rc;
        mi6 mi6Var = new mi6(context, null);
        mi6Var.setTextSize(1, f);
        m7c.X(mi6Var, i, f6cVar);
        m7c.G(mi6Var, i2, f6cVar);
        if (z) {
            mi6Var.setTypeface(cm.o());
        }
        return mi6Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, f6c f6cVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        m7c.X(textView, i, f6cVar);
        if (z) {
            textView.setTypeface(cm.o());
        }
        return textView;
    }
}
