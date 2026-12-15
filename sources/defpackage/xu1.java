package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class xu1 extends sl8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final gw1 c;

    public xu1(gw1 gw1Var, ArrayList arrayList) {
        this.c = gw1Var;
        this.a = arrayList;
    }

    @Override
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        yd2 yd2Var;
        bb7 messageObject;
        du9 du9Var;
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
                    if (z3 && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && (du9Var = messageObject.y2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = du9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                zs9 zs9Var = (zs9) arrayList2.get(i3);
                                if (zs9Var instanceof mt9) {
                                    mt9 mt9Var = (mt9) zs9Var;
                                    pageBlock = mt9Var.t0;
                                    imageReceiver2 = mt9Var.a0;
                                } else if (zs9Var instanceof yt9) {
                                    yt9 yt9Var = (yt9) zs9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = yt9Var.t0;
                                    imageReceiver2 = yt9Var.a0;
                                    pageBlock = pageblockvideo;
                                } else if (zs9Var instanceof et9) {
                                    ArrayList arrayList3 = ((et9) zs9Var).a0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        ts9 ts9Var = (ts9) obj;
                                        if (ts9Var.b == pageBlock2) {
                                            Rect rect = zs9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = zs9Var.W + rect.top;
                                            imageReceiver = ts9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (zs9Var instanceof qt9) {
                                        qt9 qt9Var = (qt9) zs9Var;
                                        ArrayList arrayList4 = qt9Var.a0;
                                        int i5 = qt9Var.d0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((ts9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = zs9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = zs9Var.W + rect2.top;
                                            imageReceiver = ((ts9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = zs9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = zs9Var.W + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = zs9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = zs9Var.W + rect32.top;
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
                        zl8 zl8Var = new zl8();
                        zl8Var.b = iArr[c];
                        zl8Var.c = iArr[c2];
                        zl8Var.d = gw1Var.A0;
                        zl8Var.a = imageReceiver;
                        zl8Var.e = imageReceiver.p();
                        zl8Var.h = imageReceiver.z();
                        zl8Var.j = (int) ((gw1Var.R9 - gw1Var.T9) - bm.M(4.0f));
                        zl8Var.i = (int) (gw1Var.q7(pbc.c) + gw1Var.w.d() + bm.M(9.0f) + gw1Var.db + gw1Var.Ad);
                        return zl8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
