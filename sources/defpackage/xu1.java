package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class xu1 extends ol8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final gw1 c;

    public xu1(gw1 gw1Var, ArrayList arrayList) {
        this.c = gw1Var;
        this.a = arrayList;
    }

    @Override
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        yd2 yd2Var;
        xa7 messageObject;
        zt9 zt9Var;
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
                    boolean z3 = childAt instanceof yd2;
                    int[] iArr = xu1Var.b;
                    if (z3 && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && (zt9Var = messageObject.y2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = zt9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                vs9 vs9Var = (vs9) arrayList2.get(i3);
                                if (vs9Var instanceof it9) {
                                    it9 it9Var = (it9) vs9Var;
                                    pageBlock = it9Var.t0;
                                    imageReceiver2 = it9Var.a0;
                                } else if (vs9Var instanceof ut9) {
                                    ut9 ut9Var = (ut9) vs9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = ut9Var.t0;
                                    imageReceiver2 = ut9Var.a0;
                                    pageBlock = pageblockvideo;
                                } else if (vs9Var instanceof at9) {
                                    ArrayList arrayList3 = ((at9) vs9Var).a0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        ps9 ps9Var = (ps9) obj;
                                        if (ps9Var.b == pageBlock2) {
                                            Rect rect = vs9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = vs9Var.W + rect.top;
                                            imageReceiver = ps9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (vs9Var instanceof mt9) {
                                        mt9 mt9Var = (mt9) vs9Var;
                                        ArrayList arrayList4 = mt9Var.a0;
                                        int i5 = mt9Var.d0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((ps9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = vs9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = vs9Var.W + rect2.top;
                                            imageReceiver = ((ps9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = vs9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = vs9Var.W + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = vs9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = vs9Var.W + rect32.top;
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
                            iArr[c] = yd2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = yd2Var.getTextY() + iArr2[c2] + iArr[c2];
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
                        vl8 vl8Var = new vl8();
                        vl8Var.b = iArr[c];
                        vl8Var.c = iArr[c2];
                        vl8Var.d = gw1Var.A0;
                        vl8Var.a = imageReceiver;
                        vl8Var.e = imageReceiver.p();
                        vl8Var.h = imageReceiver.z();
                        vl8Var.j = (int) ((gw1Var.R9 - gw1Var.T9) - bm.M(4.0f));
                        vl8Var.i = (int) (gw1Var.q7(gbc.c) + gw1Var.w.d() + bm.M(9.0f) + gw1Var.db + gw1Var.Ad);
                        return vl8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
