package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xl3 {
    public final om3 a;

    public xl3(om3 om3Var) {
        this.a = om3Var;
    }

    public final long a() {
        om3 om3Var = this.a;
        gl3 gl3Var = om3Var.H3;
        if (gl3Var != null && (gl3Var.getFragment() instanceof z9c)) {
            return -((z9c) om3Var.H3.getFragment()).a;
        }
        return 0L;
    }

    public final void b() {
        ArrayList arrayList;
        int i;
        om3 om3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(om3Var.getParentActivity());
        c6a c6aVar = om3Var.D0.e0;
        boolean z = c6aVar.O;
        de deVar = alertDialog$Builder.a;
        if (z && c6aVar.O()) {
            deVar.S = hi6.M0(2131752018, null);
            c6a c6aVar2 = om3Var.D0.e0;
            if (c6aVar2.O) {
                arrayList = c6aVar2.w0;
            } else {
                arrayList = c6aVar2.v0;
            }
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            deVar.U = hi6.G(i, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(hi6.M0(2131752060, null), new vd(this) {
                public final xl3 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i2) {
                    byte b = r2;
                    xl3 xl3Var = this.b;
                    switch (b) {
                        case 0:
                            xl3Var.a.D0.e0.E();
                            return;
                        default:
                            om3 om3Var2 = xl3Var.a;
                            boolean O = om3Var2.D0.e0.O();
                            vl3 vl3Var = om3Var2.D0;
                            if (O) {
                                vl3Var.e0.E();
                                return;
                            }
                            c6a c6aVar3 = vl3Var.e0;
                            c6aVar3.k0.c();
                            c6aVar3.K.clear();
                            c6aVar3.f();
                            return;
                    }
                }
            });
        } else {
            deVar.S = hi6.M0(2131752015, null);
            deVar.U = hi6.M0(2131752020, null);
            alertDialog$Builder.j(hi6.M0(2131752058, null), new vd(this) {
                public final xl3 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i2) {
                    byte b = r2;
                    xl3 xl3Var = this.b;
                    switch (b) {
                        case 0:
                            xl3Var.a.D0.e0.E();
                            return;
                        default:
                            om3 om3Var2 = xl3Var.a;
                            boolean O = om3Var2.D0.e0.O();
                            vl3 vl3Var = om3Var2.D0;
                            if (O) {
                                vl3Var.e0.E();
                                return;
                            }
                            c6a c6aVar3 = vl3Var.e0;
                            c6aVar3.k0.c();
                            c6aVar3.K.clear();
                            c6aVar3.f();
                            return;
                    }
                }
            });
        }
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        om3Var.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            ezb.X(textView, cyb.k7, om3Var.getResourceProvider());
        }
    }

    public final void c() {
        int i;
        vl3 vl3Var = this.a.D0;
        if (vl3Var != null) {
            hf9 hf9Var = vl3Var.g0;
            int i2 = vl3Var.U0;
            if (i2 > 0) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            hf9Var.b(i);
            vl3Var.U0 = vl3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        om3 om3Var = this.a;
        if (om3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (om3Var.l2 && om3Var.m2) {
            vl3 vl3Var = om3Var.D0;
            if (vl3Var.c0 != null) {
                if (!z && vl3Var.e0.b() == 0) {
                    om3Var.D0.c0.e(false, z2);
                } else {
                    om3Var.D0.c0.e(true, z2);
                }
            }
        }
        if (z && om3Var.D0.e0.b() == 0) {
            vl3 vl3Var2 = om3Var.D0;
            vl3Var2.g0.a();
            vl3Var2.b0.invalidate();
            vl3Var2.U0 = 0;
        }
    }
}
