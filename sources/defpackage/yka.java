package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class yka extends ye8 {
    public final zka a;

    public yka(zka zkaVar) {
        this.a = zkaVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        ec2 ec2Var;
        y57 messageObject;
        bla blaVar = this.a.c;
        xia xiaVar = blaVar.r;
        if (xiaVar != null) {
            int childCount = xiaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = blaVar.r.getChildAt(i2);
                if ((childAt instanceof ec2) && y57Var != null && (messageObject = (ec2Var = (ec2) childAt).getMessageObject()) != null && messageObject.e1() == y57Var.e1()) {
                    ArrayList arrayList = messageObject.s0;
                    if (arrayList != null && i >= 0 && i < arrayList.size()) {
                        imageReceiver = ec2Var.V1(((Integer) messageObject.s0.get(i)).intValue());
                    } else {
                        imageReceiver = ec2Var.V1(i);
                    }
                } else {
                    imageReceiver = null;
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    ff8 ff8Var = new ff8();
                    ff8Var.b = iArr[0];
                    ff8Var.c = childAt.getPaddingTop() + iArr[1];
                    ff8Var.d = blaVar.r;
                    ff8Var.m = null;
                    ff8Var.a = imageReceiver;
                    if (z) {
                        ff8Var.e = imageReceiver.p();
                    }
                    ff8Var.h = imageReceiver.z();
                    ff8Var.j = 0;
                    ff8Var.i = 0;
                    return ff8Var;
                }
            }
        }
        return null;
    }
}
