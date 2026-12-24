package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class zoa implements TextWatcher {
    public final byte a;
    public final tpa b;

    public zoa(tpa tpaVar, byte b) {
        this.a = b;
        this.b = tpaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                bm.g3(new jha(this, (byte) 3));
                return;
            default:
                tpa tpaVar = this.b;
                mpa mpaVar = tpaVar.B1;
                teb tebVar = tpaVar.H1;
                ou4 ou4Var = tpaVar.p2;
                if (!TextUtils.isEmpty(ou4Var.r.getText())) {
                    tpaVar.z0(false);
                }
                if (tpaVar.r2) {
                    String obj = ou4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (tebVar != null) {
                            tebVar.d.setText(wi6.M0(2131747764, null));
                        }
                    } else if (tpaVar.w1.getAdapter() != mpaVar) {
                        int D0 = tpaVar.D0();
                        tebVar.d.setText(wi6.M0(2131747764, null));
                        tebVar.e(false, true);
                        tpaVar.z0(false);
                        mpaVar.f();
                        if (D0 > 0) {
                            tpaVar.y1.g1(0, -D0);
                        }
                    }
                    qpa qpaVar = tpaVar.D1;
                    if (qpaVar != null) {
                        qpaVar.E(obj);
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
