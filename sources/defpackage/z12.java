package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;
public final class z12 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final e c;
    public final w22 d;

    public z12(w22 w22Var, e eVar) {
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
        ule uleVar = w22Var.a;
        vo voVar = w22Var.D0;
        y12 y12Var = w22Var.b2;
        int i2 = w22Var.Q2;
        vo voVar2 = w22Var.E0;
        if (this.b != TextUtils.isEmpty(editable)) {
            k22 k22Var = w22Var.K1;
            if (k22Var != null) {
                k22Var.O(k22Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z4 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            oz3.l(editable, y12Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        w22Var.P0 = codePointCount;
        fo0 fo0Var = w22Var.y0;
        if (codePointCount > 0) {
            z = true;
        } else {
            z = false;
        }
        fo0Var.a(z, true);
        int i3 = w22Var.O0;
        if (i3 > 0 && (i = i3 - w22Var.P0) <= 100) {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            String E = fj6.E(j, ',');
            if (voVar2.getVisibility() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            voVar2.c(E, z3, true);
            if (voVar2.getVisibility() != 0) {
                voVar2.setVisibility(0);
                voVar2.setAlpha(0.0f);
                voVar2.setScaleX(0.5f);
                voVar2.setScaleY(0.5f);
            }
            voVar2.animate().setListener(null).cancel();
            voVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                ane.U(voVar2, yle.j7, uleVar);
                z2 = false;
            } else {
                ane.U(voVar2, yle.s6, uleVar);
                z2 = true;
            }
            voVar.c(fj6.E(j, ','), false, true);
            voVar.setAlpha(1.0f);
        } else {
            voVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new sz0(this, (byte) 16));
            voVar.setAlpha(0.0f);
            z2 = true;
        }
        if (w22Var.g2 != z2) {
            w22Var.g2 = z2;
            w22Var.U1.invalidate();
        }
        if (!w22Var.l3 && !mk7.w1(i2).R3() && !t9f.h(i2).p() && w22Var.P0 > mk7.w1(i2).r4.y1.f() && w22Var.P0 < mk7.w1(i2).r4.z1.f()) {
            w22Var.l3 = true;
            w22Var.b1(this.c);
        }
        if (w22Var.k1) {
            if (y12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(y12Var.getText().toString().trim())) {
                z4 = true;
            }
            w22Var.Z0(z4);
        }
        w22Var.O(true);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        w22 w22Var = this.d;
        if (w22Var.J4 == null) {
            w22Var.T();
        }
        if (w22Var.J4.getAdapter() != null) {
            w22Var.J4.setReversed(true);
            w22Var.J4.getAdapter().U(charSequence, w22Var.b2.getEditText().getSelectionStart(), null, false, false);
            w22Var.l1();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
