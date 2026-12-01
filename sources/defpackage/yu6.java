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
        in9 in9Var = (in9) this.b;
        rq9 rq9Var = (rq9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        tq9 tq9Var = rq9Var.w;
        Iterator it = rq9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            uq9 m = tq9Var.m(pagetablecell);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (gr9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    eob.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            gr9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        gr9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    eob.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(eob.h(pagetablecell));
                if (spannableStringBuilder2.length() <= 0 || (gr9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                eob.l(pagetablecell, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        gr9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    gr9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                eob.d(pagetablecell, spannableStringBuilder2);
            }
        }
        tq9Var.invalidate();
        qm9 qm9Var = rq9Var.F;
        if (qm9Var != null && rq9Var.a != null) {
            qm9Var.a();
        }
        in9Var.O2();
    }

    private final void c() {
        int i;
        String str;
        gs9 gs9Var = (gs9) this.d;
        du9 du9Var = (du9) ((xm8) this.b).b;
        int i2 = du9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            wt9 wt9Var = gs9Var.a;
            yt9 yt9Var = gs9Var.c;
            xt9 xt9Var = gs9Var.b;
            du9Var.t = wt9Var;
            du9Var.u = xt9Var;
            du9Var.v = yt9Var;
            du9Var.w = gs9Var.e;
            if (wt9Var == wt9.a) {
                if (du9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (gs9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            du9Var.c0 = i;
            du9Var.n();
            os9 os9Var = du9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(wt9Var);
            sb.append(", mode=");
            sb.append(xt9Var);
            sb.append(", recording=");
            sb.append(gs9Var.d);
            sb.append(", fps=");
            sb.append((int) yt9Var.a);
            sb.append(", maxZoom=");
            sb.append(du9Var.w);
            sb.append(", flash=");
            int i3 = du9Var.c0;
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
            os9Var.b(sb.toString());
            if (!z && !du9Var.z) {
                return;
            }
            du9Var.z = false;
            r rVar = (r) du9Var.d.b;
            rVar.r0 = true;
            zd4.b("RoundVideo camera flip session ready: facing=" + wt9Var + ", elapsedMs=" + r.b(rVar));
            rVar.q();
            du9Var.o();
        }
    }

    private final void d() {
        wg5 wg5Var = (wg5) this.b;
        ko9 ko9Var = (ko9) this.d;
        if (this.c) {
            fg7.s1(wg5Var.a).n0(true);
            ko9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            }
            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(3)));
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
        ((TwoStepVerificationActivity) this.b).n0((byte[]) this.d, this.c);
    }

    private final void i() {
        ((VideoCapturerDevice) this.b).lambda$init$4(this.c, (String) this.d);
    }

    private final void j() {
        yoc yocVar = (yoc) this.b;
        to3 to3Var = (to3) this.d;
        uoc uocVar = yocVar.r;
        if (uocVar != null) {
            uocVar.detachCurrent();
            yocVar.r.d(this.c);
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
