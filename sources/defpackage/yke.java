package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;
public final class yke implements do2 {
    public final ple a;

    public yke(ple pleVar) {
        this.a = pleVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        ple pleVar = this.a;
        yie yieVar = pleVar.w;
        if (z) {
            if (yieVar.r == null) {
                pleVar.finishFragment();
                i2 = ((e) pleVar).currentAccount;
                gj7.w1(i2).Q4(yieVar.b, yieVar);
                yv7.e().k(yv7.B4, yieVar.b, yieVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) pleVar).currentAccount;
            sb.append(gj7.w1(i).S2);
            sb.append("/addtheme/");
            sb.append(yieVar.r.slug);
            String sb2 = sb.toString();
            pleVar.showDialog(new rma(pleVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        qk.T(pleVar, 1, null, null);
    }

    @Override
    public final void b() {
        ple pleVar = this.a;
        if (pleVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pleVar.getParentActivity());
            String M0 = ki6.M0(2131751407, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131751408, null);
            alertDialog$Builder.j(ki6.M0(2131751521, null), new uce(this, (byte) 4));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            pleVar.showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, pleVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        ple pleVar = this.a;
        if (pleVar.b == 2) {
            pleVar.n1(i, i2, true);
            return;
        }
        Runnable runnable = pleVar.d0;
        yie yieVar = pleVar.w;
        if (i2 == -1) {
            int i3 = pleVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = pleVar.N;
                if (j != 0) {
                    yieVar.j = j;
                } else {
                    yieVar.j = 0L;
                }
                long j2 = pleVar.O;
                if (j2 != 0) {
                    yieVar.k = j2;
                } else {
                    yieVar.k = 0L;
                }
                long j3 = pleVar.P;
                if (j3 != 0) {
                    yieVar.l = j3;
                } else {
                    yieVar.l = 0L;
                }
                long j4 = pleVar.Q;
                if (j4 != 0) {
                    yieVar.m = j4;
                } else {
                    yieVar.m = 0L;
                }
                yieVar.n = pleVar.T;
                if (i3 == 2) {
                    int C0 = aje.C0(aje.ye);
                    int C02 = aje.C0(aje.ze);
                    int C03 = aje.C0(aje.Ae);
                    int C04 = aje.C0(aje.Be);
                    int i4 = (int) yieVar.k;
                    int i5 = (int) yieVar.l;
                    int i6 = (int) yieVar.m;
                    int i7 = (int) yieVar.j;
                    q qVar = pleVar.a0;
                    if (i6 != 0) {
                        C04 = i6;
                    }
                    qVar.e(C04, 3);
                    q qVar2 = pleVar.a0;
                    if (i5 != 0) {
                        C03 = i5;
                    }
                    qVar2.e(C03, 2);
                    q qVar3 = pleVar.a0;
                    if (i4 != 0) {
                        C02 = i4;
                    }
                    qVar3.e(C02, 1);
                    q qVar4 = pleVar.a0;
                    if (i7 != 0) {
                        C0 = i7;
                    }
                    qVar4.e(C0, 0);
                }
            }
            int i8 = pleVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = pleVar.I;
                if (i9 != 0) {
                    yieVar.e = i9;
                } else {
                    yieVar.e = 0;
                }
                int i10 = pleVar.J;
                if (i10 != 0) {
                    yieVar.f = i10;
                } else {
                    yieVar.f = 0;
                }
                int i11 = pleVar.K;
                if (i11 != 0) {
                    yieVar.g = i11;
                } else {
                    yieVar.g = 0;
                }
                int i12 = pleVar.L;
                if (i12 != 0) {
                    yieVar.h = i12;
                } else {
                    yieVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    pleVar.a0.e(i12, 3);
                    pleVar.a0.e(yieVar.g, 2);
                    pleVar.a0.e(yieVar.f, 1);
                    q qVar5 = pleVar.a0;
                    int i13 = yieVar.e;
                    if (i13 == 0) {
                        i13 = yieVar.c;
                    }
                    qVar5.e(i13, 0);
                }
            }
            aje.s1(false, false);
            pleVar.z0.n1();
            return;
        }
        int i14 = pleVar.c0;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        pleVar.b0 = i;
        pleVar.c0 = i2;
        if (z) {
            runnable.run();
        } else if (!pleVar.e0) {
            pleVar.e0 = true;
            pleVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        yie yieVar;
        ple pleVar = this.a;
        if (pleVar.n == 3) {
            zie zieVar = pleVar.j0;
            if (zieVar.W && i == 0 && (yieVar = (yie) zieVar.e0.get(aje.n)) != null) {
                return yieVar.e;
            }
            return 0;
        }
        return 0;
    }
}
