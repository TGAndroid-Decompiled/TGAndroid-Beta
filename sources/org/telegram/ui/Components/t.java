package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class t implements t6d {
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
                izb izbVar = (izb) themeEditorView.e.get(i);
                int v0 = eyb.v0(izbVar.i, izbVar.e, false);
                izbVar.h = v0;
                if (i == 0) {
                    themeEditorView.n.h1.c(v0);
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
        dyb dybVar = this.a.o;
        eyb.dm.delete(eyb.ye);
        eyb.dm.delete(eyb.ze);
        eyb.dm.delete(eyb.Ae);
        eyb.dm.delete(eyb.Be);
        eyb.dm.delete(eyb.Ce);
        eyb.e0 = null;
        dybVar.v(null);
        if (bitmap != null) {
            eyb.c0 = new BitmapDrawable(bitmap);
            eyb.v1(dybVar, false, false, false);
            int[] q = bm.q(eyb.c0);
            int i = q[0];
            eyb.Z = i;
            eyb.W = i;
            int i2 = q[1];
            eyb.a0 = i2;
            eyb.Y = i2;
            eyb.h();
            eyb.g(eyb.b0);
            sv7.e().k(sv7.E4, new Object[0]);
            return;
        }
        eyb.c0 = null;
        eyb.b0 = null;
        eyb.v1(dybVar, false, false, false);
        eyb.s1(true);
    }
}
