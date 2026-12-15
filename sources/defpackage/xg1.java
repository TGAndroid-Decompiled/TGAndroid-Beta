package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class xg1 extends ul8 {
    public final ih1 a;

    public xg1(ih1 ih1Var) {
        this.a = ih1Var;
    }

    @Override
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        lm1 lm1Var;
        db7 messageObject;
        yd2 yd2Var;
        db7 messageObject2;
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
                if (db7Var != null && (messageObject2 = (yd2Var = (yd2) childAt).getMessageObject()) != null && messageObject2.f1() == db7Var.f1()) {
                    imageReceiver = yd2Var.getPhotoImage();
                }
            } else if ((childAt instanceof lm1) && (messageObject = (lm1Var = (lm1) childAt).getMessageObject()) != null) {
                if (db7Var != null) {
                    if (messageObject.f1() == db7Var.f1()) {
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
                bm8 bm8Var = new bm8();
                bm8Var.b = iArr[0];
                bm8Var.c = iArr[1];
                bm8Var.d = ih1Var.w;
                bm8Var.a = imageReceiver;
                bm8Var.e = imageReceiver.p();
                bm8Var.h = imageReceiver.z();
                bm8Var.l = true;
                return bm8Var;
            }
            i2++;
        }
    }
}
