package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class yo4 extends st8 {
    public final op4 a;

    public yo4(op4 op4Var) {
        this.a = op4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return qo6.s(((vh7) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        vh7 vh7Var2;
        vg0 vg0Var;
        if (vh7Var != null) {
            cw cwVar = this.a.b;
            int childCount = cwVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = cwVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof w1b) {
                    w1b w1bVar = (w1b) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= w1bVar.e) {
                            vh7Var2 = null;
                        } else {
                            vh7Var2 = w1bVar.b[i4];
                        }
                        if (vh7Var2 == null) {
                            break;
                        }
                        if (vh7Var2.i1() == vh7Var.i1()) {
                            if (i4 >= w1bVar.e) {
                                vg0Var = null;
                            } else {
                                vg0Var = w1bVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = vg0Var.getImageReceiver();
                            vg0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof rxa) {
                    rxa rxaVar = (rxa) childAt;
                    if (rxaVar.getMessage().i1() == vh7Var.i1()) {
                        vg0 imageView = rxaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof l13) {
                        l13 l13Var = (l13) childAt;
                        vh7 vh7Var3 = (vh7) l13Var.getParentObject();
                        if (vh7Var3 != null && vh7Var3.i1() == vh7Var.i1()) {
                            photoImage = l13Var.getPhotoImage();
                            l13Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    zt8 zt8Var = new zt8();
                    zt8Var.b = iArr[0];
                    zt8Var.c = iArr[1];
                    zt8Var.d = cwVar;
                    cwVar.getLocationInWindow(iArr);
                    zt8Var.n = -iArr[1];
                    zt8Var.a = photoImage;
                    zt8Var.o = false;
                    zt8Var.h = photoImage.y();
                    zt8Var.e = zt8Var.a.o();
                    zt8Var.d.getLocationInWindow(iArr);
                    zt8Var.j = 0;
                    if (PhotoViewer.Q0(vh7Var) && (pinnedHeader = cwVar.getPinnedHeader()) != null) {
                        if (childAt instanceof rxa) {
                            i2 = an.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - zt8Var.c;
                        if (i5 > childAt.getHeight()) {
                            cwVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return zt8Var;
                        }
                        int height = zt8Var.c - cwVar.getHeight();
                        if (childAt instanceof rxa) {
                            height -= an.M(8.0f);
                        }
                        if (height >= 0) {
                            cwVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return zt8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        op4 op4Var = this.a;
        if (!op4Var.R) {
            op4Var.h(op4Var.I, op4Var.J, op4Var.L, op4Var.K, op4Var.H, op4Var.N, op4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return op4.c((vh7) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.S;
    }
}
