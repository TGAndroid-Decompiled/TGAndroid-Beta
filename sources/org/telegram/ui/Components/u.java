package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class u implements y4g {
    public final ThemeEditorView a;

    public u(ThemeEditorView themeEditorView) {
        this.a = themeEditorView;
    }

    @Override
    public final void a() {
        int i = 0;
        while (true) {
            ThemeEditorView themeEditorView = this.a;
            if (i < themeEditorView.e.size()) {
                dwe dweVar = (dwe) themeEditorView.e.get(i);
                int v0 = ave.v0(dweVar.i, dweVar.e, false);
                dweVar.h = v0;
                if (i == 0) {
                    themeEditorView.n.k1.c(v0);
                }
                i++;
            } else {
                ThemeEditorView.EditorAlert editorAlert = themeEditorView.n;
                int i2 = ThemeEditorView.EditorAlert.F1;
                editorAlert.A0(true);
                return;
            }
        }
    }

    @Override
    public final void h(File file, Bitmap bitmap, boolean z) {
        zue zueVar = this.a.o;
        ave.dm.delete(ave.ye);
        ave.dm.delete(ave.ze);
        ave.dm.delete(ave.Ae);
        ave.dm.delete(ave.Be);
        ave.dm.delete(ave.Ce);
        ave.e0 = null;
        zueVar.v(null);
        if (bitmap != null) {
            ave.c0 = new BitmapDrawable(bitmap);
            ave.w1(zueVar, false, false, false);
            int[] q = pm.q(ave.c0);
            int i = q[0];
            ave.Z = i;
            ave.W = i;
            int i2 = q[1];
            ave.a0 = i2;
            ave.Y = i2;
            ave.h();
            ave.g(ave.b0);
            ws7.e().k(ws7.I4, new Object[0]);
            return;
        }
        ave.c0 = null;
        ave.b0 = null;
        ave.w1(zueVar, false, false, false);
        ave.t1(true);
    }
}
