package defpackage;

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;
public final class xv3 implements View.OnFocusChangeListener {
    public final byte a;
    public final KeyEvent.Callback b;

    public xv3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                yv3 yv3Var = (yv3) callback;
                yv3Var.n = z;
                if (yv3Var.h) {
                    yv3Var.c();
                    return;
                }
                return;
            case 1:
                jw3 jw3Var = (jw3) callback;
                jw3Var.s = z;
                if (jw3Var.n) {
                    jw3Var.c();
                }
                jw3Var.a(z);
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
                    i9a i9aVar = (i9a) callback;
                    i9aVar.Z1 = true;
                    ra6 ra6Var = new ra6(i9aVar.getContext(), 2);
                    ra6Var.a = 1;
                    ra6Var.p = (a.getCurrentActionBarHeight() + am.m) - am.M(1.0f);
                    ((pa6) i9aVar.j1.getLayoutManager()).v0(ra6Var);
                    return;
                }
                return;
        }
    }
}
