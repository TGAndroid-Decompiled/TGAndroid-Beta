package defpackage;

import android.content.Context;
import android.view.View;
public final class xq2 extends c3f {
    static {
        c3f.h(new c3f());
    }

    public static d3f i(mi7 mi7Var, ti3 ti3Var) {
        long j;
        qzc qzcVar = mi7Var.c;
        if (qzcVar != null) {
            d3f M = d3f.M(xq2.class);
            long j2 = qzcVar.id;
            M.C = j2;
            M.d = (int) (j2 ^ (j2 >>> 32));
            M.H = qzcVar;
            M.I = ti3Var;
            return M;
        }
        tub tubVar = mi7Var.b;
        d3f M2 = d3f.M(xq2.class);
        if (tubVar != null) {
            j = -tubVar.id;
        } else {
            j = 0;
        }
        M2.C = j;
        M2.d = (int) (j ^ (j >>> 32));
        M2.H = tubVar;
        M2.I = ti3Var;
        return M2;
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        xi3 xi3Var = (xi3) view;
        xi3Var.setDialogCellDelegate((ti3) d3fVar.I);
        Object obj = d3fVar.H;
        boolean z2 = true;
        if (obj instanceof tub) {
            tub tubVar = (tub) obj;
            xi3Var.T0 = pe2.e0(b6f.w0, tubVar);
            yxb U0 = gj7.w1(b6f.w0).U0(-tubVar.id);
            if (U0 != null) {
                z2 = false;
            }
            xi3Var.S0 = z2;
            if (U0 != null) {
                xi3Var.setCustomMessageWithoutRebuild(null);
                xi3Var.e0(U0, 0, 0);
                return;
            }
            xi3Var.setCustomMessageWithoutRebuild(ki6.G(tubVar.participants_count, "Members", new Object[0]));
            xi3Var.d0(-tubVar.id, null, 0, false, false);
        } else if (obj instanceof qzc) {
            qzc qzcVar = (qzc) obj;
            xi3Var.T0 = pe2.f0(b6f.w0, qzcVar);
            yxb U02 = gj7.w1(b6f.w0).U0(qzcVar.id);
            if (U02 != null) {
                z2 = false;
            }
            xi3Var.S0 = z2;
            if (U02 != null) {
                xi3Var.setCustomMessageWithoutRebuild(null);
                xi3Var.e0(U02, 0, 0);
                return;
            }
            xi3Var.setCustomMessageWithoutRebuild(ki6.M0(2131753111, null));
            xi3Var.d0(qzcVar.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.d == d3fVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        xi3 xi3Var = new xi3(null, context, false, i, wieVar);
        xi3Var.R0 = true;
        return xi3Var;
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.d == d3fVar2.d) {
            return true;
        }
        return false;
    }
}
