package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class zv3 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public zv3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                aw3 aw3Var = (aw3) callback;
                aw3Var.n = z;
                if (aw3Var.h) {
                    aw3Var.c();
                    return;
                }
                return;
            case 1:
                lw3 lw3Var = (lw3) callback;
                lw3Var.s = z;
                if (lw3Var.n) {
                    lw3Var.c();
                }
                lw3Var.a(z);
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
                    q9a q9aVar = (q9a) callback;
                    q9aVar.Z1 = true;
                    ta6 ta6Var = new ta6(q9aVar.getContext(), 2);
                    ta6Var.a = 1;
                    ta6Var.p = (a.getCurrentActionBarHeight() + bm.m) - bm.M(1.0f);
                    ((ra6) q9aVar.j1.getLayoutManager()).v0(ta6Var);
                    return;
                }
                return;
        }
    }
}
