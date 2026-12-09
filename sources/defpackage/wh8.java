package defpackage;

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class wh8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;
    public final el8 c;

    public wh8(PhotoViewer photoViewer, el8 el8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = el8Var;
    }

    @Override
    public final void run() {
        xoa xoaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        el8 el8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.i0.setImageBitmap(null);
                if (el8Var != null && !bm.R1() && (xoaVar = el8Var.m) != null) {
                    xoaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.h0.getParent() != null) {
                        ((WindowManager) photoViewer.E.getSystemService("window")).removeView(photoViewer.h0);
                        photoViewer.a1();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                photoViewer.o4 = null;
                photoViewer.f0.setLayerType(0, null);
                photoViewer.m4 = (byte) 0;
                photoViewer.H0();
                photoViewer.c1(el8Var);
                MediaController.z().J0();
                if (photoViewer.C7 && !photoViewer.D7 && (abstractList = photoViewer.g7) != null && !(abstractList instanceof nx4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof hu6) {
                            ((hu6) obj).g();
                        }
                    }
                    return;
                }
                return;
            default:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                photoViewer.o4 = null;
                zk8 zk8Var = photoViewer.f0;
                if (zk8Var != null) {
                    zk8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.c1(el8Var);
                    photoViewer.f0.setScaleX(1.0f);
                    photoViewer.f0.setScaleY(1.0f);
                    MediaController.z().J0();
                    if (photoViewer.C7 && !photoViewer.D7 && (abstractList2 = photoViewer.g7) != null && !(abstractList2 instanceof nx4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof hu6) {
                                ((hu6) obj2).g();
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
