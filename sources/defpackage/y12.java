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
    public final v22 d;

    public y12(v22 v22Var, e eVar) {
        this.d = v22Var;
        this.c = eVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        v22 v22Var = this.d;
        wie wieVar = v22Var.a;
        vo voVar = v22Var.D0;
        x12 x12Var = v22Var.b2;
        int i2 = v22Var.Q2;
        vo voVar2 = v22Var.E0;
        if (this.b != TextUtils.isEmpty(editable)) {
            j22 j22Var = v22Var.K1;
            if (j22Var != null) {
                j22Var.O(j22Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z4 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            nz3.l(editable, x12Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        v22Var.P0 = codePointCount;
        fo0 fo0Var = v22Var.y0;
        if (codePointCount > 0) {
            z = true;
        } else {
            z = false;
        }
        fo0Var.a(z, true);
        int i3 = v22Var.O0;
        if (i3 > 0 && (i = i3 - v22Var.P0) <= 100) {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            String E = ki6.E(j, ',');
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
                cke.U(voVar2, aje.j7, wieVar);
                z2 = false;
            } else {
                cke.U(voVar2, aje.s6, wieVar);
                z2 = true;
            }
            voVar.c(ki6.E(j, ','), false, true);
            voVar.setAlpha(1.0f);
        } else {
            voVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new sz0(this, (byte) 16));
            voVar.setAlpha(0.0f);
            z2 = true;
        }
        if (v22Var.g2 != z2) {
            v22Var.g2 = z2;
            v22Var.U1.invalidate();
        }
        if (!v22Var.l3 && !gj7.w1(i2).T3() && !b6f.h(i2).p() && v22Var.P0 > gj7.w1(i2).r4.w1.f() && v22Var.P0 < gj7.w1(i2).r4.x1.f()) {
            v22Var.l3 = true;
            v22Var.b1(this.c);
        }
        if (v22Var.k1) {
            if (x12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(x12Var.getText().toString().trim())) {
                z4 = true;
            }
            v22Var.Z0(z4);
        }
        v22Var.O(true);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        v22 v22Var = this.d;
        if (v22Var.J4 == null) {
            v22Var.T();
        }
        if (v22Var.J4.getAdapter() != null) {
            v22Var.J4.setReversed(true);
            v22Var.J4.getAdapter().U(charSequence, v22Var.b2.getEditText().getSelectionStart(), null, false, false);
            v22Var.l1();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
