package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class y9c extends fg9 {
    public final z9c c;

    public y9c(z9c z9cVar) {
        this.c = z9cVar;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        z9c z9cVar = this.c;
        if (z9cVar.o0) {
            return 0;
        }
        return z9cVar.n0;
    }

    @Override
    public final int d(int i) {
        z9c z9cVar = this.c;
        if (i != z9cVar.k0 && i != z9cVar.h0) {
            if (i >= z9cVar.i0 && i < z9cVar.j0) {
                return 2;
            }
            if (i >= z9cVar.l0 && i < z9cVar.m0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = hh9Var.a;
        z9c z9cVar = this.c;
        dac dacVar = z9cVar.w0;
        if (d(i) == 1) {
            yb5 yb5Var = (yb5) view;
            if (i == z9cVar.h0) {
                yb5Var.setText(ki6.M0(2131743554, null));
            }
            if (i == z9cVar.k0) {
                yb5Var.setText(ki6.M0(2131745396, null));
            }
        }
        if (d(i) == 2) {
            m8c m8cVar = (m8c) view;
            m8cVar.setTopic((TLRPC.TL_forumTopic) z9cVar.f0.get(i - z9cVar.i0));
            if (i != z9cVar.j0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            m8cVar.d = z2;
        }
        if (d(i) == 3) {
            db7 db7Var = (db7) z9cVar.g0.get(i - z9cVar.l0);
            aac aacVar = (aac) view;
            if (i != z9cVar.m0 - 1) {
                z = true;
            } else {
                z = false;
            }
            aacVar.a5 = z;
            i2 = ((e) dacVar).currentAccount;
            long c2 = db7.c2(i2, db7Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = dacVar.s.f(dacVar.a, c2);
            if (f == null) {
                cg4.b("cant find topic " + c2);
                return;
            }
            aacVar.f0(f, db7.B0(db7Var.k), db7Var, false, false);
            aacVar.setTopicIcon(f);
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        dac dacVar = this.c.w0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? aacVar = new aac(dacVar, viewGroup.getContext(), true);
                    z = ((e) dacVar).inPreviewMode;
                    aacVar.k0 = z;
                    frameLayout = aacVar;
                } else {
                    lm4.j("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new m8c(viewGroup.getContext());
            }
        } else {
            frameLayout = new yb5(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new tg9(-1, -2));
        return new hh9(frameLayout);
    }
}
