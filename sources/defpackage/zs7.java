package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class zs7 extends rl8 {
    public ImageReceiver a;
    public final int b;
    public final ab7 c;
    public final mt7 d;

    public zs7(mt7 mt7Var, int i, ab7 ab7Var) {
        this.d = mt7Var;
        this.b = i;
        this.c = ab7Var;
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
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mf0 mf0Var;
        if (ab7Var != null) {
            mt7 mt7Var = this.d;
            it7[] it7VarArr = mt7Var.b;
            int length = it7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                ht7 ht7Var = it7VarArr[i2].g;
                if (ht7Var != null && ht7Var.H) {
                    for (int i3 = 0; i3 < ht7Var.getChildCount(); i3++) {
                        View childAt = ht7Var.getChildAt(i3);
                        if (childAt instanceof ed4) {
                            ed4 ed4Var = (ed4) childAt;
                            ArrayList<ab7> media = ed4Var.getMedia();
                            for (int i4 = 0; i4 < media.size(); i4++) {
                                ab7 ab7Var2 = media.get(i4);
                                if (ab7Var2.f1() == ab7Var.f1() && ab7.B0(ab7Var2.k) == ab7.B0(ab7Var.k)) {
                                    ArrayList arrayList = ed4Var.M;
                                    if (i4 >= 0 && i4 < arrayList.size()) {
                                        mf0Var = (mf0) arrayList.get(i4);
                                    } else {
                                        mf0Var = null;
                                    }
                                    if (mf0Var != null && mf0Var.isAttachedToWindow() && mf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        mf0Var.getLocationInWindow(iArr);
                                        yl8 yl8Var = new yl8();
                                        yl8Var.b = iArr[0];
                                        yl8Var.c = iArr[1];
                                        yl8Var.d = ht7Var;
                                        ht7Var.getLocationInWindow(iArr);
                                        yl8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                                        yl8Var.a = imageReceiver;
                                        yl8Var.e = imageReceiver.p();
                                        yl8Var.h = yl8Var.a.z();
                                        yl8Var.f = ab7.B0(ab7Var.k);
                                        yl8Var.j = mt7Var.N0();
                                        this.a = yl8Var.a;
                                        return yl8Var;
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
    public final void Y(gw1 gw1Var) {
        this.d.F1(gw1Var, this.b, this.c);
    }
}
