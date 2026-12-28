package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class u implements ktf {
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
                eke ekeVar = (eke) themeEditorView.e.get(i);
                int v0 = aje.v0(ekeVar.i, ekeVar.e, false);
                ekeVar.h = v0;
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
        zie zieVar = this.a.o;
        aje.dm.delete(aje.ye);
        aje.dm.delete(aje.ze);
        aje.dm.delete(aje.Ae);
        aje.dm.delete(aje.Be);
        aje.dm.delete(aje.Ce);
        aje.e0 = null;
        zieVar.v(null);
        if (bitmap != null) {
            aje.c0 = new BitmapDrawable(bitmap);
            aje.w1(zieVar, false, false, false);
            int[] q = nm.q(aje.c0);
            int i = q[0];
            aje.Z = i;
            aje.W = i;
            int i2 = q[1];
            aje.a0 = i2;
            aje.Y = i2;
            aje.h();
            aje.g(aje.b0);
            yv7.e().k(yv7.I4, new Object[0]);
            return;
        }
        aje.c0 = null;
        aje.b0 = null;
        aje.w1(zieVar, false, false, false);
        aje.t1(true);
    }
}
