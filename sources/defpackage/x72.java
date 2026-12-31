package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
public final class x72 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final byte a;
    public final Object b;

    public x72(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalFocusChanged(View view, View view2) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b82) obj).w0();
                return;
            case 1:
                w97 w97Var = (w97) obj;
                if (!w97Var.w0 && (view2 instanceof EditText)) {
                    pm.x1(w97Var.V);
                    pm.i3(new i97(w97Var, (EditText) view2, (byte) 0), 200L);
                    return;
                }
                return;
            case 2:
                ((zk9) obj).J0();
                return;
            case 3:
                om9 om9Var = (om9) obj;
                if (view2 != null && om9Var.I(view2) != null) {
                    z = true;
                }
                om9Var.l3 = z;
                if (view2 instanceof gk9) {
                    om9Var.W3 = (gk9) view2;
                    return;
                }
                return;
            default:
                tp9 tp9Var = (tp9) obj;
                tp9Var.z();
                vp9 vp9Var = tp9Var.w;
                if (vp9Var != null) {
                    vp9Var.invalidate();
                    return;
                }
                return;
        }
    }
}
