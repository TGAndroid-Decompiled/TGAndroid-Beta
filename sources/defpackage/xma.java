package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xma extends n7 {
    public final toa a;

    public xma(toa toaVar) {
        this.a = toaVar;
    }

    @Override
    public final void g() {
        r7 r7Var = this.a.q0;
        r7Var.setTranslationX(((View) r7Var.getParent()).getMeasuredWidth() - r7Var.getRight());
    }

    @Override
    public final void h() {
        toa toaVar = this.a;
        mma mmaVar = toaVar.M0;
        ImageView imageView = toaVar.u0;
        toaVar.Y0 = false;
        toaVar.Z0 = null;
        r7 r7Var = toaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(0);
        }
        if (imageView != null && toaVar.U(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (mmaVar != null) {
            mmaVar.d.N(new d62((byte) 2));
            mmaVar.h = 0L;
            mmaVar.g(false);
        }
        ana anaVar = toaVar.W;
        if (anaVar != null) {
            iw1 iw1Var = anaVar.a;
            sv1 sv1Var = iw1Var.nd;
            if (sv1Var != null) {
                sv1Var.h();
            }
            iw1Var.H3 = false;
            iw1Var.r0 = false;
            iw1Var.Pc(false);
            iw1Var.qd();
        }
        toaVar.X0 = false;
        toaVar.setSearchItemVisibility(0);
        toaVar.j0.G(null, true);
        toaVar.l0.G(null, true);
        toaVar.k0.G(null, true);
        toaVar.m0.F(null, true);
        foa foaVar = toaVar.V;
        if (foaVar != null) {
            foaVar.E(null, null);
        }
        toaVar.R0(false);
        n79 n79Var = toaVar.v0;
        if (n79Var != null) {
            n79Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(j63.h).start();
        }
        if (toaVar.C0) {
            toaVar.C0 = false;
        } else {
            toaVar.z1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        toa toaVar = this.a;
        toaVar.Y0 = true;
        mma mmaVar = toaVar.M0;
        if (mmaVar != null) {
            if ((toaVar.getSelectedTab() == 11 || toaVar.getSelectedTab() == 12) && mmaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            mmaVar.g(z);
        }
        ImageView imageView = toaVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        r7 r7Var = toaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        toaVar.setSearchItemVisibility(8);
        toaVar.R0(true);
        n79 n79Var = toaVar.v0;
        if (n79Var != null) {
            n79Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(j63.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        ana anaVar = this.a.W;
        if (anaVar != null) {
            anaVar.a.L7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        foa foaVar;
        String obj = editTextBoldCursor.getText().toString();
        toa toaVar = this.a;
        ana anaVar = toaVar.W;
        if (anaVar != null) {
            iw1 iw1Var = anaVar.a;
            r7 r7Var = iw1Var.k0;
            if (r7Var != null) {
                iw1Var.I3 = obj;
                r7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && toaVar.Z0 == null) {
                iw1 iw1Var2 = anaVar.a;
                sv1 sv1Var = iw1Var2.nd;
                if (sv1Var != null) {
                    sv1Var.h();
                }
                iw1Var2.H3 = false;
                iw1Var2.r0 = false;
                iw1Var2.Pc(false);
                iw1Var2.qd();
            }
        }
        toaVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && toaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        toaVar.X0 = z;
        toaVar.post(new e1a(this, (byte) 26));
        int i = toaVar.n0[0].F;
        if (i == 1) {
            pna pnaVar = toaVar.j0;
            if (pnaVar != null) {
                pnaVar.G(obj, true);
            }
        } else if (i == 3) {
            pna pnaVar2 = toaVar.l0;
            if (pnaVar2 != null) {
                pnaVar2.G(obj, true);
            }
        } else if (i == 4) {
            pna pnaVar3 = toaVar.k0;
            if (pnaVar3 != null) {
                pnaVar3.G(obj, true);
            }
        } else if (i == 7) {
            lna lnaVar = toaVar.m0;
            if (lnaVar != null) {
                lnaVar.F(obj, true);
            }
        } else if (i == 11 && (foaVar = toaVar.V) != null) {
            foaVar.E(toaVar.Z0, obj);
        }
    }
}
