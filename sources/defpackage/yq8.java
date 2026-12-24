package defpackage;

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class yq8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;
    public final du8 c;

    public yq8(PhotoViewer photoViewer, du8 du8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = du8Var;
    }

    @Override
    public final void run() {
        rza rzaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        du8 du8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.l0.setImageBitmap(null);
                if (du8Var != null && !cn.S1() && (rzaVar = du8Var.m) != null) {
                    rzaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.k0.getParent() != null) {
                        ((WindowManager) photoViewer.H.getSystemService("window")).removeView(photoViewer.k0);
                        photoViewer.b1();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                photoViewer.r4 = null;
                photoViewer.i0.setLayerType(0, null);
                photoViewer.p4 = (byte) 0;
                photoViewer.I0();
                photoViewer.d1(du8Var);
                MediaController.x().D0();
                if (photoViewer.F7 && !photoViewer.G7 && (abstractList = photoViewer.j7) != null && !(abstractList instanceof j35)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof a27) {
                            ((a27) obj).g();
                        }
                    }
                    return;
                }
                return;
            default:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                photoViewer.r4 = null;
                yt8 yt8Var = photoViewer.i0;
                if (yt8Var != null) {
                    yt8Var.setLayerType(0, null);
                    photoViewer.p4 = (byte) 0;
                    photoViewer.d1(du8Var);
                    photoViewer.i0.setScaleX(1.0f);
                    photoViewer.i0.setScaleY(1.0f);
                    MediaController.x().D0();
                    if (photoViewer.F7 && !photoViewer.G7 && (abstractList2 = photoViewer.j7) != null && !(abstractList2 instanceof j35)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof a27) {
                                ((a27) obj2).g();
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
