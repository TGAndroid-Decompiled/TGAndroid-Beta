package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class xlc implements sf9, uf9 {
    public final ylc a;

    public xlc(ylc ylcVar) {
        this.a = ylcVar;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        long j;
        float f3;
        slc slcVar;
        ylc ylcVar = this.a;
        ms0 ms0Var = ylcVar.U1;
        xo7 xo7Var = ylcVar.Q1;
        HashSet hashSet = ylcVar.X1;
        if (view instanceof wub) {
            kc5 kc5Var = ylcVar.n2;
            if (kc5Var != null) {
                kc5Var.run();
                ylcVar.dismiss();
            }
        } else if (view instanceof cca) {
            cca ccaVar = (cca) view;
            TLRPC.User user = ccaVar.getUser();
            TLRPC.Chat chat = ccaVar.getChat();
            if (user == null) {
                if (chat != null) {
                    j = -chat.id;
                } else {
                    return;
                }
            } else {
                j = user.id;
            }
            boolean z = false;
            if (hashSet.isEmpty()) {
                hashSet.add(Long.valueOf(j));
                qmc qmcVar = ylcVar.p2;
                if (qmcVar != null) {
                    yi2 yi2Var = ylcVar.T1;
                    if (yi2Var != null && yi2Var.a.q) {
                        z = true;
                    }
                    qmcVar.a(Boolean.valueOf(z), hashSet);
                    ylcVar.p2 = null;
                }
                ylcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                ylcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == ylcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                ylcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                ms0Var.setVisibility(0);
                ViewPropertyAnimator animate = ms0Var.animate();
                float f4 = 0.0f;
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (isEmpty) {
                    f4 = bm.M(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(f73.h).setDuration(320L);
                if (isEmpty) {
                    slcVar = new slc(ylcVar, (byte) 1);
                } else {
                    slcVar = null;
                }
                duration.withEndAction(slcVar).start();
                lba lbaVar = ylcVar.f2;
                boolean z4 = !z3;
                if (lbaVar.E != z4) {
                    lbaVar.E = z4;
                    bm.e0(lbaVar.f, new jba(z4));
                }
            }
            ylcVar.T0();
            xo7Var.b(true, hashSet, new slc(ylcVar, (byte) 2), null);
            ylcVar.b1(true, true);
            ylcVar.U0();
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public xlc(ylc ylcVar, r83 r83Var, int i) {
        this.a = ylcVar;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void l(View view, float f, float f2) {
    }

    @Override
    public final boolean mo4g(float f, float f2, int i, View view) {
        ylc ylcVar = this.a;
        ms0 ms0Var = ylcVar.U1;
        HashSet hashSet = ylcVar.X1;
        if (view instanceof cca) {
            cca ccaVar = (cca) view;
            TLRPC.User user = ccaVar.getUser();
            long j = user != null ? user.id : -ccaVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                ylcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == ylcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                ylcVar.Y0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                ms0Var.setVisibility(0);
                ms0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? bm.M(12.0f) : 0.0f).setInterpolator(f73.h).setDuration(320L).withEndAction(isEmpty ? new slc(ylcVar, (byte) 6) : null).start();
                lba lbaVar = ylcVar.f2;
                boolean z3 = !z2;
                if (lbaVar.E != z3) {
                    lbaVar.E = z3;
                    bm.e0(lbaVar.f, new jba(z3));
                }
            }
            ylcVar.T0();
            ylcVar.Q1.b(true, hashSet, new slc(ylcVar, (byte) 8), null);
            ylcVar.b1(true, true);
            ylcVar.U0();
            return true;
        }
        return false;
    }
}
