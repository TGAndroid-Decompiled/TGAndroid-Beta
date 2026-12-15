package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class xra extends sl8 {
    public final yra a;

    public xra(yra yraVar) {
        this.a = yraVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        yd2 yd2Var;
        bb7 messageObject;
        asa asaVar = this.a.c;
        upa upaVar = asaVar.r;
        if (upaVar != null) {
            int childCount = upaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = asaVar.r.getChildAt(i2);
                if ((childAt instanceof yd2) && bb7Var != null && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && messageObject.f1() == bb7Var.f1()) {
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
                    zl8 zl8Var = new zl8();
                    zl8Var.b = iArr[0];
                    zl8Var.c = childAt.getPaddingTop() + iArr[1];
                    zl8Var.d = asaVar.r;
                    zl8Var.m = null;
                    zl8Var.a = imageReceiver;
                    if (z) {
                        zl8Var.e = imageReceiver.p();
                    }
                    zl8Var.h = imageReceiver.z();
                    zl8Var.j = 0;
                    zl8Var.i = 0;
                    return zl8Var;
                }
            }
        }
        return null;
    }
}
