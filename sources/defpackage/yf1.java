package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class yf1 extends kh8 {
    public final kg1 a;

    public yf1(kg1 kg1Var) {
        this.a = kg1Var;
    }

    @Override
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        rl1 rl1Var;
        a87 messageObject;
        yc2 yc2Var;
        a87 messageObject2;
        kg1 kg1Var = this.a;
        int childCount = kg1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = kg1Var.w.getChildAt(i2);
            if (childAt instanceof yc2) {
                if (a87Var != null && (messageObject2 = (yc2Var = (yc2) childAt).getMessageObject()) != null && messageObject2.e1() == a87Var.e1()) {
                    imageReceiver = yc2Var.getPhotoImage();
                }
            } else if ((childAt instanceof rl1) && (messageObject = (rl1Var = (rl1) childAt).getMessageObject()) != null) {
                if (a87Var != null) {
                    if (messageObject.e1() == a87Var.e1()) {
                        imageReceiver = rl1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = rl1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                rh8 rh8Var = new rh8();
                rh8Var.b = iArr[0];
                rh8Var.c = iArr[1];
                rh8Var.d = kg1Var.w;
                rh8Var.a = imageReceiver;
                rh8Var.e = imageReceiver.p();
                rh8Var.h = imageReceiver.z();
                rh8Var.l = true;
                return rh8Var;
            }
            i2++;
        }
    }
}
