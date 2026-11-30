package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class t implements d0d {
    public final ThemeEditorView a;

    public t(ThemeEditorView themeEditorView) {
        this.a = themeEditorView;
    }

    @Override
    public final void a() {
        int i = 0;
        while (true) {
            ThemeEditorView themeEditorView = this.a;
            if (i < themeEditorView.e.size()) {
                xsb xsbVar = (xsb) themeEditorView.e.get(i);
                int w0 = xrb.w0(xsbVar.i, xsbVar.e, false);
                xsbVar.h = w0;
                if (i == 0) {
                    themeEditorView.n.l1.c(w0);
                }
                i++;
            } else {
                ThemeEditorView.EditorAlert editorAlert = themeEditorView.n;
                int i2 = ThemeEditorView.EditorAlert.G1;
                editorAlert.G0(true);
                return;
            }
        }
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        wrb wrbVar = this.a.o;
        xrb.lm.delete(xrb.Ee);
        xrb.lm.delete(xrb.Fe);
        xrb.lm.delete(xrb.Ge);
        xrb.lm.delete(xrb.He);
        xrb.lm.delete(xrb.Ie);
        xrb.g0 = null;
        wrbVar.v(null);
        if (bitmap != null) {
            xrb.e0 = new BitmapDrawable(bitmap);
            xrb.v1(wrbVar, false, false, false);
            int[] q = hl.q(xrb.e0);
            int i = q[0];
            xrb.b0 = i;
            xrb.W = i;
            int i2 = q[1];
            xrb.c0 = i2;
            xrb.a0 = i2;
            xrb.h();
            xrb.g(xrb.d0);
            lq7.e().k(lq7.C4, new Object[0]);
            return;
        }
        xrb.e0 = null;
        xrb.d0 = null;
        xrb.v1(wrbVar, false, false, false);
        xrb.s1(true);
    }
}
