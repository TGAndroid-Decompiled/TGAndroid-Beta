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
                wub wubVar = (wub) themeEditorView.e.get(i);
                int w0 = wtb.w0(wubVar.i, wubVar.e, false);
                wubVar.h = w0;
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
        vtb vtbVar = this.a.o;
        wtb.lm.delete(wtb.Ee);
        wtb.lm.delete(wtb.Fe);
        wtb.lm.delete(wtb.Ge);
        wtb.lm.delete(wtb.He);
        wtb.lm.delete(wtb.Ie);
        wtb.g0 = null;
        vtbVar.v(null);
        if (bitmap != null) {
            wtb.e0 = new BitmapDrawable(bitmap);
            wtb.v1(vtbVar, false, false, false);
            int[] q = pl.q(wtb.e0);
            int i = q[0];
            wtb.b0 = i;
            wtb.W = i;
            int i2 = q[1];
            wtb.c0 = i2;
            wtb.a0 = i2;
            wtb.h();
            wtb.g(wtb.d0);
            es7.e().k(es7.C4, new Object[0]);
            return;
        }
        wtb.e0 = null;
        wtb.d0 = null;
        wtb.v1(vtbVar, false, false, false);
        wtb.s1(true);
    }
}
