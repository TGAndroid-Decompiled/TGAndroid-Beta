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
public final class yu6 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public yu6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu6.a():void");
    }

    private final void b() {
        en9 en9Var = (en9) this.b;
        nq9 nq9Var = (nq9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        pq9 pq9Var = nq9Var.w;
        Iterator it = nq9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            qq9 m = pq9Var.m(pagetablecell);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (cr9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    aob.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            cr9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        cr9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    aob.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(aob.h(pagetablecell));
                if (spannableStringBuilder2.length() <= 0 || (cr9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                aob.l(pagetablecell, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        cr9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    cr9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                aob.d(pagetablecell, spannableStringBuilder2);
            }
        }
        pq9Var.invalidate();
        mm9 mm9Var = nq9Var.F;
        if (mm9Var != null && nq9Var.a != null) {
            mm9Var.a();
        }
        en9Var.O2();
    }

    private final void c() {
        int i;
        String str;
        bs9 bs9Var = (bs9) this.d;
        zt9 zt9Var = (zt9) ((tm8) this.b).b;
        int i2 = zt9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            st9 st9Var = bs9Var.a;
            ut9 ut9Var = bs9Var.c;
            tt9 tt9Var = bs9Var.b;
            zt9Var.t = st9Var;
            zt9Var.u = tt9Var;
            zt9Var.v = ut9Var;
            zt9Var.w = bs9Var.e;
            if (st9Var == st9.a) {
                if (zt9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (bs9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            zt9Var.c0 = i;
            zt9Var.n();
            js9 js9Var = zt9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(st9Var);
            sb.append(", mode=");
            sb.append(tt9Var);
            sb.append(", recording=");
            sb.append(bs9Var.d);
            sb.append(", fps=");
            sb.append((int) ut9Var.a);
            sb.append(", maxZoom=");
            sb.append(zt9Var.w);
            sb.append(", flash=");
            int i3 = zt9Var.c0;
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
            js9Var.b(sb.toString());
            if (!z && !zt9Var.z) {
                return;
            }
            zt9Var.z = false;
            r rVar = (r) zt9Var.d.b;
            rVar.r0 = true;
            zd4.b("RoundVideo camera flip session ready: facing=" + st9Var + ", elapsedMs=" + r.b(rVar));
            rVar.q();
            zt9Var.o();
        }
    }

    private final void d() {
        wg5 wg5Var = (wg5) this.b;
        fq9 fq9Var = (fq9) this.d;
        if (this.c) {
            fg7.s1(wg5Var.a).n0(true);
            fq9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            }
            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.o0(3)));
        }
        wg5Var.dismiss();
    }

    private final void e() {
        hx5 hx5Var = (hx5) this.d;
        ((Runnable) this.b).run();
        if (this.c) {
            hx5Var.v();
        }
    }

    private final void f() {
        ((wx4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void g() {
        ((tf2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void h() {
        ((TwoStepVerificationActivity) this.b).m0((byte[]) this.d, this.c);
    }

    private final void i() {
        ((VideoCapturerDevice) this.b).lambda$init$4(this.c, (String) this.d);
    }

    private final void j() {
        soc socVar = (soc) this.b;
        to3 to3Var = (to3) this.d;
        noc nocVar = socVar.r;
        if (nocVar != null) {
            nocVar.detachCurrent();
            socVar.r.d(this.c);
        }
        if (to3Var != null) {
            to3Var.run();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu6.run():void");
    }

    public yu6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
