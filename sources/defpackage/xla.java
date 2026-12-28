package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class xla implements TextWatcher {
    public final byte a;
    public final rma b;

    public xla(rma rmaVar, byte b) {
        this.a = b;
        this.b = rmaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                nm.h3(new i7a(this, (byte) 16));
                return;
            default:
                rma rmaVar = this.b;
                kma kmaVar = rmaVar.E1;
                zab zabVar = rmaVar.K1;
                iv4 iv4Var = rmaVar.s2;
                if (!TextUtils.isEmpty(iv4Var.r.getText())) {
                    rmaVar.z0(false);
                }
                if (rmaVar.u2) {
                    String obj = iv4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (zabVar != null) {
                            zabVar.d.setText(ki6.M0(2131747736, null));
                        }
                    } else if (rmaVar.z1.getAdapter() != kmaVar) {
                        int D0 = rmaVar.D0();
                        zabVar.d.setText(ki6.M0(2131747736, null));
                        zabVar.e(false, true);
                        rmaVar.z0(false);
                        kmaVar.f();
                        if (D0 > 0) {
                            rmaVar.B1.g1(0, -D0);
                        }
                    }
                    oma omaVar = rmaVar.G1;
                    if (omaVar != null) {
                        omaVar.E(obj);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
