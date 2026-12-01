package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class yo2 extends lh8 {
    public final ap2 a;

    public yo2(ap2 ap2Var) {
        this.a = ap2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().v0(true, true);
    }

    @Override
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            ap2 ap2Var = this.a;
            TLRPC.Chat M0 = ap2Var.getMessagesController().M0(Long.valueOf(ap2Var.c));
            if (M0 == null || (chatPhoto = M0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                ap2Var.x.getLocationInWindow(iArr);
                sh8 sh8Var = new sh8();
                sh8Var.b = iArr[0];
                sh8Var.c = iArr[1];
                ne0 ne0Var = ap2Var.x;
                sh8Var.d = ne0Var;
                ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                sh8Var.a = imageReceiver;
                sh8Var.f = -ap2Var.c;
                sh8Var.e = imageReceiver.p();
                sh8Var.g = -1L;
                sh8Var.h = ap2Var.x.getImageReceiver().z();
                sh8Var.k = 1.0f;
                sh8Var.p = true;
                return sh8Var;
            }
        }
        return null;
    }

    @Override
    public final void g(String str, String str2, boolean z) {
        this.a.G.p(str, str2, z);
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final int x() {
        return 1;
    }
}
