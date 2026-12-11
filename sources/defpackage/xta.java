package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xta extends t7 {
    public final wta C0;
    public boolean D0;
    public p7 E0;
    public boolean F0;
    public boolean G0;

    public xta(Context context, wta wtaVar, int i, int i2, boolean z, ewb ewbVar) {
        super(context, null, i, i2, z, ewbVar);
        this.F0 = true;
        this.G0 = true;
        this.C0 = wtaVar;
        setDelegate(new uta(wtaVar));
    }

    @Override
    public final void F() {
        p7 p7Var = this.E0;
        if (p7Var != null) {
            p7Var.k(getSearchField());
        }
    }

    @Override
    public final void G(boolean z) {
        this.C0.a.V(z, true);
    }

    @Override
    public final t7 K(p7 p7Var) {
        this.E0 = p7Var;
        return this;
    }

    @Override
    public final t7 M() {
        N();
        return this;
    }

    @Override
    public final t7 N() {
        this.D0 = true;
        this.C0.a.setSearchItem(this);
        return this;
    }

    @Override
    public final void P(CharSequence charSequence, boolean z) {
        this.C0.a.setSearchFieldText(charSequence);
    }

    @Override
    public final boolean T(boolean z) {
        qta qtaVar = this.C0.a;
        if (qtaVar.N) {
            qtaVar.x(z);
            return false;
        }
        return qtaVar.V(z, true);
    }

    public final void X() {
        if (!this.F0) {
            super.setVisibility(8);
        }
    }

    public final void Y(boolean z, boolean z2) {
        boolean z3 = this.F0;
        wta wtaVar = this.C0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                wtaVar.f = true;
                wtaVar.requestLayout();
                return;
            } else if (z && getVisibility() != 0) {
                super.setVisibility(0);
                return;
            } else {
                return;
            }
        }
        this.F0 = z;
        if (z) {
            setEnabled(this.G0);
            super.setVisibility(0);
        } else {
            this.G0 = isEnabled();
            setEnabled(false);
            if (!z2 || !isLaidOut() || !wtaVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !wtaVar.a.N()) {
            wtaVar.f = true;
        }
        wtaVar.requestLayout();
    }

    public wta getParentMenu() {
        return this.C0;
    }

    @Override
    public EditTextBoldCursor getSearchField() {
        return this.C0.a.getSearchField();
    }

    public p7 getSearchListener() {
        return this.E0;
    }

    @Override
    public zta getSubMenuOverlay() {
        return this.C0.a.getMenuOverlay();
    }

    @Override
    public v77 getSubMenuOverlayHost() {
        return this.C0.a;
    }

    @Override
    public final boolean j() {
        wta wtaVar = this.C0;
        if (wtaVar.b && !wtaVar.a.M()) {
            return false;
        }
        return true;
    }

    @Override
    public final void o() {
        this.C0.a.setSearchFieldText("");
    }

    @Override
    public void setSearchFieldCaption(CharSequence charSequence) {
        this.C0.a.setSearchFieldCaption(charSequence);
    }

    @Override
    public void setSearchFieldHint(CharSequence charSequence) {
        this.C0.a.setSearchFieldHint(charSequence);
        setContentDescription(charSequence);
    }

    @Override
    public void setVisibility(int i) {
        boolean z;
        wta wtaVar = this.C0;
        if (wtaVar != null && i != 4) {
            boolean z2 = false;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            qta qtaVar = wtaVar.a;
            if (wtaVar.isLaidOut() && qtaVar.N() && (!wtaVar.b || (qtaVar.M() && qtaVar.getActionModeFactor() > 0.0f))) {
                z2 = true;
            }
            Y(z, z2);
            return;
        }
        super.setVisibility(i);
    }

    @Override
    public final boolean v() {
        return this.D0;
    }

    @Override
    public final boolean w() {
        return this.C0.a.N;
    }

    @Override
    public final boolean x() {
        return this.C0.a.N;
    }
}
