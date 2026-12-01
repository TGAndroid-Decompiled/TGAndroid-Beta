package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class xgc implements jb9, lb9 {
    public final ygc a;

    public xgc(ygc ygcVar) {
        this.a = ygcVar;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        long j;
        float f3;
        sgc sgcVar;
        ygc ygcVar = this.a;
        or0 or0Var = ygcVar.U1;
        yl7 yl7Var = ygcVar.Q1;
        HashSet hashSet = ygcVar.X1;
        if (view instanceof xpb) {
            w85 w85Var = ygcVar.n2;
            if (w85Var != null) {
                w85Var.run();
                ygcVar.dismiss();
            }
        } else if (view instanceof a8a) {
            a8a a8aVar = (a8a) view;
            TLRPC.User user = a8aVar.getUser();
            TLRPC.Chat chat = a8aVar.getChat();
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
                ohc ohcVar = ygcVar.p2;
                if (ohcVar != null) {
                    qh2 qh2Var = ygcVar.T1;
                    if (qh2Var != null && qh2Var.a.q) {
                        z = true;
                    }
                    ohcVar.a(Boolean.valueOf(z), hashSet);
                    ygcVar.p2 = null;
                }
                ygcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                ygcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == ygcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                ygcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                or0Var.setVisibility(0);
                ViewPropertyAnimator animate = or0Var.animate();
                float f4 = 0.0f;
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (isEmpty) {
                    f4 = gl.M(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(q53.h).setDuration(320L);
                if (isEmpty) {
                    sgcVar = new sgc(ygcVar, (byte) 1);
                } else {
                    sgcVar = null;
                }
                duration.withEndAction(sgcVar).start();
                j7a j7aVar = ygcVar.f2;
                boolean z4 = !z3;
                if (j7aVar.E != z4) {
                    j7aVar.E = z4;
                    gl.e0(j7aVar.f, new h7a(z4));
                }
            }
            ygcVar.T0();
            yl7Var.b(true, hashSet, new sgc(ygcVar, (byte) 2), null);
            ygcVar.b1(true, true);
            ygcVar.U0();
        }
    }

    public xgc(ygc ygcVar, c73 c73Var, int i) {
        this.a = ygcVar;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l(float f) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }

    @Override
    public final boolean mo23h(float f, float f2, int i, View view) {
        ygc ygcVar = this.a;
        or0 or0Var = ygcVar.U1;
        HashSet hashSet = ygcVar.X1;
        if (view instanceof a8a) {
            a8a a8aVar = (a8a) view;
            TLRPC.User user = a8aVar.getUser();
            long j = user != null ? user.id : -a8aVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                ygcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == ygcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                ygcVar.Y0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                or0Var.setVisibility(0);
                or0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? gl.M(12.0f) : 0.0f).setInterpolator(q53.h).setDuration(320L).withEndAction(isEmpty ? new sgc(ygcVar, (byte) 6) : null).start();
                j7a j7aVar = ygcVar.f2;
                boolean z3 = !z2;
                if (j7aVar.E != z3) {
                    j7aVar.E = z3;
                    gl.e0(j7aVar.f, new h7a(z3));
                }
            }
            ygcVar.T0();
            ygcVar.Q1.b(true, hashSet, new sgc(ygcVar, (byte) 8), null);
            ygcVar.b1(true, true);
            ygcVar.U0();
            return true;
        }
        return false;
    }
}
