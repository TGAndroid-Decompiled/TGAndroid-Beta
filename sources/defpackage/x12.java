package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;
public final class x12 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final e c;
    public final w22 d;

    public x12(w22 w22Var, e eVar) {
        this.d = w22Var;
        this.c = eVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        w22 w22Var = this.d;
        hvb hvbVar = w22Var.a;
        vn vnVar = w22Var.A0;
        w12 w12Var = w22Var.Y1;
        int i2 = w22Var.N2;
        vn vnVar2 = w22Var.B0;
        if (this.b != TextUtils.isEmpty(editable)) {
            k22 k22Var = w22Var.H1;
            if (k22Var != null) {
                k22Var.P(k22Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z4 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            ux3.l(editable, w12Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        w22Var.M0 = codePointCount;
        dn0 dn0Var = w22Var.v0;
        if (codePointCount > 0) {
            z = true;
        } else {
            z = false;
        }
        dn0Var.a(z, true);
        int i3 = w22Var.L0;
        if (i3 > 0 && (i = i3 - w22Var.M0) <= 100) {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            String E = ag6.E(j, ',');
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
                jwb.U(vnVar2, lvb.p7, hvbVar);
                z2 = false;
            } else {
                jwb.U(vnVar2, lvb.y6, hvbVar);
                z2 = true;
            }
            vnVar.c(ag6.E(j, ','), false, true);
            vnVar.setAlpha(1.0f);
        } else {
            vnVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new a91(this, (byte) 14));
            vnVar.setAlpha(0.0f);
            z2 = true;
        }
        if (w22Var.d2 != z2) {
            w22Var.d2 = z2;
            w22Var.R1.invalidate();
        }
        if (!w22Var.i3 && !kh7.s1(i2).N3() && !nic.h(i2).p() && w22Var.M0 > kh7.s1(i2).n4.r1.f() && w22Var.M0 < kh7.s1(i2).n4.s1.f()) {
            w22Var.i3 = true;
            w22Var.b1(this.c);
        }
        if (w22Var.h1) {
            if (w12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(w12Var.getText().toString().trim())) {
                z4 = true;
            }
            w22Var.Z0(z4);
        }
        w22Var.P(true);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        w22 w22Var = this.d;
        if (w22Var.G4 == null) {
            w22Var.U();
        }
        if (w22Var.G4.getAdapter() != null) {
            w22Var.G4.setReversed(true);
            w22Var.G4.getAdapter().U(charSequence, w22Var.Y1.getEditText().getSelectionStart(), null, false, false);
            w22Var.l1();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
