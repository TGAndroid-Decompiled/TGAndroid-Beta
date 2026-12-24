package org.telegram.ui.Cells;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadioButton;
public final class e extends ai9 {
    public final Context c;
    public final f d;

    public e(f fVar, Context context) {
        this.d = fVar;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override
    public final int b() {
        f fVar = this.d;
        int size = fVar.l3.size() + fVar.m3.size();
        fVar.o3 = size;
        return size;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        float f;
        o0c o0cVar;
        TLRPC.TL_theme tL_theme;
        ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) cj9Var.a;
        f fVar = this.d;
        ArrayList arrayList = fVar.m3;
        if (i < arrayList.size()) {
            i2 = i;
        } else {
            ArrayList arrayList2 = fVar.l3;
            int size = i - arrayList.size();
            arrayList = arrayList2;
            i2 = size;
        }
        o0c o0cVar2 = (o0c) arrayList.get(i2);
        if (i == b() - 1) {
            z = true;
        } else {
            z = false;
        }
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        HashMap hashMap = themesHorizontalListCell$InnerThemeView.b0.h3;
        themesHorizontalListCell$InnerThemeView.b = o0cVar2;
        themesHorizontalListCell$InnerThemeView.s = z2;
        themesHorizontalListCell$InnerThemeView.r = z;
        themesHorizontalListCell$InnerThemeView.G = o0cVar2.Z;
        RadioButton radioButton = themesHorizontalListCell$InnerThemeView.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) radioButton.getLayoutParams();
        if (themesHorizontalListCell$InnerThemeView.s) {
            f = 49.0f;
        } else {
            f = 27.0f;
        }
        layoutParams.leftMargin = bm.M(f);
        radioButton.setLayoutParams(layoutParams);
        themesHorizontalListCell$InnerThemeView.w = 0.0f;
        o0c o0cVar3 = themesHorizontalListCell$InnerThemeView.b;
        if (o0cVar3.b != null && !o0cVar3.U) {
            o0cVar3.R = p0c.D0(p0c.la);
            themesHorizontalListCell$InnerThemeView.b.S = p0c.D0(p0c.lb);
            boolean exists = new File(themesHorizontalListCell$InnerThemeView.b.b).exists();
            if ((!exists || !themesHorizontalListCell$InnerThemeView.c() || !exists) && (tL_theme = (o0cVar = themesHorizontalListCell$InnerThemeView.b).G) != null) {
                if (tL_theme.document != null) {
                    o0cVar.V = false;
                    themesHorizontalListCell$InnerThemeView.w = 1.0f;
                    Drawable mutate = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232414).mutate();
                    themesHorizontalListCell$InnerThemeView.U = mutate;
                    int v0 = p0c.v0(null, p0c.y6, false);
                    themesHorizontalListCell$InnerThemeView.V = v0;
                    p0c.A1(v0, mutate);
                    if (!exists) {
                        String t = uf4.t(null, themesHorizontalListCell$InnerThemeView.b.G.document);
                        if (!hashMap.containsKey(t)) {
                            hashMap.put(t, themesHorizontalListCell$InnerThemeView.b);
                            uf4 I = uf4.I(themesHorizontalListCell$InnerThemeView.b.F);
                            TLRPC.TL_theme tL_theme2 = themesHorizontalListCell$InnerThemeView.b.G;
                            I.a0(tL_theme2.document, tL_theme2, 1, 1);
                        }
                    }
                } else {
                    Drawable mutate2 = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232606).mutate();
                    themesHorizontalListCell$InnerThemeView.U = mutate2;
                    int v02 = p0c.v0(null, p0c.y6, false);
                    themesHorizontalListCell$InnerThemeView.V = v02;
                    p0c.A1(v02, mutate2);
                }
            }
        }
        themesHorizontalListCell$InnerThemeView.a();
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        return new cj9(new ThemesHorizontalListCell$InnerThemeView(this.d, this.c));
    }
}
