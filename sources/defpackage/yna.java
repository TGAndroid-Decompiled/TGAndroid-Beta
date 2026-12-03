package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class yna extends ai8 {
    public final zna a;

    public yna(zna znaVar) {
        this.a = znaVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        ld2 ld2Var;
        s87 messageObject;
        boa boaVar = this.a.c;
        xla xlaVar = boaVar.r;
        if (xlaVar != null) {
            int childCount = xlaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = boaVar.r.getChildAt(i2);
                if ((childAt instanceof ld2) && s87Var != null && (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) != null && messageObject.e1() == s87Var.e1()) {
                    ArrayList arrayList = messageObject.s0;
                    if (arrayList != null && i >= 0 && i < arrayList.size()) {
                        imageReceiver = ld2Var.V1(((Integer) messageObject.s0.get(i)).intValue());
                    } else {
                        imageReceiver = ld2Var.V1(i);
                    }
                } else {
                    imageReceiver = null;
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    hi8 hi8Var = new hi8();
                    hi8Var.b = iArr[0];
                    hi8Var.c = childAt.getPaddingTop() + iArr[1];
                    hi8Var.d = boaVar.r;
                    hi8Var.m = null;
                    hi8Var.a = imageReceiver;
                    if (z) {
                        hi8Var.e = imageReceiver.p();
                    }
                    hi8Var.h = imageReceiver.z();
                    hi8Var.j = 0;
                    hi8Var.i = 0;
                    return hi8Var;
                }
            }
        }
        return null;
    }
}
