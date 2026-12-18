package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class u implements dhd {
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
                o7c o7cVar = (o7c) themeEditorView.e.get(i);
                int v0 = j6c.v0(o7cVar.i, o7cVar.e, false);
                o7cVar.h = v0;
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
    public final void b(File file, Bitmap bitmap, boolean z) {
        i6c i6cVar = this.a.o;
        j6c.dm.delete(j6c.ye);
        j6c.dm.delete(j6c.ze);
        j6c.dm.delete(j6c.Ae);
        j6c.dm.delete(j6c.Be);
        j6c.dm.delete(j6c.Ce);
        j6c.e0 = null;
        i6cVar.v(null);
        if (bitmap != null) {
            j6c.c0 = new BitmapDrawable(bitmap);
            j6c.v1(i6cVar, false, false, false);
            int[] q = cm.q(j6c.c0);
            int i = q[0];
            j6c.Z = i;
            j6c.W = i;
            int i2 = q[1];
            j6c.a0 = i2;
            j6c.Y = i2;
            j6c.h();
            j6c.g(j6c.b0);
            v18.e().k(v18.E4, new Object[0]);
            return;
        }
        j6c.c0 = null;
        j6c.b0 = null;
        j6c.v1(i6cVar, false, false, false);
        j6c.s1(true);
    }
}
