package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class zz8 implements aqc {
    public final g09 a;

    public zz8(g09 g09Var) {
        this.a = g09Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        g09 g09Var = this.a;
        int i2 = g09Var.p1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            g09Var.p1 = i;
        }
        zg7 zg7Var = g09Var.T0;
        if (zg7Var != null) {
            f09 f09Var = g09Var.E0;
            if (f09Var != null) {
                i3 = f09Var.j();
            }
            zg7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        sr5 sr5Var;
        g09 g09Var = this.a;
        g09Var.B(f, i);
        if (i2 == 0) {
            int k = g09Var.E0.k(i);
            if (g09Var.j1) {
                k--;
            }
            g09Var.getCurrentItemView();
            int childCount = g09Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = g09Var.getChildAt(i3);
                if (childAt instanceof gf0) {
                    f09 f09Var = g09Var.E0;
                    int k2 = f09Var.k(f09Var.d.indexOf(childAt));
                    if (g09Var.j1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((gf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < g09Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            sr5 sr5Var2 = (sr5) g09Var.X0.get(k2);
                            if (sr5Var2 != null) {
                                df4 H = df4.H(g09Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = sr5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    df4.K.b(new h24(H, tL_fileLocationToBeDeprecated, (byte) 19));
                                }
                            }
                        } else if (z) {
                            ym m = imageReceiver.m();
                            if (m != null && (sr5Var = (sr5) g09Var.X0.get(k2)) != null) {
                                m.y(sr5Var.j, false, true);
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
