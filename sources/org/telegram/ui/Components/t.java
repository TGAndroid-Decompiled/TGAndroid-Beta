package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class t implements y4d {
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
                nxb nxbVar = (nxb) themeEditorView.e.get(i);
                int x0 = nwb.x0(nxbVar.i, nxbVar.e, false);
                nxbVar.h = x0;
                if (i == 0) {
                    themeEditorView.n.h1.c(x0);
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
        mwb mwbVar = this.a.o;
        nwb.jm.delete(nwb.Ee);
        nwb.jm.delete(nwb.Fe);
        nwb.jm.delete(nwb.Ge);
        nwb.jm.delete(nwb.He);
        nwb.jm.delete(nwb.Ie);
        nwb.g0 = null;
        mwbVar.v(null);
        if (bitmap != null) {
            nwb.e0 = new BitmapDrawable(bitmap);
            nwb.x1(mwbVar, false, false, false);
            int[] q = bm.q(nwb.e0);
            int i = q[0];
            nwb.b0 = i;
            nwb.W = i;
            int i2 = q[1];
            nwb.c0 = i2;
            nwb.a0 = i2;
            nwb.h();
            nwb.g(nwb.d0);
            dv7.e().k(dv7.E4, new Object[0]);
            return;
        }
        nwb.e0 = null;
        nwb.d0 = null;
        nwb.x1(mwbVar, false, false, false);
        nwb.u1(true);
    }
}
