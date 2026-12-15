package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class xg1 extends rl8 {
    public final ih1 a;

    public xg1(ih1 ih1Var) {
        this.a = ih1Var;
    }

    @Override
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        lm1 lm1Var;
        ab7 messageObject;
        yd2 yd2Var;
        ab7 messageObject2;
        ih1 ih1Var = this.a;
        int childCount = ih1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = ih1Var.w.getChildAt(i2);
            if (childAt instanceof yd2) {
                if (ab7Var != null && (messageObject2 = (yd2Var = (yd2) childAt).getMessageObject()) != null && messageObject2.f1() == ab7Var.f1()) {
                    imageReceiver = yd2Var.getPhotoImage();
                }
            } else if ((childAt instanceof lm1) && (messageObject = (lm1Var = (lm1) childAt).getMessageObject()) != null) {
                if (ab7Var != null) {
                    if (messageObject.f1() == ab7Var.f1()) {
                        imageReceiver = lm1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = lm1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                yl8 yl8Var = new yl8();
                yl8Var.b = iArr[0];
                yl8Var.c = iArr[1];
                yl8Var.d = ih1Var.w;
                yl8Var.a = imageReceiver;
                yl8Var.e = imageReceiver.p();
                yl8Var.h = imageReceiver.z();
                yl8Var.l = true;
                return yl8Var;
            }
            i2++;
        }
    }
}
