package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;
public final class wsb implements on2 {
    public final stb a;

    public wsb(stb stbVar) {
        this.a = stbVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        stb stbVar = this.a;
        zqb zqbVar = stbVar.w;
        if (z) {
            if (zqbVar.r == null) {
                stbVar.finishFragment();
                i2 = ((e) stbVar).currentAccount;
                ye7.t1(i2).K4(zqbVar.b, zqbVar);
                op7.e().k(op7.v4, zqbVar.b, zqbVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) stbVar).currentAccount;
            sb.append(ye7.t1(i).N2);
            sb.append("/addtheme/");
            sb.append(zqbVar.r.slug);
            String sb2 = sb.toString();
            stbVar.showDialog(new dha(stbVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        jk.T(stbVar, 1, null, null);
    }

    @Override
    public final void b() {
        stb stbVar = this.a;
        if (stbVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(stbVar.getParentActivity());
            String M0 = nd6.M0(2131751417, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131751418, null);
            alertDialog$Builder.j(nd6.M0(2131751531, null), new lrb(this, (byte) 1));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            stbVar.showDialog(ieVar);
            TextView textView = (TextView) ieVar.c(-1);
            if (textView != null) {
                asb.X(textView, brb.q7, stbVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        stb stbVar = this.a;
        if (stbVar.b == 2) {
            stbVar.f1(i, i2, true);
            return;
        }
        Runnable runnable = stbVar.a0;
        zqb zqbVar = stbVar.w;
        if (i2 == -1) {
            int i3 = stbVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = stbVar.K;
                if (j != 0) {
                    zqbVar.j = j;
                } else {
                    zqbVar.j = 0L;
                }
                long j2 = stbVar.L;
                if (j2 != 0) {
                    zqbVar.k = j2;
                } else {
                    zqbVar.k = 0L;
                }
                long j3 = stbVar.M;
                if (j3 != 0) {
                    zqbVar.l = j3;
                } else {
                    zqbVar.l = 0L;
                }
                long j4 = stbVar.N;
                if (j4 != 0) {
                    zqbVar.m = j4;
                } else {
                    zqbVar.m = 0L;
                }
                zqbVar.n = stbVar.Q;
                if (i3 == 2) {
                    int C0 = brb.C0(brb.Ee);
                    int C02 = brb.C0(brb.Fe);
                    int C03 = brb.C0(brb.Ge);
                    int C04 = brb.C0(brb.He);
                    int i4 = (int) zqbVar.k;
                    int i5 = (int) zqbVar.l;
                    int i6 = (int) zqbVar.m;
                    int i7 = (int) zqbVar.j;
                    p pVar = stbVar.X;
                    if (i6 != 0) {
                        C04 = i6;
                    }
                    pVar.e(C04, 3);
                    p pVar2 = stbVar.X;
                    if (i5 != 0) {
                        C03 = i5;
                    }
                    pVar2.e(C03, 2);
                    p pVar3 = stbVar.X;
                    if (i4 != 0) {
                        C02 = i4;
                    }
                    pVar3.e(C02, 1);
                    p pVar4 = stbVar.X;
                    if (i7 != 0) {
                        C0 = i7;
                    }
                    pVar4.e(C0, 0);
                }
            }
            int i8 = stbVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = stbVar.F;
                if (i9 != 0) {
                    zqbVar.e = i9;
                } else {
                    zqbVar.e = 0;
                }
                int i10 = stbVar.G;
                if (i10 != 0) {
                    zqbVar.f = i10;
                } else {
                    zqbVar.f = 0;
                }
                int i11 = stbVar.H;
                if (i11 != 0) {
                    zqbVar.g = i11;
                } else {
                    zqbVar.g = 0;
                }
                int i12 = stbVar.I;
                if (i12 != 0) {
                    zqbVar.h = i12;
                } else {
                    zqbVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    stbVar.X.e(i12, 3);
                    stbVar.X.e(zqbVar.g, 2);
                    stbVar.X.e(zqbVar.f, 1);
                    p pVar5 = stbVar.X;
                    int i13 = zqbVar.e;
                    if (i13 == 0) {
                        i13 = zqbVar.c;
                    }
                    pVar5.e(i13, 0);
                }
            }
            brb.r1(false, false);
            stbVar.w0.j1();
            return;
        }
        int i14 = stbVar.Z;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        stbVar.Y = i;
        stbVar.Z = i2;
        if (z) {
            runnable.run();
        } else if (!stbVar.b0) {
            stbVar.b0 = true;
            stbVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        zqb zqbVar;
        stb stbVar = this.a;
        if (stbVar.n == 3) {
            arb arbVar = stbVar.g0;
            if (arbVar.T && i == 0 && (zqbVar = (zqb) arbVar.b0.get(brb.n)) != null) {
                return zqbVar.e;
            }
            return 0;
        }
        return 0;
    }
}
