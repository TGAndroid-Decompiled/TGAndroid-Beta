package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class xu1 extends qj8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final gw1 c;

    public xu1(gw1 gw1Var, ArrayList arrayList) {
        this.c = gw1Var;
        this.a = arrayList;
    }

    @Override
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        qd2 qd2Var;
        k97 messageObject;
        gs9 gs9Var;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        xu1 xu1Var = this;
        gw1 gw1Var = xu1Var.c;
        if (gw1Var.A0 != null && i >= 0) {
            ArrayList arrayList = xu1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = gw1Var.A0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = gw1Var.A0.getChildAt(i2);
                    boolean z3 = childAt instanceof qd2;
                    int[] iArr = xu1Var.b;
                    if (z3 && (messageObject = (qd2Var = (qd2) childAt).getMessageObject()) != null && (gs9Var = messageObject.y2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = gs9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                cr9 cr9Var = (cr9) arrayList2.get(i3);
                                if (cr9Var instanceof pr9) {
                                    pr9 pr9Var = (pr9) cr9Var;
                                    pageBlock = pr9Var.t0;
                                    imageReceiver2 = pr9Var.a0;
                                } else if (cr9Var instanceof bs9) {
                                    bs9 bs9Var = (bs9) cr9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = bs9Var.t0;
                                    imageReceiver2 = bs9Var.a0;
                                    pageBlock = pageblockvideo;
                                } else if (cr9Var instanceof hr9) {
                                    ArrayList arrayList3 = ((hr9) cr9Var).a0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        wq9 wq9Var = (wq9) obj;
                                        if (wq9Var.b == pageBlock2) {
                                            Rect rect = cr9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = cr9Var.W + rect.top;
                                            imageReceiver = wq9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (cr9Var instanceof tr9) {
                                        tr9 tr9Var = (tr9) cr9Var;
                                        ArrayList arrayList4 = tr9Var.a0;
                                        int i5 = tr9Var.d0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((wq9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = cr9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = cr9Var.W + rect2.top;
                                            imageReceiver = ((wq9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = cr9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = cr9Var.W + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = cr9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = cr9Var.W + rect32.top;
                                    imageReceiver = imageReceiver2;
                                    break;
                                }
                                continue;
                                i3++;
                            } else {
                                c = 0;
                                c2 = 1;
                                imageReceiver = null;
                                break;
                            }
                        }
                        if (imageReceiver != null) {
                            childAt.getLocationInWindow(iArr);
                            iArr[c] = qd2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = qd2Var.getTextY() + iArr2[c2] + iArr[c2];
                        }
                    } else {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                    }
                    if (imageReceiver == null) {
                        i2++;
                        xu1Var = this;
                    } else {
                        xj8 xj8Var = new xj8();
                        xj8Var.b = iArr[c];
                        xj8Var.c = iArr[c2];
                        xj8Var.d = gw1Var.A0;
                        xj8Var.a = imageReceiver;
                        xj8Var.e = imageReceiver.p();
                        xj8Var.h = imageReceiver.z();
                        xj8Var.j = (int) ((gw1Var.R9 - gw1Var.T9) - ul.M(4.0f));
                        xj8Var.i = (int) (gw1Var.t7(z8c.c) + gw1Var.w.d() + ul.M(9.0f) + gw1Var.ab + gw1Var.xd);
                        return xj8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
