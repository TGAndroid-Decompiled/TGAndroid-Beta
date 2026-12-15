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
public final class e extends dg9 {
    public final Context c;
    public final f d;

    public e(f fVar, Context context) {
        this.d = fVar;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    @Override
    public final int b() {
        f fVar = this.d;
        int size = fVar.m3.size() + fVar.n3.size();
        fVar.p3 = size;
        return size;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        float f;
        dyb dybVar;
        TLRPC.TL_theme tL_theme;
        ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) fh9Var.a;
        f fVar = this.d;
        ArrayList arrayList = fVar.n3;
        if (i < arrayList.size()) {
            i2 = i;
        } else {
            ArrayList arrayList2 = fVar.m3;
            int size = i - arrayList.size();
            arrayList = arrayList2;
            i2 = size;
        }
        dyb dybVar2 = (dyb) arrayList.get(i2);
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
        HashMap hashMap = themesHorizontalListCell$InnerThemeView.b0.i3;
        themesHorizontalListCell$InnerThemeView.b = dybVar2;
        themesHorizontalListCell$InnerThemeView.s = z2;
        themesHorizontalListCell$InnerThemeView.r = z;
        themesHorizontalListCell$InnerThemeView.G = dybVar2.Z;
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
        dyb dybVar3 = themesHorizontalListCell$InnerThemeView.b;
        if (dybVar3.b != null && !dybVar3.U) {
            dybVar3.R = eyb.C0(eyb.la);
            themesHorizontalListCell$InnerThemeView.b.S = eyb.C0(eyb.lb);
            boolean exists = new File(themesHorizontalListCell$InnerThemeView.b.b).exists();
            if ((!exists || !themesHorizontalListCell$InnerThemeView.c() || !exists) && (tL_theme = (dybVar = themesHorizontalListCell$InnerThemeView.b).G) != null) {
                if (tL_theme.document != null) {
                    dybVar.V = false;
                    themesHorizontalListCell$InnerThemeView.w = 1.0f;
                    Drawable mutate = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232410).mutate();
                    themesHorizontalListCell$InnerThemeView.U = mutate;
                    int v0 = eyb.v0(null, eyb.y6, false);
                    themesHorizontalListCell$InnerThemeView.V = v0;
                    eyb.A1(v0, mutate);
                    if (!exists) {
                        String s = xf4.s(null, themesHorizontalListCell$InnerThemeView.b.G.document);
                        if (!hashMap.containsKey(s)) {
                            hashMap.put(s, themesHorizontalListCell$InnerThemeView.b);
                            xf4 H = xf4.H(themesHorizontalListCell$InnerThemeView.b.F);
                            TLRPC.TL_theme tL_theme2 = themesHorizontalListCell$InnerThemeView.b.G;
                            H.Z(tL_theme2.document, tL_theme2, 1, 1);
                        }
                    }
                } else {
                    Drawable mutate2 = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232602).mutate();
                    themesHorizontalListCell$InnerThemeView.U = mutate2;
                    int v02 = eyb.v0(null, eyb.y6, false);
                    themesHorizontalListCell$InnerThemeView.V = v02;
                    eyb.A1(v02, mutate2);
                }
            }
        }
        themesHorizontalListCell$InnerThemeView.a();
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        return new fh9(new ThemesHorizontalListCell$InnerThemeView(this.d, this.c));
    }
}
