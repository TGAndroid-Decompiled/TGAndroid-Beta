package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class zr7 extends nk8 {
    public ImageReceiver a;
    public final int b;
    public final ca7 c;
    public final ms7 d;

    public zr7(ms7 ms7Var, int i, ca7 ca7Var) {
        this.d = ms7Var;
        this.b = i;
        this.c = ca7Var;
    }

    @Override
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        this.a = null;
    }

    @Override
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        lf0 lf0Var;
        if (ca7Var != null) {
            ms7 ms7Var = this.d;
            is7[] is7VarArr = ms7Var.b;
            int length = is7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                hs7 hs7Var = is7VarArr[i2].g;
                if (hs7Var != null && hs7Var.H) {
                    for (int i3 = 0; i3 < hs7Var.getChildCount(); i3++) {
                        View childAt = hs7Var.getChildAt(i3);
                        if (childAt instanceof oc4) {
                            oc4 oc4Var = (oc4) childAt;
                            ArrayList<ca7> media = oc4Var.getMedia();
                            for (int i4 = 0; i4 < media.size(); i4++) {
                                ca7 ca7Var2 = media.get(i4);
                                if (ca7Var2.f1() == ca7Var.f1() && ca7.B0(ca7Var2.k) == ca7.B0(ca7Var.k)) {
                                    ArrayList arrayList = oc4Var.M;
                                    if (i4 >= 0 && i4 < arrayList.size()) {
                                        lf0Var = (lf0) arrayList.get(i4);
                                    } else {
                                        lf0Var = null;
                                    }
                                    if (lf0Var != null && lf0Var.isAttachedToWindow() && lf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        lf0Var.getLocationInWindow(iArr);
                                        vk8 vk8Var = new vk8();
                                        vk8Var.b = iArr[0];
                                        vk8Var.c = iArr[1];
                                        vk8Var.d = hs7Var;
                                        hs7Var.getLocationInWindow(iArr);
                                        vk8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                                        vk8Var.a = imageReceiver;
                                        vk8Var.e = imageReceiver.p();
                                        vk8Var.h = vk8Var.a.z();
                                        vk8Var.f = ca7.B0(ca7Var.k);
                                        vk8Var.j = ms7Var.N0();
                                        this.a = vk8Var.a;
                                        return vk8Var;
                                    }
                                }
                            }
                            continue;
                        }
                    }
                    continue;
                }
                i2++;
            }
        }
        return null;
    }

    @Override
    public final void Y(hw1 hw1Var) {
        this.d.G1(hw1Var, this.b, this.c);
    }
}
