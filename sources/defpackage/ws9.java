package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
public final class ws9 extends c8 {
    public final int e0;
    public long f0;
    public us9 g0;

    public ws9(int i, f6c f6cVar, Context context) {
        super(0, f6cVar, context, false, false);
        this.e0 = i;
        setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
        int i2 = j6c.y8;
        int i3 = j6c.z8;
        c(i2, i3);
        h(j6c.u0(i3, f6cVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(cm.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new jd(this, (byte) 16));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = cm.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }
}
