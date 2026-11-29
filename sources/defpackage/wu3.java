package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class wu3 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public wu3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                xu3 xu3Var = (xu3) callback;
                xu3Var.n = z;
                if (xu3Var.h) {
                    xu3Var.c();
                    return;
                }
                return;
            case 1:
                iv3 iv3Var = (iv3) callback;
                iv3Var.s = z;
                if (iv3Var.n) {
                    iv3Var.c();
                }
                iv3Var.a(z);
                return;
            case 2:
                SearchView searchView = (SearchView) callback;
                View.OnFocusChangeListener onFocusChangeListener = searchView.e0;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(searchView, z);
                    return;
                }
                return;
            default:
                if (z) {
                    k4a k4aVar = (k4a) callback;
                    k4aVar.d2 = true;
                    x66 x66Var = new x66(k4aVar.getContext(), 2);
                    x66Var.a = 1;
                    x66Var.p = (a.getCurrentActionBarHeight() + hm.m) - hm.L(1.0f);
                    ((v66) k4aVar.n1.getLayoutManager()).v0(x66Var);
                    return;
                }
                return;
        }
    }
}
