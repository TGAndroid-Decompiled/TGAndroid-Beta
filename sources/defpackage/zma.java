package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class zma implements TextWatcher {
    public final byte a;
    public final una b;

    public zma(una unaVar, byte b) {
        this.a = b;
        this.b = unaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                bm.f3(new afa(this, (byte) 4));
                return;
            default:
                una unaVar = this.b;
                mna mnaVar = unaVar.B1;
                xcb xcbVar = unaVar.H1;
                pu4 pu4Var = unaVar.p2;
                if (!TextUtils.isEmpty(pu4Var.r.getText())) {
                    unaVar.y0(false);
                }
                if (unaVar.r2) {
                    String obj = pu4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (xcbVar != null) {
                            xcbVar.d.setText(ii6.M0(2131747813, null));
                        }
                    } else if (unaVar.w1.getAdapter() != mnaVar) {
                        int C0 = unaVar.C0();
                        xcbVar.d.setText(ii6.M0(2131747813, null));
                        xcbVar.e(false, true);
                        unaVar.y0(false);
                        mnaVar.f();
                        if (C0 > 0) {
                            unaVar.y1.g1(0, -C0);
                        }
                    }
                    rna rnaVar = unaVar.D1;
                    if (rnaVar != null) {
                        rnaVar.E(obj);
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
