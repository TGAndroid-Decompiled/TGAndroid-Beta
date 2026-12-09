package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class wj4 extends xk8 {
    public final kk4 a;

    public wj4(kk4 kk4Var) {
        this.a = kk4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return kh6.s(((pa7) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        pa7 pa7Var2;
        lf0 lf0Var;
        if (pa7Var != null) {
            cv cvVar = this.a.b;
            int childCount = cvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = cvVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof pra) {
                    pra praVar = (pra) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= praVar.e) {
                            pa7Var2 = null;
                        } else {
                            pa7Var2 = praVar.b[i4];
                        }
                        if (pa7Var2 == null) {
                            break;
                        }
                        if (pa7Var2.f1() == pa7Var.f1()) {
                            if (i4 >= praVar.e) {
                                lf0Var = null;
                            } else {
                                lf0Var = praVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                            lf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof dna) {
                    dna dnaVar = (dna) childAt;
                    if (dnaVar.getMessage().f1() == pa7Var.f1()) {
                        lf0 imageView = dnaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof cz2) {
                        cz2 cz2Var = (cz2) childAt;
                        pa7 pa7Var3 = (pa7) cz2Var.getParentObject();
                        if (pa7Var3 != null && pa7Var3.f1() == pa7Var.f1()) {
                            photoImage = cz2Var.getPhotoImage();
                            cz2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    el8 el8Var = new el8();
                    el8Var.b = iArr[0];
                    el8Var.c = iArr[1];
                    el8Var.d = cvVar;
                    cvVar.getLocationInWindow(iArr);
                    el8Var.n = -iArr[1];
                    el8Var.a = photoImage;
                    el8Var.o = false;
                    el8Var.h = photoImage.z();
                    el8Var.e = el8Var.a.p();
                    el8Var.d.getLocationInWindow(iArr);
                    el8Var.j = 0;
                    if (PhotoViewer.P0(pa7Var) && (pinnedHeader = cvVar.getPinnedHeader()) != null) {
                        if (childAt instanceof dna) {
                            i2 = bm.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - el8Var.c;
                        if (i5 > childAt.getHeight()) {
                            cvVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return el8Var;
                        }
                        int height = el8Var.c - cvVar.getHeight();
                        if (childAt instanceof dna) {
                            height -= bm.M(8.0f);
                        }
                        if (height >= 0) {
                            cvVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return el8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        kk4 kk4Var = this.a;
        if (!kk4Var.O) {
            kk4Var.h(kk4Var.F, kk4Var.G, kk4Var.I, kk4Var.H, kk4Var.E, kk4Var.K, kk4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return kk4.c((pa7) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.P;
    }
}
