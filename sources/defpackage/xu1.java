package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class xu1 extends ul8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final gw1 c;

    public xu1(gw1 gw1Var, ArrayList arrayList) {
        this.c = gw1Var;
        this.a = arrayList;
    }

    @Override
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        yd2 yd2Var;
        db7 messageObject;
        gu9 gu9Var;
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
                    if (z3 && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && (gu9Var = messageObject.y2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = gu9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                bt9 bt9Var = (bt9) arrayList2.get(i3);
                                if (bt9Var instanceof ot9) {
                                    ot9 ot9Var = (ot9) bt9Var;
                                    pageBlock = ot9Var.t0;
                                    imageReceiver2 = ot9Var.a0;
                                } else if (bt9Var instanceof au9) {
                                    au9 au9Var = (au9) bt9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = au9Var.t0;
                                    imageReceiver2 = au9Var.a0;
                                    pageBlock = pageblockvideo;
                                } else if (bt9Var instanceof gt9) {
                                    ArrayList arrayList3 = ((gt9) bt9Var).a0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        vs9 vs9Var = (vs9) obj;
                                        if (vs9Var.b == pageBlock2) {
                                            Rect rect = bt9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = bt9Var.W + rect.top;
                                            imageReceiver = vs9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (bt9Var instanceof st9) {
                                        st9 st9Var = (st9) bt9Var;
                                        ArrayList arrayList4 = st9Var.a0;
                                        int i5 = st9Var.d0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((vs9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = bt9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = bt9Var.W + rect2.top;
                                            imageReceiver = ((vs9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = bt9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = bt9Var.W + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = bt9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = bt9Var.W + rect32.top;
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
                        bm8 bm8Var = new bm8();
                        bm8Var.b = iArr[c];
                        bm8Var.c = iArr[c2];
                        bm8Var.d = gw1Var.A0;
                        bm8Var.a = imageReceiver;
                        bm8Var.e = imageReceiver.p();
                        bm8Var.h = imageReceiver.z();
                        bm8Var.j = (int) ((gw1Var.R9 - gw1Var.T9) - bm.M(4.0f));
                        bm8Var.i = (int) (gw1Var.q7(rbc.c) + gw1Var.w.d() + bm.M(9.0f) + gw1Var.db + gw1Var.Ad);
                        return bm8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
