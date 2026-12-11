package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class t implements o4d {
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
                jxb jxbVar = (jxb) themeEditorView.e.get(i);
                int x0 = jwb.x0(jxbVar.i, jxbVar.e, false);
                jxbVar.h = x0;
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
        iwb iwbVar = this.a.o;
        jwb.jm.delete(jwb.Ee);
        jwb.jm.delete(jwb.Fe);
        jwb.jm.delete(jwb.Ge);
        jwb.jm.delete(jwb.He);
        jwb.jm.delete(jwb.Ie);
        jwb.g0 = null;
        iwbVar.v(null);
        if (bitmap != null) {
            jwb.e0 = new BitmapDrawable(bitmap);
            jwb.x1(iwbVar, false, false, false);
            int[] q = am.q(jwb.e0);
            int i = q[0];
            jwb.b0 = i;
            jwb.W = i;
            int i2 = q[1];
            jwb.c0 = i2;
            jwb.a0 = i2;
            jwb.h();
            jwb.g(jwb.d0);
            ru7.e().k(ru7.E4, new Object[0]);
            return;
        }
        jwb.e0 = null;
        jwb.d0 = null;
        jwb.x1(iwbVar, false, false, false);
        jwb.u1(true);
    }
}
