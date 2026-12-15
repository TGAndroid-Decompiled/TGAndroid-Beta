package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class w9c extends dg9 {
    public final x9c c;

    public w9c(x9c x9cVar) {
        this.c = x9cVar;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        x9c x9cVar = this.c;
        if (x9cVar.o0) {
            return 0;
        }
        return x9cVar.n0;
    }

    @Override
    public final int d(int i) {
        x9c x9cVar = this.c;
        if (i != x9cVar.k0 && i != x9cVar.h0) {
            if (i >= x9cVar.i0 && i < x9cVar.j0) {
                return 2;
            }
            if (i >= x9cVar.l0 && i < x9cVar.m0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = fh9Var.a;
        x9c x9cVar = this.c;
        bac bacVar = x9cVar.w0;
        if (d(i) == 1) {
            vb5 vb5Var = (vb5) view;
            if (i == x9cVar.h0) {
                vb5Var.setText(ii6.M0(2131743554, null));
            }
            if (i == x9cVar.k0) {
                vb5Var.setText(ii6.M0(2131745396, null));
            }
        }
        if (d(i) == 2) {
            k8c k8cVar = (k8c) view;
            k8cVar.setTopic((TLRPC.TL_forumTopic) x9cVar.f0.get(i - x9cVar.i0));
            if (i != x9cVar.j0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            k8cVar.d = z2;
        }
        if (d(i) == 3) {
            bb7 bb7Var = (bb7) x9cVar.g0.get(i - x9cVar.l0);
            y9c y9cVar = (y9c) view;
            if (i != x9cVar.m0 - 1) {
                z = true;
            } else {
                z = false;
            }
            y9cVar.a5 = z;
            i2 = ((e) bacVar).currentAccount;
            long c2 = bb7.c2(i2, bb7Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = bacVar.s.f(bacVar.a, c2);
            if (f == null) {
                cg4.b("cant find topic " + c2);
                return;
            }
            y9cVar.f0(f, bb7.B0(bb7Var.k), bb7Var, false, false);
            y9cVar.setTopicIcon(f);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        bac bacVar = this.c.w0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? y9cVar = new y9c(bacVar, viewGroup.getContext(), true);
                    z = ((e) bacVar).inPreviewMode;
                    y9cVar.k0 = z;
                    frameLayout = y9cVar;
                } else {
                    lm4.j("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new k8c(viewGroup.getContext());
            }
        } else {
            frameLayout = new vb5(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new rg9(-1, -2));
        return new fh9(frameLayout);
    }
}
