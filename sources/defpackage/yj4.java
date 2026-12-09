package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class yj4 extends yf9 {
    public final kk4 a;

    public yj4(kk4 kk4Var) {
        this.a = kk4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            bm.w1(this.a.L.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        pa7 pa7Var;
        kk4 kk4Var = this.a;
        bk4 bk4Var = kk4Var.n0;
        ra6 ra6Var = kk4Var.k0;
        nn0 nn0Var = kk4Var.a;
        ux3 ux3Var = kk4Var.o0;
        if (recyclerView.getAdapter() != null && kk4Var.d != null) {
            int K0 = ra6Var.K0();
            int M0 = ra6Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!kk4Var.N && abs > 0 && M0 >= b - 10 && !kk4Var.O) {
                bm.f3(new ux3(this, (byte) 29));
            }
            if (kk4Var.d == kk4Var.V) {
                if (i2 != 0 && !kk4Var.f.isEmpty() && TextUtils.isEmpty(kk4Var.R)) {
                    bm.r(ux3Var);
                    bm.g3(ux3Var, 1650L);
                    nn0Var.a(true, true);
                }
                ig9 L = recyclerView.L(K0);
                if (L != null && L.f == 0) {
                    View view = L.a;
                    if (view instanceof pra) {
                        pra praVar = (pra) view;
                        if (praVar.e <= 0) {
                            pa7Var = null;
                        } else {
                            pa7Var = praVar.b[0];
                        }
                        if (pa7Var != null) {
                            int i3 = pa7Var.k.date;
                            bk4Var.getClass();
                            String u = kh6.u(i3, false);
                            if (!TextUtils.equals(bk4Var.c, u)) {
                                bk4Var.c = u;
                                bk4Var.a.t(u, true, true);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            View pinnedHeader = kk4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof bb5) {
                bb5 bb5Var = (bb5) pinnedHeader;
                CharSequence text = bb5Var.getText();
                if (!TextUtils.isEmpty(text) && bb5Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(bk4Var.c, charSequence)) {
                        bk4Var.c = charSequence;
                        bk4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        bm.r(ux3Var);
                        bm.g3(ux3Var, 1650L);
                        nn0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            bm.r(ux3Var);
            nn0Var.a(false, true);
        }
    }
}
