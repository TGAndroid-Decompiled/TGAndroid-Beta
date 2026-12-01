package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class t implements d1d {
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
                ztb ztbVar = (ztb) themeEditorView.e.get(i);
                int w0 = zsb.w0(ztbVar.i, ztbVar.e, false);
                ztbVar.h = w0;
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
        ysb ysbVar = this.a.o;
        zsb.lm.delete(zsb.Ee);
        zsb.lm.delete(zsb.Fe);
        zsb.lm.delete(zsb.Ge);
        zsb.lm.delete(zsb.He);
        zsb.lm.delete(zsb.Ie);
        zsb.g0 = null;
        ysbVar.v(null);
        if (bitmap != null) {
            zsb.e0 = new BitmapDrawable(bitmap);
            zsb.v1(ysbVar, false, false, false);
            int[] q = gl.q(zsb.e0);
            int i = q[0];
            zsb.b0 = i;
            zsb.W = i;
            int i2 = q[1];
            zsb.c0 = i2;
            zsb.a0 = i2;
            zsb.h();
            zsb.g(zsb.d0);
            kr7.e().k(kr7.C4, new Object[0]);
            return;
        }
        zsb.e0 = null;
        zsb.d0 = null;
        zsb.v1(ysbVar, false, false, false);
        zsb.s1(true);
    }
}
