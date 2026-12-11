package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class yu1 extends nk8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final hw1 c;

    public yu1(hw1 hw1Var, ArrayList arrayList) {
        this.c = hw1Var;
        this.a = arrayList;
    }

    @Override
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        td2 td2Var;
        ca7 messageObject;
        us9 us9Var;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        yu1 yu1Var = this;
        hw1 hw1Var = yu1Var.c;
        if (hw1Var.A0 != null && i >= 0) {
            ArrayList arrayList = yu1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = hw1Var.A0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = hw1Var.A0.getChildAt(i2);
                    boolean z3 = childAt instanceof td2;
                    int[] iArr = yu1Var.b;
                    if (z3 && (messageObject = (td2Var = (td2) childAt).getMessageObject()) != null && (us9Var = messageObject.y2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = us9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                qr9 qr9Var = (qr9) arrayList2.get(i3);
                                if (qr9Var instanceof ds9) {
                                    ds9 ds9Var = (ds9) qr9Var;
                                    pageBlock = ds9Var.t0;
                                    imageReceiver2 = ds9Var.a0;
                                } else if (qr9Var instanceof ps9) {
                                    ps9 ps9Var = (ps9) qr9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = ps9Var.t0;
                                    imageReceiver2 = ps9Var.a0;
                                    pageBlock = pageblockvideo;
                                } else if (qr9Var instanceof vr9) {
                                    ArrayList arrayList3 = ((vr9) qr9Var).a0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        kr9 kr9Var = (kr9) obj;
                                        if (kr9Var.b == pageBlock2) {
                                            Rect rect = qr9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = qr9Var.W + rect.top;
                                            imageReceiver = kr9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (qr9Var instanceof hs9) {
                                        hs9 hs9Var = (hs9) qr9Var;
                                        ArrayList arrayList4 = hs9Var.a0;
                                        int i5 = hs9Var.d0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((kr9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = qr9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = qr9Var.W + rect2.top;
                                            imageReceiver = ((kr9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = qr9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = qr9Var.W + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = qr9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = qr9Var.W + rect32.top;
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
                            iArr[c] = td2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = td2Var.getTextY() + iArr2[c2] + iArr[c2];
                        }
                    } else {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                    }
                    if (imageReceiver == null) {
                        i2++;
                        yu1Var = this;
                    } else {
                        vk8 vk8Var = new vk8();
                        vk8Var.b = iArr[c];
                        vk8Var.c = iArr[c2];
                        vk8Var.d = hw1Var.A0;
                        vk8Var.a = imageReceiver;
                        vk8Var.e = imageReceiver.p();
                        vk8Var.h = imageReceiver.z();
                        vk8Var.j = (int) ((hw1Var.R9 - hw1Var.T9) - am.M(4.0f));
                        vk8Var.i = (int) (hw1Var.u7(n9c.c) + hw1Var.w.d() + am.M(9.0f) + hw1Var.eb + hw1Var.Bd);
                        return vk8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
