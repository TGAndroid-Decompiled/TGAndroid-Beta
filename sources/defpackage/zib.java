package defpackage;

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;
public final class zib extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final ajb a;

    public zib(ajb ajbVar) {
        this.a = ajbVar;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        gib gibVar;
        ajb ajbVar = this.a;
        bjb bjbVar = ajbVar.y0;
        if (!ajbVar.u0 || (gibVar = bjbVar.C0) == null || bjbVar.g0 != 0 || gibVar.s || bjbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = bjbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        bjbVar.U1 = scaleFactor;
        bjbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        bjbVar.C0.setZoom(bjbVar.U1);
        xbd xbdVar = bjbVar.W0;
        if (xbdVar != null) {
            xbdVar.b(false, bjbVar.U1);
        }
        bjbVar.j0(true);
        return true;
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        ajb ajbVar = this.a;
        bjb bjbVar = ajbVar.y0;
        if (bjbVar.C0 != null && bjbVar.g0 == 0 && !bjbVar.L0) {
            ajbVar.u0 = true;
            return super.onScaleBegin(scaleGestureDetector);
        }
        return false;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        ajb ajbVar = this.a;
        ajbVar.u0 = false;
        bjb bjbVar = ajbVar.y0;
        bjbVar.d(false);
        bjbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
