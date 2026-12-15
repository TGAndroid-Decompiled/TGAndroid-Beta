package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class wra extends rl8 {
    public final xra a;

    public wra(xra xraVar) {
        this.a = xraVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        yd2 yd2Var;
        ab7 messageObject;
        zra zraVar = this.a.c;
        tpa tpaVar = zraVar.r;
        if (tpaVar != null) {
            int childCount = tpaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = zraVar.r.getChildAt(i2);
                if ((childAt instanceof yd2) && ab7Var != null && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && messageObject.f1() == ab7Var.f1()) {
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
                    yl8 yl8Var = new yl8();
                    yl8Var.b = iArr[0];
                    yl8Var.c = childAt.getPaddingTop() + iArr[1];
                    yl8Var.d = zraVar.r;
                    yl8Var.m = null;
                    yl8Var.a = imageReceiver;
                    if (z) {
                        yl8Var.e = imageReceiver.p();
                    }
                    yl8Var.h = imageReceiver.z();
                    yl8Var.j = 0;
                    yl8Var.i = 0;
                    return yl8Var;
                }
            }
        }
        return null;
    }
}
