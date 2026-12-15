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
public final class e extends fg9 {
    public final Context c;
    public final f d;

    public e(f fVar, Context context) {
        this.d = fVar;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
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
    public final void t(hh9 hh9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        float f;
        fyb fybVar;
        TLRPC.TL_theme tL_theme;
        ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) hh9Var.a;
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
        fyb fybVar2 = (fyb) arrayList.get(i2);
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
        themesHorizontalListCell$InnerThemeView.b = fybVar2;
        themesHorizontalListCell$InnerThemeView.s = z2;
        themesHorizontalListCell$InnerThemeView.r = z;
        themesHorizontalListCell$InnerThemeView.G = fybVar2.Z;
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
        fyb fybVar3 = themesHorizontalListCell$InnerThemeView.b;
        if (fybVar3.b != null && !fybVar3.U) {
            fybVar3.R = gyb.C0(gyb.la);
            themesHorizontalListCell$InnerThemeView.b.S = gyb.C0(gyb.lb);
            boolean exists = new File(themesHorizontalListCell$InnerThemeView.b.b).exists();
            if ((!exists || !themesHorizontalListCell$InnerThemeView.c() || !exists) && (tL_theme = (fybVar = themesHorizontalListCell$InnerThemeView.b).G) != null) {
                if (tL_theme.document != null) {
                    fybVar.V = false;
                    themesHorizontalListCell$InnerThemeView.w = 1.0f;
                    Drawable mutate = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232410).mutate();
                    themesHorizontalListCell$InnerThemeView.U = mutate;
                    int v0 = gyb.v0(null, gyb.y6, false);
                    themesHorizontalListCell$InnerThemeView.V = v0;
                    gyb.A1(v0, mutate);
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
                    int v02 = gyb.v0(null, gyb.y6, false);
                    themesHorizontalListCell$InnerThemeView.V = v02;
                    gyb.A1(v02, mutate2);
                }
            }
        }
        themesHorizontalListCell$InnerThemeView.a();
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        return new hh9(new ThemesHorizontalListCell$InnerThemeView(this.d, this.c));
    }
}
