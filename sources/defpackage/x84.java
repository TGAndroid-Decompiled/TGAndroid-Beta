package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class x84 extends qsc {
    public final byte r3;

    public x84(Context context, int i, int i2, boolean z, rvc rvcVar, wvc wvcVar, xvc xvcVar, f6c f6cVar, int i3, int i4) {
        super(context, i, i2, z, rvcVar, wvcVar, xvcVar, f6cVar, i3, i4);
        this.r3 = (byte) 4;
    }

    @Override
    public final boolean B1(View view) {
        switch (this.r3) {
            case 4:
                if (view instanceof elc) {
                    elc elcVar = (elc) view;
                    if (elcVar.N > 0.0f || elcVar.Q.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.B1(view);
        }
    }

    @Override
    public final Integer c1(int i) {
        switch (this.r3) {
            case 0:
                zqc G = this.k3.G(i);
                if (G != null && G.d == 2) {
                    return 0;
                }
                return super.c1(i);
            default:
                return super.c1(i);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.r3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (cm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (cm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (cm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public x84(Context context, int i, int i2, boolean z, rvc rvcVar, wvc wvcVar, xvc xvcVar, f6c f6cVar, byte b) {
        super(context, i, i2, z, rvcVar, wvcVar, xvcVar, f6cVar);
        this.r3 = b;
    }

    public x84(e eVar, rvc rvcVar, wvc wvcVar, xvc xvcVar) {
        super(eVar, rvcVar, wvcVar, xvcVar);
        this.r3 = (byte) 0;
    }
}
