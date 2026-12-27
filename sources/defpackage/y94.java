package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class y94 extends cee {
    public final byte q3;

    public y94(Context context, int i, int i2, boolean z, jhe jheVar, ohe oheVar, phe pheVar, krd krdVar, int i3, int i4) {
        super(context, i, i2, z, jheVar, oheVar, pheVar, krdVar, i3, i4);
        this.q3 = (byte) 4;
    }

    @Override
    public final boolean C1(View view) {
        switch (this.q3) {
            case 4:
                if (view instanceof m6e) {
                    m6e m6eVar = (m6e) view;
                    if (m6eVar.N > 0.0f || m6eVar.Q.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.C1(view);
        }
    }

    @Override
    public final Integer d1(int i) {
        switch (this.q3) {
            case 0:
                lce G = this.j3.G(i);
                if (G != null && G.d == 2) {
                    return 0;
                }
                return super.d1(i);
            default:
                return super.d1(i);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.q3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (an.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (an.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (an.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public y94(Context context, int i, int i2, boolean z, jhe jheVar, ohe oheVar, phe pheVar, krd krdVar, byte b) {
        super(context, i, i2, z, jheVar, oheVar, pheVar, krdVar);
        this.q3 = b;
    }

    public y94(e eVar, jhe jheVar, ohe oheVar, phe pheVar) {
        super(eVar, jheVar, oheVar, pheVar);
        this.q3 = (byte) 0;
    }
}
