package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class u implements jid {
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
                h8c h8cVar = (h8c) themeEditorView.e.get(i);
                int v0 = d7c.v0(h8cVar.i, h8cVar.e, false);
                h8cVar.h = v0;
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
        c7c c7cVar = this.a.o;
        d7c.dm.delete(d7c.ye);
        d7c.dm.delete(d7c.ze);
        d7c.dm.delete(d7c.Ae);
        d7c.dm.delete(d7c.Be);
        d7c.dm.delete(d7c.Ce);
        d7c.e0 = null;
        c7cVar.v(null);
        if (bitmap != null) {
            d7c.c0 = new BitmapDrawable(bitmap);
            d7c.w1(c7cVar, false, false, false);
            int[] q = cn.q(d7c.c0);
            int i = q[0];
            d7c.Z = i;
            d7c.W = i;
            int i2 = q[1];
            d7c.a0 = i2;
            d7c.Y = i2;
            d7c.h();
            d7c.g(d7c.b0);
            v28.e().k(v28.I4, new Object[0]);
            return;
        }
        d7c.c0 = null;
        d7c.b0 = null;
        d7c.w1(c7cVar, false, false, false);
        d7c.t1(true);
    }
}
