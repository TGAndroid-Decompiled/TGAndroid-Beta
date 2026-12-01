package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class t implements g1d {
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
                cub cubVar = (cub) themeEditorView.e.get(i);
                int w0 = ctb.w0(cubVar.i, cubVar.e, false);
                cubVar.h = w0;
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
        btb btbVar = this.a.o;
        ctb.lm.delete(ctb.Ee);
        ctb.lm.delete(ctb.Fe);
        ctb.lm.delete(ctb.Ge);
        ctb.lm.delete(ctb.He);
        ctb.lm.delete(ctb.Ie);
        ctb.g0 = null;
        btbVar.v(null);
        if (bitmap != null) {
            ctb.e0 = new BitmapDrawable(bitmap);
            ctb.v1(btbVar, false, false, false);
            int[] q = gl.q(ctb.e0);
            int i = q[0];
            ctb.b0 = i;
            ctb.W = i;
            int i2 = q[1];
            ctb.c0 = i2;
            ctb.a0 = i2;
            ctb.h();
            ctb.g(ctb.d0);
            nr7.e().k(nr7.C4, new Object[0]);
            return;
        }
        ctb.e0 = null;
        ctb.d0 = null;
        ctb.v1(btbVar, false, false, false);
        ctb.s1(true);
    }
}
