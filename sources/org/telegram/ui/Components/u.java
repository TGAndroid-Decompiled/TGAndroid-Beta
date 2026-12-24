package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class u implements sjd {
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
                p9c p9cVar = (p9c) themeEditorView.e.get(i);
                int v0 = l8c.v0(p9cVar.i, p9cVar.e, false);
                p9cVar.h = v0;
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
        k8c k8cVar = this.a.o;
        l8c.dm.delete(l8c.ye);
        l8c.dm.delete(l8c.ze);
        l8c.dm.delete(l8c.Ae);
        l8c.dm.delete(l8c.Be);
        l8c.dm.delete(l8c.Ce);
        l8c.e0 = null;
        k8cVar.v(null);
        if (bitmap != null) {
            l8c.c0 = new BitmapDrawable(bitmap);
            l8c.w1(k8cVar, false, false, false);
            int[] q = cn.q(l8c.c0);
            int i = q[0];
            l8c.Z = i;
            l8c.W = i;
            int i2 = q[1];
            l8c.a0 = i2;
            l8c.Y = i2;
            l8c.h();
            l8c.g(l8c.b0);
            j38.e().k(j38.I4, new Object[0]);
            return;
        }
        l8c.c0 = null;
        l8c.b0 = null;
        l8c.w1(k8cVar, false, false, false);
        l8c.t1(true);
    }
}
