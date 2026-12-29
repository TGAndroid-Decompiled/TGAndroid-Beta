package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class u implements fxf {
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
                cne cneVar = (cne) themeEditorView.e.get(i);
                int v0 = yle.v0(cneVar.i, cneVar.e, false);
                cneVar.h = v0;
                if (i == 0) {
                    themeEditorView.n.k1.c(v0);
                }
                i++;
            } else {
                ThemeEditorView.EditorAlert editorAlert = themeEditorView.n;
                int i2 = ThemeEditorView.EditorAlert.F1;
                editorAlert.B0(true);
                return;
            }
        }
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        xle xleVar = this.a.o;
        yle.dm.delete(yle.ye);
        yle.dm.delete(yle.ze);
        yle.dm.delete(yle.Ae);
        yle.dm.delete(yle.Be);
        yle.dm.delete(yle.Ce);
        yle.e0 = null;
        xleVar.v(null);
        if (bitmap != null) {
            yle.c0 = new BitmapDrawable(bitmap);
            yle.w1(xleVar, false, false, false);
            int[] q = nm.q(yle.c0);
            int i = q[0];
            yle.Z = i;
            yle.W = i;
            int i2 = q[1];
            yle.a0 = i2;
            yle.Y = i2;
            yle.h();
            yle.g(yle.b0);
            ex7.e().k(ex7.I4, new Object[0]);
            return;
        }
        yle.c0 = null;
        yle.b0 = null;
        yle.w1(xleVar, false, false, false);
        yle.t1(true);
    }
}
