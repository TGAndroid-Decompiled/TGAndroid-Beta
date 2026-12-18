package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class zua implements TextWatcher {
    public final byte a;
    public final tva b;

    public zua(tva tvaVar, byte b) {
        this.a = b;
        this.b = tvaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                cm.f3(new cla(this, (byte) 9));
                return;
            default:
                tva tvaVar = this.b;
                mva mvaVar = tvaVar.E1;
                rkb rkbVar = tvaVar.K1;
                ky4 ky4Var = tvaVar.s2;
                if (!TextUtils.isEmpty(ky4Var.r.getText())) {
                    tvaVar.x0(false);
                }
                if (tvaVar.u2) {
                    String obj = ky4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (rkbVar != null) {
                            rkbVar.d.setText(on6.M0(2131747777, null));
                        }
                    } else if (tvaVar.z1.getAdapter() != mvaVar) {
                        int C0 = tvaVar.C0();
                        rkbVar.d.setText(on6.M0(2131747777, null));
                        rkbVar.e(false, true);
                        tvaVar.x0(false);
                        mvaVar.f();
                        if (C0 > 0) {
                            tvaVar.B1.g1(0, -C0);
                        }
                    }
                    qva qvaVar = tvaVar.G1;
                    if (qvaVar != null) {
                        qvaVar.E(obj);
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
