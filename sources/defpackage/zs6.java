package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Iterator;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.TwoStepVerificationActivity;
public final class zs6 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public zs6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs6.a():void");
    }

    private final void b() {
        xk9 xk9Var = (xk9) this.b;
        fo9 fo9Var = (fo9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        ho9 ho9Var = fo9Var.w;
        Iterator it = fo9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            io9 m = ho9Var.m(pagetablecell);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (uo9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    plb.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            uo9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        uo9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    plb.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(plb.h(pagetablecell));
                if (spannableStringBuilder2.length() <= 0 || (uo9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                plb.l(pagetablecell, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        uo9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    uo9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                plb.d(pagetablecell, spannableStringBuilder2);
            }
        }
        ho9Var.invalidate();
        fk9 fk9Var = fo9Var.F;
        if (fk9Var != null && fo9Var.a != null) {
            fk9Var.a();
        }
        xk9Var.L2();
    }

    private final void c() {
        int i;
        String str;
        vp9 vp9Var = (vp9) this.d;
        tr9 tr9Var = (tr9) ((us8) this.b).b;
        int i2 = tr9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            mr9 mr9Var = vp9Var.a;
            or9 or9Var = vp9Var.c;
            nr9 nr9Var = vp9Var.b;
            tr9Var.t = mr9Var;
            tr9Var.u = nr9Var;
            tr9Var.v = or9Var;
            tr9Var.w = vp9Var.e;
            if (mr9Var == mr9.a) {
                if (tr9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (vp9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            tr9Var.c0 = i;
            tr9Var.n();
            cq9 cq9Var = tr9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(mr9Var);
            sb.append(", mode=");
            sb.append(nr9Var);
            sb.append(", recording=");
            sb.append(vp9Var.d);
            sb.append(", fps=");
            sb.append((int) or9Var.a);
            sb.append(", maxZoom=");
            sb.append(tr9Var.w);
            sb.append(", flash=");
            int i3 = tr9Var.c0;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        str = "null";
                    } else {
                        str = "SCREEN";
                    }
                } else {
                    str = "TORCH";
                }
            } else {
                str = "NONE";
            }
            sb.append(str);
            sb.append(", switch=");
            boolean z = this.c;
            sb.append(z);
            cq9Var.b(sb.toString());
            if (!z && !tr9Var.z) {
                return;
            }
            tr9Var.z = false;
            r rVar = (r) tr9Var.d.b;
            rVar.r0 = true;
            yc4.b("RoundVideo camera flip session ready: facing=" + mr9Var + ", elapsedMs=" + r.b(rVar));
            rVar.q();
            tr9Var.o();
        }
    }

    private final void d() {
        ve5 ve5Var = (ve5) this.b;
        ep9 ep9Var = (ep9) this.d;
        if (this.c) {
            ce7.s1(ve5Var.a).n0(true);
            ep9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            }
            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.n0(3)));
        }
        ve5Var.dismiss();
    }

    private final void e() {
        gv5 gv5Var = (gv5) this.d;
        ((Runnable) this.b).run();
        if (this.c) {
            gv5Var.v();
        }
    }

    private final void f() {
        ((fw4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void g() {
        ((ze2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void h() {
        ((TwoStepVerificationActivity) this.b).l0((byte[]) this.d, this.c);
    }

    private final void i() {
        ((VideoCapturerDevice) this.b).lambda$init$4(this.c, (String) this.d);
    }

    private final void j() {
        jmc jmcVar = (jmc) this.b;
        xn3 xn3Var = (xn3) this.d;
        emc emcVar = jmcVar.r;
        if (emcVar != null) {
            emcVar.detachCurrent();
            jmcVar.r.d(this.c);
        }
        if (xn3Var != null) {
            xn3Var.run();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs6.run():void");
    }

    public zs6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
