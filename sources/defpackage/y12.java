package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;
public final class y12 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final e c;
    public final x22 d;

    public y12(x22 x22Var, e eVar) {
        this.d = x22Var;
        this.c = eVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        x22 x22Var = this.d;
        stb stbVar = x22Var.a;
        vn vnVar = x22Var.A0;
        x12 x12Var = x22Var.Y1;
        int i2 = x22Var.N2;
        vn vnVar2 = x22Var.B0;
        if (this.b != TextUtils.isEmpty(editable)) {
            l22 l22Var = x22Var.H1;
            if (l22Var != null) {
                l22Var.P(l22Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z4 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            tx3.l(editable, x12Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        x22Var.M0 = codePointCount;
        dn0 dn0Var = x22Var.v0;
        if (codePointCount > 0) {
            z = true;
        } else {
            z = false;
        }
        dn0Var.a(z, true);
        int i3 = x22Var.L0;
        if (i3 > 0 && (i = i3 - x22Var.M0) <= 100) {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            String E = qf6.E(j, ',');
            if (vnVar2.getVisibility() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            vnVar2.c(E, z3, true);
            if (vnVar2.getVisibility() != 0) {
                vnVar2.setVisibility(0);
                vnVar2.setAlpha(0.0f);
                vnVar2.setScaleX(0.5f);
                vnVar2.setScaleY(0.5f);
            }
            vnVar2.animate().setListener(null).cancel();
            vnVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                uub.U(vnVar2, wtb.p7, stbVar);
                z2 = false;
            } else {
                uub.U(vnVar2, wtb.y6, stbVar);
                z2 = true;
            }
            vnVar.c(qf6.E(j, ','), false, true);
            vnVar.setAlpha(1.0f);
        } else {
            vnVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new a91(this, (byte) 14));
            vnVar.setAlpha(0.0f);
            z2 = true;
        }
        if (x22Var.d2 != z2) {
            x22Var.d2 = z2;
            x22Var.R1.invalidate();
        }
        if (!x22Var.i3 && !ah7.s1(i2).N3() && !ygc.h(i2).p() && x22Var.M0 > ah7.s1(i2).n4.q1.f() && x22Var.M0 < ah7.s1(i2).n4.r1.f()) {
            x22Var.i3 = true;
            x22Var.b1(this.c);
        }
        if (x22Var.h1) {
            if (x12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(x12Var.getText().toString().trim())) {
                z4 = true;
            }
            x22Var.Z0(z4);
        }
        x22Var.P(true);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        x22 x22Var = this.d;
        if (x22Var.G4 == null) {
            x22Var.U();
        }
        if (x22Var.G4.getAdapter() != null) {
            x22Var.G4.setReversed(true);
            x22Var.G4.getAdapter().U(charSequence, x22Var.Y1.getEditText().getSelectionStart(), null, false, false);
            x22Var.l1();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
