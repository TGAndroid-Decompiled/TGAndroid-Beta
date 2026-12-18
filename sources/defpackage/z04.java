package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.OrientationEventListener;
import org.telegram.ui.PhotoViewer;
public final class z04 extends OrientationEventListener {
    public final byte a;
    public final Object b;

    public z04(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onOrientationChanged(int i) {
        Activity activity;
        nr8 nr8Var;
        Activity activity2;
        byte b;
        byte b2 = this.a;
        Object obj = this.b;
        switch (b2) {
            case 0:
                f14 f14Var = (f14) obj;
                vjd vjdVar = f14Var.l1;
                if (f14Var.y1 != null && vjdVar.getVisibility() == 0 && (activity = f14Var.r1) != null && vjdVar.a0 && f14Var.F1) {
                    if (i >= 240 && i <= 300) {
                        f14Var.G1 = true;
                        return;
                    } else if (f14Var.G1 && i > 0) {
                        if (i >= 330 || i <= 30) {
                            activity.setRequestedOrientation(f14Var.E1);
                            f14Var.F1 = false;
                            f14Var.G1 = false;
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                if (photoViewer.Z3 != null && (nr8Var = photoViewer.C2) != null && nr8Var.getVisibility() == 0 && (activity2 = photoViewer.H) != null && (b = photoViewer.b4) != 0) {
                    if (b == 1) {
                        if (i >= 240 && i <= 300) {
                            photoViewer.c4 = true;
                            return;
                        } else if (photoViewer.c4 && i > 0) {
                            if (i >= 330 || i <= 30) {
                                activity2.setRequestedOrientation(photoViewer.a4);
                                photoViewer.b4 = (byte) 0;
                                photoViewer.c4 = false;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    } else if (i > 0 && (i >= 330 || i <= 30)) {
                        photoViewer.c4 = true;
                        return;
                    } else if (photoViewer.c4 && i >= 240 && i <= 300) {
                        activity2.setRequestedOrientation(photoViewer.a4);
                        photoViewer.b4 = (byte) 0;
                        photoViewer.c4 = false;
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
