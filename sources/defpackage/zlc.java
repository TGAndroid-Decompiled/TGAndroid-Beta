package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class zlc implements tf9, vf9 {
    public final amc a;

    public zlc(amc amcVar) {
        this.a = amcVar;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        long j;
        float f3;
        ulc ulcVar;
        amc amcVar = this.a;
        ms0 ms0Var = amcVar.U1;
        yo7 yo7Var = amcVar.Q1;
        HashSet hashSet = amcVar.X1;
        if (view instanceof yub) {
            lc5 lc5Var = amcVar.n2;
            if (lc5Var != null) {
                lc5Var.run();
                amcVar.dismiss();
            }
        } else if (view instanceof dca) {
            dca dcaVar = (dca) view;
            TLRPC.User user = dcaVar.getUser();
            TLRPC.Chat chat = dcaVar.getChat();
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
                smc smcVar = amcVar.p2;
                if (smcVar != null) {
                    yi2 yi2Var = amcVar.T1;
                    if (yi2Var != null && yi2Var.a.q) {
                        z = true;
                    }
                    smcVar.a(Boolean.valueOf(z), hashSet);
                    amcVar.p2 = null;
                }
                amcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                amcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == amcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                amcVar.Y0();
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
                    ulcVar = new ulc(amcVar, (byte) 1);
                } else {
                    ulcVar = null;
                }
                duration.withEndAction(ulcVar).start();
                mba mbaVar = amcVar.f2;
                boolean z4 = !z3;
                if (mbaVar.E != z4) {
                    mbaVar.E = z4;
                    bm.e0(mbaVar.f, new kba(z4));
                }
            }
            amcVar.T0();
            yo7Var.b(true, hashSet, new ulc(amcVar, (byte) 2), null);
            amcVar.b1(true, true);
            amcVar.U0();
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public zlc(amc amcVar, r83 r83Var, int i) {
        this.a = amcVar;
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
    public final boolean mo5g(float f, float f2, int i, View view) {
        amc amcVar = this.a;
        ms0 ms0Var = amcVar.U1;
        HashSet hashSet = amcVar.X1;
        if (view instanceof dca) {
            dca dcaVar = (dca) view;
            TLRPC.User user = dcaVar.getUser();
            long j = user != null ? user.id : -dcaVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                amcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == amcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                amcVar.Y0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                ms0Var.setVisibility(0);
                ms0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? bm.M(12.0f) : 0.0f).setInterpolator(f73.h).setDuration(320L).withEndAction(isEmpty ? new ulc(amcVar, (byte) 6) : null).start();
                mba mbaVar = amcVar.f2;
                boolean z3 = !z2;
                if (mbaVar.E != z3) {
                    mbaVar.E = z3;
                    bm.e0(mbaVar.f, new kba(z3));
                }
            }
            amcVar.T0();
            amcVar.Q1.b(true, hashSet, new ulc(amcVar, (byte) 8), null);
            amcVar.b1(true, true);
            amcVar.U0();
            return true;
        }
        return false;
    }
}
