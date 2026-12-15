package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class z19 implements dsc {
    public final h29 a;

    public z19(h29 h29Var) {
        this.a = h29Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        h29 h29Var = this.a;
        int i2 = h29Var.p1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            h29Var.p1 = i;
        }
        qi7 qi7Var = h29Var.T0;
        if (qi7Var != null) {
            g29 g29Var = h29Var.E0;
            if (g29Var != null) {
                i3 = g29Var.j();
            }
            qi7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        qt5 qt5Var;
        h29 h29Var = this.a;
        h29Var.B(f, i);
        if (i2 == 0) {
            int k = h29Var.E0.k(i);
            if (h29Var.j1) {
                k--;
            }
            h29Var.getCurrentItemView();
            int childCount = h29Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = h29Var.getChildAt(i3);
                if (childAt instanceof mf0) {
                    g29 g29Var = h29Var.E0;
                    int k2 = g29Var.k(g29Var.d.indexOf(childAt));
                    if (h29Var.j1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((mf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < h29Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            qt5 qt5Var2 = (qt5) h29Var.X0.get(k2);
                            if (qt5Var2 != null) {
                                uf4 H = uf4.H(h29Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = qt5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    uf4.K.b(new x24(H, tL_fileLocationToBeDeprecated, (byte) 18));
                                }
                            }
                        } else if (z) {
                            fn m = imageReceiver.m();
                            if (m != null && (qt5Var = (qt5) h29Var.X0.get(k2)) != null) {
                                m.y(qt5Var.j, false, true);
                            }
                            imageReceiver.u0 = false;
                            imageReceiver.x0();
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
