package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class zra extends ul8 {
    public final asa a;

    public zra(asa asaVar) {
        this.a = asaVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        yd2 yd2Var;
        db7 messageObject;
        csa csaVar = this.a.c;
        wpa wpaVar = csaVar.r;
        if (wpaVar != null) {
            int childCount = wpaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = csaVar.r.getChildAt(i2);
                if ((childAt instanceof yd2) && db7Var != null && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && messageObject.f1() == db7Var.f1()) {
                    ArrayList arrayList = messageObject.s0;
                    if (arrayList != null && i >= 0 && i < arrayList.size()) {
                        imageReceiver = yd2Var.U1(((Integer) messageObject.s0.get(i)).intValue());
                    } else {
                        imageReceiver = yd2Var.U1(i);
                    }
                } else {
                    imageReceiver = null;
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    bm8 bm8Var = new bm8();
                    bm8Var.b = iArr[0];
                    bm8Var.c = childAt.getPaddingTop() + iArr[1];
                    bm8Var.d = csaVar.r;
                    bm8Var.m = null;
                    bm8Var.a = imageReceiver;
                    if (z) {
                        bm8Var.e = imageReceiver.p();
                    }
                    bm8Var.h = imageReceiver.z();
                    bm8Var.j = 0;
                    bm8Var.i = 0;
                    return bm8Var;
                }
            }
        }
        return null;
    }
}
