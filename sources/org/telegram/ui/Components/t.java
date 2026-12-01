package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class t implements h1d {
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
                eub eubVar = (eub) themeEditorView.e.get(i);
                int w0 = etb.w0(eubVar.i, eubVar.e, false);
                eubVar.h = w0;
                if (i == 0) {
                    themeEditorView.n.h1.c(w0);
                }
                i++;
            } else {
                ThemeEditorView.EditorAlert editorAlert = themeEditorView.n;
                int i2 = ThemeEditorView.EditorAlert.C1;
                editorAlert.A0(true);
                return;
            }
        }
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        dtb dtbVar = this.a.o;
        etb.lm.delete(etb.Ee);
        etb.lm.delete(etb.Fe);
        etb.lm.delete(etb.Ge);
        etb.lm.delete(etb.He);
        etb.lm.delete(etb.Ie);
        etb.g0 = null;
        dtbVar.v(null);
        if (bitmap != null) {
            etb.e0 = new BitmapDrawable(bitmap);
            etb.v1(dtbVar, false, false, false);
            int[] q = gl.q(etb.e0);
            int i = q[0];
            etb.b0 = i;
            etb.W = i;
            int i2 = q[1];
            etb.c0 = i2;
            etb.a0 = i2;
            etb.h();
            etb.g(etb.d0);
            or7.e().k(or7.C4, new Object[0]);
            return;
        }
        etb.e0 = null;
        etb.d0 = null;
        etb.v1(dtbVar, false, false, false);
        etb.s1(true);
    }
}
