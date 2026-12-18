package defpackage;

import android.view.ScaleGestureDetector;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class z58 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final byte a;
    public final View b;

    public z58(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        wsb wsbVar;
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                b68 b68Var = (b68) view;
                b68Var.g(b68Var.f + ((float) (Math.log(scaleGestureDetector.getScaleFactor()) / 0.6931471805599453d)), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            default:
                ptb ptbVar = (ptb) view;
                qtb qtbVar = ptbVar.i0;
                if (!ptbVar.e0 || (wsbVar = qtbVar.F0) == null || qtbVar.j0 != 0 || wsbVar.s || qtbVar.E0.getFilledProgress() >= 1.0f) {
                    return false;
                }
                float scaleFactor = qtbVar.X1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
                qtbVar.X1 = scaleFactor;
                qtbVar.X1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
                qtbVar.F0.setZoom(qtbVar.X1);
                fpd fpdVar = qtbVar.Z0;
                if (fpdVar != null) {
                    fpdVar.b(false, qtbVar.X1);
                }
                qtbVar.j0(true);
                return true;
        }
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 1:
                ptb ptbVar = (ptb) this.b;
                qtb qtbVar = ptbVar.i0;
                if (qtbVar.F0 != null && qtbVar.j0 == 0 && !qtbVar.O0) {
                    ptbVar.e0 = true;
                    return super.onScaleBegin(scaleGestureDetector);
                }
                return false;
            default:
                return super.onScaleBegin(scaleGestureDetector);
        }
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 1:
                ptb ptbVar = (ptb) this.b;
                ptbVar.e0 = false;
                qtb qtbVar = ptbVar.i0;
                qtbVar.d(false);
                qtbVar.c();
                super.onScaleEnd(scaleGestureDetector);
                return;
            default:
                super.onScaleEnd(scaleGestureDetector);
                return;
        }
    }
}
