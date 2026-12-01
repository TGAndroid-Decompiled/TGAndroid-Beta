package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class yf1 extends hh8 {
    public final kg1 a;

    public yf1(kg1 kg1Var) {
        this.a = kg1Var;
    }

    @Override
    public final oh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        rl1 rl1Var;
        z77 messageObject;
        yc2 yc2Var;
        z77 messageObject2;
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
                if (z77Var != null && (messageObject2 = (yc2Var = (yc2) childAt).getMessageObject()) != null && messageObject2.e1() == z77Var.e1()) {
                    imageReceiver = yc2Var.getPhotoImage();
                }
            } else if ((childAt instanceof rl1) && (messageObject = (rl1Var = (rl1) childAt).getMessageObject()) != null) {
                if (z77Var != null) {
                    if (messageObject.e1() == z77Var.e1()) {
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
                oh8 oh8Var = new oh8();
                oh8Var.b = iArr[0];
                oh8Var.c = iArr[1];
                oh8Var.d = kg1Var.w;
                oh8Var.a = imageReceiver;
                oh8Var.e = imageReceiver.p();
                oh8Var.h = imageReceiver.z();
                oh8Var.l = true;
                return oh8Var;
            }
            i2++;
        }
    }
}
