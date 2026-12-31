package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class wi4 extends ei8 {
    public final hj4 a;

    public wi4(hj4 hj4Var) {
        this.a = hj4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return rf6.s(((z77) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        z77 z77Var2;
        wf0 wf0Var;
        if (z77Var != null) {
            pv pvVar = this.a.b;
            int childCount = pvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = pvVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof xla) {
                    xla xlaVar = (xla) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= xlaVar.e) {
                            z77Var2 = null;
                        } else {
                            z77Var2 = xlaVar.b[i4];
                        }
                        if (z77Var2 == null) {
                            break;
                        }
                        if (z77Var2.j1() == z77Var.j1()) {
                            if (i4 >= xlaVar.e) {
                                wf0Var = null;
                            } else {
                                wf0Var = xlaVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = wf0Var.getImageReceiver();
                            wf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof qia) {
                    qia qiaVar = (qia) childAt;
                    if (qiaVar.getMessage().j1() == z77Var.j1()) {
                        wf0 imageView = qiaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof dx2) {
                        dx2 dx2Var = (dx2) childAt;
                        z77 z77Var3 = (z77) dx2Var.getParentObject();
                        if (z77Var3 != null && z77Var3.j1() == z77Var.j1()) {
                            photoImage = dx2Var.getPhotoImage();
                            dx2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    li8 li8Var = new li8();
                    li8Var.b = iArr[0];
                    li8Var.c = iArr[1];
                    li8Var.d = pvVar;
                    pvVar.getLocationInWindow(iArr);
                    li8Var.n = -iArr[1];
                    li8Var.a = photoImage;
                    li8Var.o = false;
                    li8Var.h = photoImage.y();
                    li8Var.e = li8Var.a.o();
                    li8Var.d.getLocationInWindow(iArr);
                    li8Var.j = 0;
                    if (PhotoViewer.P0(z77Var) && (pinnedHeader = pvVar.getPinnedHeader()) != null) {
                        if (childAt instanceof qia) {
                            i2 = pm.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - li8Var.c;
                        if (i5 > childAt.getHeight()) {
                            pvVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return li8Var;
                        }
                        int height = li8Var.c - pvVar.getHeight();
                        if (childAt instanceof qia) {
                            height -= pm.M(8.0f);
                        }
                        if (height >= 0) {
                            pvVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return li8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        hj4 hj4Var = this.a;
        if (!hj4Var.R) {
            hj4Var.h(hj4Var.I, hj4Var.J, hj4Var.L, hj4Var.K, hj4Var.H, hj4Var.N, hj4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return hj4.c((z77) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.S;
    }
}
