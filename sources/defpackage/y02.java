package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;
public final class y02 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final e c;
    public final s12 d;

    public y02(s12 s12Var, e eVar) {
        this.d = s12Var;
        this.c = eVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        s12 s12Var = this.d;
        in inVar = s12Var.t1;
        w02 w02Var = s12Var.M2;
        int i2 = s12Var.G3;
        in inVar2 = s12Var.u1;
        if (this.b != TextUtils.isEmpty(editable)) {
            k12 k12Var = s12Var.v2;
            if (k12Var != null) {
                k12Var.E(k12Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z4 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            bw3.l(editable, w02Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        s12Var.F1 = codePointCount;
        fm0 fm0Var = s12Var.o1;
        if (codePointCount > 0) {
            z = true;
        } else {
            z = false;
        }
        fm0Var.a(z, true);
        int i3 = s12Var.E1;
        if (i3 > 0 && (i = i3 - s12Var.F1) <= 100) {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            String E = xd6.E(j, ',');
            if (inVar2.getVisibility() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            inVar2.c(E, z3, true);
            if (inVar2.getVisibility() != 0) {
                inVar2.setVisibility(0);
                inVar2.setAlpha(0.0f);
                inVar2.setScaleX(0.5f);
                inVar2.setScaleY(0.5f);
            }
            inVar2.animate().setListener(null).cancel();
            inVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                vsb.U(inVar2, xrb.p7, s12Var.J0);
                z2 = false;
            } else {
                vsb.U(inVar2, xrb.y6, s12Var.J0);
                z2 = true;
            }
            inVar.c(xd6.E(j, ','), false, true);
            inVar.setAlpha(1.0f);
        } else {
            inVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new lb1(this, (byte) 12));
            inVar.setAlpha(0.0f);
            z2 = true;
        }
        if (s12Var.R2 != z2) {
            s12Var.R2 = z2;
            s12Var.F2.invalidate();
        }
        if (!s12Var.f4 && !ef7.s1(i2).M3() && !wec.h(i2).p() && s12Var.F1 > ef7.s1(i2).l4.p1.f() && s12Var.F1 < ef7.s1(i2).l4.q1.f()) {
            s12Var.f4 = true;
            s12Var.z1(this.c);
        }
        if (s12Var.W1) {
            if (w02Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(w02Var.getText().toString().trim())) {
                z4 = true;
            }
            s12Var.x1(z4);
        }
        s12Var.J0(true);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        s12 s12Var = this.d;
        if (s12Var.B4 == null) {
            s12Var.P0();
        }
        if (s12Var.B4.getAdapter() != null) {
            s12Var.B4.setReversed(true);
            s12Var.B4.getAdapter().U(charSequence, s12Var.M2.getEditText().getSelectionStart(), null, false, false);
            s12Var.F1();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
