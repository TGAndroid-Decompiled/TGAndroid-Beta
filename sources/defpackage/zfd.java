package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zfd implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final byte a;
    public final ltc b;

    public zfd(ltc ltcVar, byte b) {
        this.a = b;
        this.b = ltcVar;
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        ltc ltcVar = this.b;
        switch (b) {
            case 0:
                kgd kgdVar = (kgd) ltcVar;
                Runnable runnable = kgdVar.N;
                if (z && kgdVar.M && (editTextBoldCursor = kgdVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    kgdVar.L.post(runnable);
                    return;
                }
                return;
            default:
                ahd ahdVar = (ahd) ltcVar;
                if (z) {
                    z5d z5dVar = ahdVar.Y;
                    if (ahdVar.X && (editTextBoldCursor2 = ahdVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(z5dVar);
                        ahdVar.h.post(z5dVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
