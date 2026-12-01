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
public final class zu6 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public zu6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu6.a():void");
    }

    private final void b() {
        hn9 hn9Var = (hn9) this.b;
        qq9 qq9Var = (qq9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        sq9 sq9Var = qq9Var.w;
        Iterator it = qq9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            tq9 m = sq9Var.m(pagetablecell);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (fr9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    dob.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            fr9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        fr9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    dob.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(dob.h(pagetablecell));
                if (spannableStringBuilder2.length() <= 0 || (fr9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                dob.l(pagetablecell, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        fr9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    fr9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                dob.d(pagetablecell, spannableStringBuilder2);
            }
        }
        sq9Var.invalidate();
        pm9 pm9Var = qq9Var.F;
        if (pm9Var != null && qq9Var.a != null) {
            pm9Var.a();
        }
        hn9Var.O2();
    }

    private final void c() {
        int i;
        String str;
        es9 es9Var = (es9) this.d;
        cu9 cu9Var = (cu9) ((wm8) this.b).b;
        int i2 = cu9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            vt9 vt9Var = es9Var.a;
            xt9 xt9Var = es9Var.c;
            wt9 wt9Var = es9Var.b;
            cu9Var.t = vt9Var;
            cu9Var.u = wt9Var;
            cu9Var.v = xt9Var;
            cu9Var.w = es9Var.e;
            if (vt9Var == vt9.a) {
                if (cu9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (es9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            cu9Var.c0 = i;
            cu9Var.n();
            ms9 ms9Var = cu9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(vt9Var);
            sb.append(", mode=");
            sb.append(wt9Var);
            sb.append(", recording=");
            sb.append(es9Var.d);
            sb.append(", fps=");
            sb.append((int) xt9Var.a);
            sb.append(", maxZoom=");
            sb.append(cu9Var.w);
            sb.append(", flash=");
            int i3 = cu9Var.c0;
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
            ms9Var.b(sb.toString());
            if (!z && !cu9Var.z) {
                return;
            }
            cu9Var.z = false;
            r rVar = (r) cu9Var.d.b;
            rVar.r0 = true;
            ae4.b("RoundVideo camera flip session ready: facing=" + vt9Var + ", elapsedMs=" + r.b(rVar));
            rVar.q();
            cu9Var.o();
        }
    }

    private final void d() {
        xg5 xg5Var = (xg5) this.b;
        iq9 iq9Var = (iq9) this.d;
        if (this.c) {
            fg7.s1(xg5Var.a).n0(true);
            iq9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            }
            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.o0(3)));
        }
        xg5Var.dismiss();
    }

    private final void e() {
        ix5 ix5Var = (ix5) this.d;
        ((Runnable) this.b).run();
        if (this.c) {
            ix5Var.v();
        }
    }

    private final void f() {
        ((xx4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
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
        voc vocVar = (voc) this.b;
        uo3 uo3Var = (uo3) this.d;
        qoc qocVar = vocVar.r;
        if (qocVar != null) {
            qocVar.detachCurrent();
            vocVar.r.d(this.c);
        }
        if (uo3Var != null) {
            uo3Var.run();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu6.run():void");
    }

    public zu6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
