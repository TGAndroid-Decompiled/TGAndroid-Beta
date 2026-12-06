package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class xt0 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;

    public xt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        vb7 vb7Var;
        lba lbaVar;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                au0 au0Var = ((eu0) obj).W;
                if (z) {
                    f = 1.0f;
                }
                au0Var.b(f, f, true);
                return;
            case 1:
                au0 au0Var2 = ((pk1) obj).K0;
                if (z) {
                    f = 1.0f;
                }
                au0Var2.b(f, f, true);
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((lo2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    return;
                }
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((no2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    return;
                }
                return;
            case 4:
                ja2 ja2Var = (ja2) obj;
                if (z) {
                    ja2Var.L(true);
                    Runnable runnable = ja2Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                ja2Var.K();
                return;
            case 5:
                xl3 xl3Var = (xl3) obj;
                if (z) {
                    xl3Var.Z.b(true);
                    return;
                }
                return;
            case 6:
                im6 im6Var = ((vj6) obj).a0;
                if (z) {
                    im6Var.c.setEditText((EditText) view);
                    im6Var.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 7:
                x08 x08Var = (x08) obj;
                if (z) {
                    f = 1.0f;
                }
                x08Var.b(f, f, true);
                return;
            case 8:
                x08 x08Var2 = ((dk6) obj).y;
                if (z) {
                    f = 1.0f;
                }
                x08Var2.b(f, f, true);
                return;
            case 9:
                x08 x08Var3 = ((kk6) obj).b;
                if (z) {
                    f = 1.0f;
                }
                x08Var3.b(f, f, true);
                return;
            case 10:
                im6 im6Var2 = ((nk6) obj).E;
                if (z) {
                    im6Var2.c.setEditText((EditText) view);
                    im6Var2.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 11:
                x08 x08Var4 = ((xk6) obj).a;
                if (z) {
                    f = 1.0f;
                }
                x08Var4.b(f, f, true);
                return;
            case 12:
                im6 im6Var3 = ((ll6) obj).v0;
                if (z) {
                    im6Var3.c.setEditText((EditText) view);
                    im6Var3.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 13:
                x08 x08Var5 = ((hm6) obj).e;
                if (z) {
                    f = 1.0f;
                }
                x08Var5.b(f, f, true);
                return;
            case 14:
                ((vb7) obj).k1.c(z, !TextUtils.isEmpty(vb7Var.l1.getText()));
                return;
            case 15:
                rr7 rr7Var = (rr7) obj;
                if (z && rr7Var.E != null) {
                    rr7Var.N1(true);
                    rr7Var.E.setCloseButtonVisible(true);
                    if (!rr7Var.E.r.isFocused()) {
                        rr7Var.E.r.requestFocus();
                    }
                    ul.G3(rr7Var.E.r);
                    return;
                }
                return;
            case 16:
                x08 x08Var6 = ((PasscodeActivity) obj).f;
                if (z) {
                    f = 1.0f;
                }
                x08Var6.b(f, f, true);
                return;
            case 17:
                ((kt9) obj).o(z);
                return;
            case 18:
                ((lba) obj).h1.c(z, !TextUtils.isEmpty(lbaVar.i1.getText()));
                return;
            case 19:
                atb atbVar = ((syb) obj).d;
                if (z) {
                    atbVar.setText(ul.U2(fg6.M0(2131743779, null)));
                    return;
                } else {
                    atbVar.setText(ul.U2(fg6.M0(2131743780, null)));
                    return;
                }
            case 20:
                x08 x08Var7 = ((TwoStepVerificationActivity) obj).w;
                if (z) {
                    f = 1.0f;
                }
                x08Var7.b(f, f, true);
                return;
            default:
                i3d i3dVar = (i3d) obj;
                if (z) {
                    i3dVar.setError(false);
                    i3dVar.e();
                    String lowerCase = i3dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        i3dVar.a();
                    } else {
                        i3dVar.f(lowerCase);
                    }
                } else {
                    i3dVar.a();
                    if (!i3dVar.w && !i3dVar.b()) {
                        i3dVar.setError(true);
                    }
                }
                i3dVar.d();
                return;
        }
    }
}
