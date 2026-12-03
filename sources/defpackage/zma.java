package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zma extends n7 {
    public final uoa a;

    public zma(uoa uoaVar) {
        this.a = uoaVar;
    }

    @Override
    public final void g() {
        r7 r7Var = this.a.q0;
        r7Var.setTranslationX(((View) r7Var.getParent()).getMeasuredWidth() - r7Var.getRight());
    }

    @Override
    public final void h() {
        uoa uoaVar = this.a;
        oma omaVar = uoaVar.M0;
        ImageView imageView = uoaVar.u0;
        uoaVar.Y0 = false;
        uoaVar.Z0 = null;
        r7 r7Var = uoaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(0);
        }
        if (imageView != null && uoaVar.W(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (omaVar != null) {
            omaVar.d.N(new e62((byte) 2));
            omaVar.h = 0L;
            omaVar.g(false);
        }
        cna cnaVar = uoaVar.W;
        if (cnaVar != null) {
            jw1 jw1Var = cnaVar.a;
            tv1 tv1Var = jw1Var.nd;
            if (tv1Var != null) {
                tv1Var.h();
            }
            jw1Var.H3 = false;
            jw1Var.r0 = false;
            jw1Var.Oc(false);
            jw1Var.qd();
        }
        uoaVar.X0 = false;
        uoaVar.setSearchItemVisibility(0);
        uoaVar.j0.G(null, true);
        uoaVar.l0.G(null, true);
        uoaVar.k0.G(null, true);
        uoaVar.m0.F(null, true);
        goa goaVar = uoaVar.V;
        if (goaVar != null) {
            goaVar.E(null, null);
        }
        uoaVar.V0(false);
        o79 o79Var = uoaVar.v0;
        if (o79Var != null) {
            o79Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(k63.h).start();
        }
        if (uoaVar.C0) {
            uoaVar.C0 = false;
        } else {
            uoaVar.E1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        uoa uoaVar = this.a;
        uoaVar.Y0 = true;
        oma omaVar = uoaVar.M0;
        if (omaVar != null) {
            if ((uoaVar.getSelectedTab() == 11 || uoaVar.getSelectedTab() == 12) && omaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            omaVar.g(z);
        }
        ImageView imageView = uoaVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        r7 r7Var = uoaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        uoaVar.setSearchItemVisibility(8);
        uoaVar.V0(true);
        o79 o79Var = uoaVar.v0;
        if (o79Var != null) {
            o79Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(k63.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        cna cnaVar = this.a.W;
        if (cnaVar != null) {
            cnaVar.a.L7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        goa goaVar;
        String obj = editTextBoldCursor.getText().toString();
        uoa uoaVar = this.a;
        cna cnaVar = uoaVar.W;
        if (cnaVar != null) {
            jw1 jw1Var = cnaVar.a;
            r7 r7Var = jw1Var.k0;
            if (r7Var != null) {
                jw1Var.I3 = obj;
                r7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && uoaVar.Z0 == null) {
                jw1 jw1Var2 = cnaVar.a;
                tv1 tv1Var = jw1Var2.nd;
                if (tv1Var != null) {
                    tv1Var.h();
                }
                jw1Var2.H3 = false;
                jw1Var2.r0 = false;
                jw1Var2.Oc(false);
                jw1Var2.qd();
            }
        }
        uoaVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && uoaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        uoaVar.X0 = z;
        uoaVar.post(new d1a(this, (byte) 27));
        int i = uoaVar.n0[0].F;
        if (i == 1) {
            qna qnaVar = uoaVar.j0;
            if (qnaVar != null) {
                qnaVar.G(obj, true);
            }
        } else if (i == 3) {
            qna qnaVar2 = uoaVar.l0;
            if (qnaVar2 != null) {
                qnaVar2.G(obj, true);
            }
        } else if (i == 4) {
            qna qnaVar3 = uoaVar.k0;
            if (qnaVar3 != null) {
                qnaVar3.G(obj, true);
            }
        } else if (i == 7) {
            nna nnaVar = uoaVar.m0;
            if (nnaVar != null) {
                nnaVar.F(obj, true);
            }
        } else if (i == 11 && (goaVar = uoaVar.V) != null) {
            goaVar.E(uoaVar.Z0, obj);
        }
    }
}
