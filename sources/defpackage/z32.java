package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;
public final class z32 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final e c;
    public final y42 d;

    public z32(y42 y42Var, e eVar) {
        this.d = y42Var;
        this.c = eVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        y42 y42Var = this.d;
        z6c z6cVar = y42Var.a;
        kp kpVar = y42Var.D0;
        y32 y32Var = y42Var.b2;
        int i2 = y42Var.Q2;
        kp kpVar2 = y42Var.E0;
        if (this.b != TextUtils.isEmpty(editable)) {
            m42 m42Var = y42Var.K1;
            if (m42Var != null) {
                m42Var.O(m42Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z4 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            s24.l(editable, y32Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        y42Var.P0 = codePointCount;
        ep0 ep0Var = y42Var.y0;
        if (codePointCount > 0) {
            z = true;
        } else {
            z = false;
        }
        ep0Var.a(z, true);
        int i3 = y42Var.O0;
        if (i3 > 0 && (i = i3 - y42Var.P0) <= 100) {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            String E = uo6.E(j, ',');
            if (kpVar2.getVisibility() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            kpVar2.c(E, z3, true);
            if (kpVar2.getVisibility() != 0) {
                kpVar2.setVisibility(0);
                kpVar2.setAlpha(0.0f);
                kpVar2.setScaleX(0.5f);
                kpVar2.setScaleY(0.5f);
            }
            kpVar2.animate().setListener(null).cancel();
            kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                f8c.U(kpVar2, d7c.j7, z6cVar);
                z2 = false;
            } else {
                f8c.U(kpVar2, d7c.s6, z6cVar);
                z2 = true;
            }
            kpVar.c(uo6.E(j, ','), false, true);
            kpVar.setAlpha(1.0f);
        } else {
            kpVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new p01(this, (byte) 17));
            kpVar.setAlpha(0.0f);
            z2 = true;
        }
        if (y42Var.g2 != z2) {
            y42Var.g2 = z2;
            y42Var.U1.invalidate();
        }
        if (!y42Var.l3 && !cq7.w1(i2).S3() && !yuc.h(i2).p() && y42Var.P0 > cq7.w1(i2).r4.v1.f() && y42Var.P0 < cq7.w1(i2).r4.w1.f()) {
            y42Var.l3 = true;
            y42Var.b1(this.c);
        }
        if (y42Var.k1) {
            if (y32Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(y32Var.getText().toString().trim())) {
                z4 = true;
            }
            y42Var.Z0(z4);
        }
        y42Var.O(true);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        y42 y42Var = this.d;
        if (y42Var.J4 == null) {
            y42Var.T();
        }
        if (y42Var.J4.getAdapter() != null) {
            y42Var.J4.setReversed(true);
            y42Var.J4.getAdapter().U(charSequence, y42Var.b2.getEditText().getSelectionStart(), null, false, false);
            y42Var.l1();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
