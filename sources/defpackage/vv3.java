package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class vv3 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public vv3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                wv3 wv3Var = (wv3) callback;
                wv3Var.n = z;
                if (wv3Var.h) {
                    wv3Var.c();
                    return;
                }
                return;
            case 1:
                hw3 hw3Var = (hw3) callback;
                hw3Var.s = z;
                if (hw3Var.n) {
                    hw3Var.c();
                }
                hw3Var.a(z);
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
                    v8a v8aVar = (v8a) callback;
                    v8aVar.Z1 = true;
                    n96 n96Var = new n96(v8aVar.getContext(), 2);
                    n96Var.a = 1;
                    n96Var.p = (a.getCurrentActionBarHeight() + ul.m) - ul.M(1.0f);
                    ((l96) v8aVar.j1.getLayoutManager()).v0(n96Var);
                    return;
                }
                return;
        }
    }
}
