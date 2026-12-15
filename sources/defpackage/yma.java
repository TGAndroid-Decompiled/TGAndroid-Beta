package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class yma implements TextWatcher {
    public final byte a;
    public final tna b;

    public yma(tna tnaVar, byte b) {
        this.a = b;
        this.b = tnaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                bm.f3(new zea(this, (byte) 4));
                return;
            default:
                tna tnaVar = this.b;
                lna lnaVar = tnaVar.B1;
                wcb wcbVar = tnaVar.H1;
                ou4 ou4Var = tnaVar.p2;
                if (!TextUtils.isEmpty(ou4Var.r.getText())) {
                    tnaVar.y0(false);
                }
                if (tnaVar.r2) {
                    String obj = ou4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (wcbVar != null) {
                            wcbVar.d.setText(hi6.M0(2131747813, null));
                        }
                    } else if (tnaVar.w1.getAdapter() != lnaVar) {
                        int C0 = tnaVar.C0();
                        wcbVar.d.setText(hi6.M0(2131747813, null));
                        wcbVar.e(false, true);
                        tnaVar.y0(false);
                        lnaVar.f();
                        if (C0 > 0) {
                            tnaVar.y1.g1(0, -C0);
                        }
                    }
                    qna qnaVar = tnaVar.D1;
                    if (qnaVar != null) {
                        qnaVar.E(obj);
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
