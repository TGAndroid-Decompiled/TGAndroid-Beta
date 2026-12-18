package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class x89 implements x2d {
    public final f99 a;

    public x89(f99 f99Var) {
        this.a = f99Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        f99 f99Var = this.a;
        int i2 = f99Var.s1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            f99Var.s1 = i;
        }
        no7 no7Var = f99Var.W0;
        if (no7Var != null) {
            e99 e99Var = f99Var.H0;
            if (e99Var != null) {
                i3 = e99Var.j();
            }
            no7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        qy5 qy5Var;
        f99 f99Var = this.a;
        f99Var.B(f, i);
        if (i2 == 0) {
            int k = f99Var.H0.k(i);
            if (f99Var.m1) {
                k--;
            }
            f99Var.getCurrentItemView();
            int childCount = f99Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = f99Var.getChildAt(i3);
                if (childAt instanceof xf0) {
                    e99 e99Var = f99Var.H0;
                    int k2 = e99Var.k(e99Var.d.indexOf(childAt));
                    if (f99Var.m1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((xf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.x0;
                    if (k2 >= 0 && k2 < f99Var.a1.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.x0 = true;
                                imageReceiver.v0(false);
                            }
                            qy5 qy5Var2 = (qy5) f99Var.a1.get(k2);
                            if (qy5Var2 != null) {
                                kj4 H = kj4.H(f99Var.P0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = qy5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    kj4.N.b(new s34(H, tL_fileLocationToBeDeprecated, (byte) 21));
                                }
                            }
                        } else if (z) {
                            gn l = imageReceiver.l();
                            if (l != null && (qy5Var = (qy5) f99Var.a1.get(k2)) != null) {
                                l.y(qy5Var.j, false, true);
                            }
                            imageReceiver.x0 = false;
                            imageReceiver.w0();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void c(int i) {
    }
}
