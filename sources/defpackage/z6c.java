package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class z6c extends sd9 {
    public final b7c c;

    public z6c(b7c b7cVar) {
        this.c = b7cVar;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        b7c b7cVar = this.c;
        if (b7cVar.o0) {
            return 0;
        }
        return b7cVar.n0;
    }

    @Override
    public final int d(int i) {
        b7c b7cVar = this.c;
        if (i != b7cVar.k0 && i != b7cVar.h0) {
            if (i >= b7cVar.i0 && i < b7cVar.j0) {
                return 2;
            }
            if (i >= b7cVar.l0 && i < b7cVar.m0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = ue9Var.a;
        b7c b7cVar = this.c;
        f7c f7cVar = b7cVar.w0;
        if (d(i) == 1) {
            q95 q95Var = (q95) view;
            if (i == b7cVar.h0) {
                q95Var.setText(ag6.M0(2131743592, null));
            }
            if (i == b7cVar.k0) {
                q95Var.setText(ag6.M0(2131745428, null));
            }
        }
        if (d(i) == 2) {
            n5c n5cVar = (n5c) view;
            n5cVar.setTopic((TLRPC.TL_forumTopic) b7cVar.f0.get(i - b7cVar.i0));
            if (i != b7cVar.j0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            n5cVar.d = z2;
        }
        if (d(i) == 3) {
            e97 e97Var = (e97) b7cVar.g0.get(i - b7cVar.l0);
            c7c c7cVar = (c7c) view;
            if (i != b7cVar.m0 - 1) {
                z = true;
            } else {
                z = false;
            }
            c7cVar.b5 = z;
            i2 = ((e) f7cVar).currentAccount;
            long c2 = e97.c2(i2, e97Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = f7cVar.s.f(f7cVar.a, c2);
            if (f == null) {
                ef4.b("cant find topic " + c2);
                return;
            }
            c7cVar.g0(f, e97.B0(e97Var.k), e97Var, false, false);
            c7cVar.setTopicIcon(f);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        f7c f7cVar = this.c.w0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? c7cVar = new c7c(f7cVar, viewGroup.getContext(), true);
                    z = ((e) f7cVar).inPreviewMode;
                    c7cVar.l0 = z;
                    frameLayout = c7cVar;
                } else {
                    ol4.i("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new n5c(viewGroup.getContext());
            }
        } else {
            frameLayout = new q95(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new ge9(-1, -2));
        return new ue9(frameLayout);
    }
}
