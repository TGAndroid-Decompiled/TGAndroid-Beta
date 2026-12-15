package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class t implements v6d {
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
                kzb kzbVar = (kzb) themeEditorView.e.get(i);
                int v0 = gyb.v0(kzbVar.i, kzbVar.e, false);
                kzbVar.h = v0;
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
        fyb fybVar = this.a.o;
        gyb.dm.delete(gyb.ye);
        gyb.dm.delete(gyb.ze);
        gyb.dm.delete(gyb.Ae);
        gyb.dm.delete(gyb.Be);
        gyb.dm.delete(gyb.Ce);
        gyb.e0 = null;
        fybVar.v(null);
        if (bitmap != null) {
            gyb.c0 = new BitmapDrawable(bitmap);
            gyb.v1(fybVar, false, false, false);
            int[] q = bm.q(gyb.c0);
            int i = q[0];
            gyb.Z = i;
            gyb.W = i;
            int i2 = q[1];
            gyb.a0 = i2;
            gyb.Y = i2;
            gyb.h();
            gyb.g(gyb.b0);
            uv7.e().k(uv7.E4, new Object[0]);
            return;
        }
        gyb.c0 = null;
        gyb.b0 = null;
        gyb.v1(fybVar, false, false, false);
        gyb.s1(true);
    }
}
