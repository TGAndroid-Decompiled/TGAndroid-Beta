package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class t implements w3d {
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
                lwb lwbVar = (lwb) themeEditorView.e.get(i);
                int w0 = lvb.w0(lwbVar.i, lwbVar.e, false);
                lwbVar.h = w0;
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
        kvb kvbVar = this.a.o;
        lvb.lm.delete(lvb.Ee);
        lvb.lm.delete(lvb.Fe);
        lvb.lm.delete(lvb.Ge);
        lvb.lm.delete(lvb.He);
        lvb.lm.delete(lvb.Ie);
        lvb.g0 = null;
        kvbVar.v(null);
        if (bitmap != null) {
            lvb.e0 = new BitmapDrawable(bitmap);
            lvb.v1(kvbVar, false, false, false);
            int[] q = pl.q(lvb.e0);
            int i = q[0];
            lvb.b0 = i;
            lvb.W = i;
            int i2 = q[1];
            lvb.c0 = i2;
            lvb.a0 = i2;
            lvb.h();
            lvb.g(lvb.d0);
            rt7.e().k(rt7.E4, new Object[0]);
            return;
        }
        lvb.e0 = null;
        lvb.d0 = null;
        lvb.v1(kvbVar, false, false, false);
        lvb.s1(true);
    }
}
