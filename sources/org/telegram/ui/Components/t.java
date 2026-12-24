package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class t implements cad {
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
                t1c t1cVar = (t1c) themeEditorView.e.get(i);
                int v0 = p0c.v0(t1cVar.i, t1cVar.e, false);
                t1cVar.h = v0;
                if (i == 0) {
                    themeEditorView.n.h1.c(v0);
                }
                i++;
            } else {
                ThemeEditorView.EditorAlert editorAlert = themeEditorView.n;
                int i2 = ThemeEditorView.EditorAlert.C1;
                editorAlert.B0(true);
                return;
            }
        }
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        o0c o0cVar = this.a.o;
        p0c.dm.delete(p0c.ye);
        p0c.dm.delete(p0c.ze);
        p0c.dm.delete(p0c.Ae);
        p0c.dm.delete(p0c.Be);
        p0c.dm.delete(p0c.Ce);
        p0c.e0 = null;
        o0cVar.v(null);
        if (bitmap != null) {
            p0c.c0 = new BitmapDrawable(bitmap);
            p0c.v1(o0cVar, false, false, false);
            int[] q = bm.q(p0c.c0);
            int i = q[0];
            p0c.Z = i;
            p0c.W = i;
            int i2 = q[1];
            p0c.a0 = i2;
            p0c.Y = i2;
            p0c.h();
            p0c.g(p0c.b0);
            xw7.e().k(xw7.H4, new Object[0]);
            return;
        }
        p0c.c0 = null;
        p0c.b0 = null;
        p0c.v1(o0cVar, false, false, false);
        p0c.s1(true);
    }
}
