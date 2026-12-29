package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class vuf implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final byte a;
    public final i8f b;

    public vuf(i8f i8fVar, byte b) {
        this.a = b;
        this.b = i8fVar;
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        i8f i8fVar = this.b;
        switch (b) {
            case 0:
                gvf gvfVar = (gvf) i8fVar;
                Runnable runnable = gvfVar.N;
                if (z && gvfVar.M && (editTextBoldCursor = gvfVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    gvfVar.L.post(runnable);
                    return;
                }
                return;
            default:
                xvf xvfVar = (xvf) i8fVar;
                if (z) {
                    wvf wvfVar = xvfVar.Y;
                    if (xvfVar.X && (editTextBoldCursor2 = xvfVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(wvfVar);
                        xvfVar.h.post(wvfVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
