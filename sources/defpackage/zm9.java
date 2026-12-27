package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class zm9 extends cee {
    public final int q3;

    public zm9(e eVar, ym9 ym9Var, int i) {
        super(eVar, ym9Var, null, null);
        this.q3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(an.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(x0h.b(this.q3, 1, 5) * 48), 1073741824));
    }
}
