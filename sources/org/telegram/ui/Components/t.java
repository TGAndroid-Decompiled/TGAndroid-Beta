package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class t implements g2d {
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
                xub xubVar = (xub) themeEditorView.e.get(i);
                int w0 = xtb.w0(xubVar.i, xubVar.e, false);
                xubVar.h = w0;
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
        wtb wtbVar = this.a.o;
        xtb.lm.delete(xtb.Ee);
        xtb.lm.delete(xtb.Fe);
        xtb.lm.delete(xtb.Ge);
        xtb.lm.delete(xtb.He);
        xtb.lm.delete(xtb.Ie);
        xtb.g0 = null;
        wtbVar.v(null);
        if (bitmap != null) {
            xtb.e0 = new BitmapDrawable(bitmap);
            xtb.v1(wtbVar, false, false, false);
            int[] q = ol.q(xtb.e0);
            int i = q[0];
            xtb.b0 = i;
            xtb.W = i;
            int i2 = q[1];
            xtb.c0 = i2;
            xtb.a0 = i2;
            xtb.h();
            xtb.g(xtb.d0);
            es7.e().k(es7.C4, new Object[0]);
            return;
        }
        xtb.e0 = null;
        xtb.d0 = null;
        xtb.v1(wtbVar, false, false, false);
        xtb.s1(true);
    }
}
