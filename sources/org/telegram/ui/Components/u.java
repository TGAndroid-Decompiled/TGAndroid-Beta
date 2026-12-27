package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class u implements z2f {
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
                ssd ssdVar = (ssd) themeEditorView.e.get(i);
                int v0 = ord.v0(ssdVar.i, ssdVar.e, false);
                ssdVar.h = v0;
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
        nrd nrdVar = this.a.o;
        ord.dm.delete(ord.ye);
        ord.dm.delete(ord.ze);
        ord.dm.delete(ord.Ae);
        ord.dm.delete(ord.Be);
        ord.dm.delete(ord.Ce);
        ord.e0 = null;
        nrdVar.v(null);
        if (bitmap != null) {
            ord.c0 = new BitmapDrawable(bitmap);
            ord.w1(nrdVar, false, false, false);
            int[] q = an.q(ord.c0);
            int i = q[0];
            ord.Z = i;
            ord.W = i;
            int i2 = q[1];
            ord.a0 = i2;
            ord.Y = i2;
            ord.h();
            ord.g(ord.b0);
            e38.e().k(e38.I4, new Object[0]);
            return;
        }
        ord.c0 = null;
        ord.b0 = null;
        ord.w1(nrdVar, false, false, false);
        ord.t1(true);
    }
}
