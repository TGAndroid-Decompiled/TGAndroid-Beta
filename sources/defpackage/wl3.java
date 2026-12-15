package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class wl3 {
    public final nm3 a;

    public wl3(nm3 nm3Var) {
        this.a = nm3Var;
    }

    public final long a() {
        nm3 nm3Var = this.a;
        fl3 fl3Var = nm3Var.H3;
        if (fl3Var != null && (fl3Var.getFragment() instanceof s9c)) {
            return -((s9c) nm3Var.H3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        nm3 nm3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nm3Var.getParentActivity());
        z5a z5aVar = nm3Var.D0.e0;
        boolean z = z5aVar.O;
        de deVar = alertDialog$Builder.a;
        if (z && z5aVar.O()) {
            deVar.S = fi6.M0(2131752018, null);
            z5a z5aVar2 = nm3Var.D0.e0;
            if (z5aVar2.O) {
                arrayList = z5aVar2.w0;
            } else {
                arrayList = z5aVar2.v0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            deVar.U = fi6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(fi6.M0(2131752060, null), new vd(this) {
                public final wl3 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i2) {
                    byte b = r2;
                    wl3 wl3Var = this.b;
                    switch (b) {
                        case 0:
                            wl3Var.a.D0.e0.E();
                            return;
                        default:
                            nm3 nm3Var2 = wl3Var.a;
                            boolean O = nm3Var2.D0.e0.O();
                            ul3 ul3Var = nm3Var2.D0;
                            if (O) {
                                ul3Var.e0.E();
                                return;
                            }
                            z5a z5aVar3 = ul3Var.e0;
                            z5aVar3.k0.c();
                            z5aVar3.K.clear();
                            z5aVar3.f();
                            return;
                    }
                }
            });
        } else {
            deVar.S = fi6.M0(2131752015, null);
            deVar.U = fi6.M0(2131752020, null);
            alertDialog$Builder.j(fi6.M0(2131752058, null), new vd(this) {
                public final wl3 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i2) {
                    byte b = r2;
                    wl3 wl3Var = this.b;
                    switch (b) {
                        case 0:
                            wl3Var.a.D0.e0.E();
                            return;
                        default:
                            nm3 nm3Var2 = wl3Var.a;
                            boolean O = nm3Var2.D0.e0.O();
                            ul3 ul3Var = nm3Var2.D0;
                            if (O) {
                                ul3Var.e0.E();
                                return;
                            }
                            z5a z5aVar3 = ul3Var.e0;
                            z5aVar3.k0.c();
                            z5aVar3.K.clear();
                            z5aVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        nm3Var.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            xyb.X(textView, vxb.k7, nm3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        ul3 ul3Var = this.a.D0;
        if (ul3Var != null) {
            ef9 ef9Var = ul3Var.g0;
            int i2 = ul3Var.U0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            ef9Var.b(i);
            ul3Var.U0 = ul3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        nm3 nm3Var = this.a;
        if (nm3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (nm3Var.l2 && nm3Var.m2) {
            ul3 ul3Var = nm3Var.D0;
            if (ul3Var.c0 != null) {
                if (!z && ul3Var.e0.b() == 0) {
                    nm3Var.D0.c0.e(false, z2);
                } else {
                    nm3Var.D0.c0.e(true, z2);
                }
            }
        }
        if (z && nm3Var.D0.e0.b() == 0) {
            ul3 ul3Var2 = nm3Var.D0;
            ul3Var2.g0.a();
            ul3Var2.b0.invalidate();
            ul3Var2.U0 = 0;
        }
    }
}
