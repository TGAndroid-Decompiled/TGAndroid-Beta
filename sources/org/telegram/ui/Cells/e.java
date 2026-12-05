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
public final class e extends sd9 {
    public final Context c;
    public final f d;

    public e(f fVar, Context context) {
        this.d = fVar;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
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
    public final void t(ue9 ue9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        float f;
        kvb kvbVar;
        TLRPC.TL_theme tL_theme;
        ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) ue9Var.a;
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
        kvb kvbVar2 = (kvb) arrayList.get(i2);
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
        themesHorizontalListCell$InnerThemeView.b = kvbVar2;
        themesHorizontalListCell$InnerThemeView.s = z2;
        themesHorizontalListCell$InnerThemeView.r = z;
        themesHorizontalListCell$InnerThemeView.G = kvbVar2.Z;
        RadioButton radioButton = themesHorizontalListCell$InnerThemeView.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) radioButton.getLayoutParams();
        if (themesHorizontalListCell$InnerThemeView.s) {
            f = 49.0f;
        } else {
            f = 27.0f;
        }
        layoutParams.leftMargin = pl.M(f);
        radioButton.setLayoutParams(layoutParams);
        themesHorizontalListCell$InnerThemeView.w = 0.0f;
        kvb kvbVar3 = themesHorizontalListCell$InnerThemeView.b;
        if (kvbVar3.b != null && !kvbVar3.U) {
            kvbVar3.R = lvb.D0(lvb.ra);
            themesHorizontalListCell$InnerThemeView.b.S = lvb.D0(lvb.rb);
            boolean exists = new File(themesHorizontalListCell$InnerThemeView.b.b).exists();
            if ((!exists || !themesHorizontalListCell$InnerThemeView.c() || !exists) && (tL_theme = (kvbVar = themesHorizontalListCell$InnerThemeView.b).G) != null) {
                if (tL_theme.document != null) {
                    kvbVar.V = false;
                    themesHorizontalListCell$InnerThemeView.w = 1.0f;
                    Drawable mutate = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232408).mutate();
                    themesHorizontalListCell$InnerThemeView.U = mutate;
                    int w0 = lvb.w0(null, lvb.E6, false);
                    themesHorizontalListCell$InnerThemeView.V = w0;
                    lvb.A1(w0, mutate);
                    if (!exists) {
                        String s = ze4.s(null, themesHorizontalListCell$InnerThemeView.b.G.document);
                        if (!hashMap.containsKey(s)) {
                            hashMap.put(s, themesHorizontalListCell$InnerThemeView.b);
                            ze4 H = ze4.H(themesHorizontalListCell$InnerThemeView.b.F);
                            TLRPC.TL_theme tL_theme2 = themesHorizontalListCell$InnerThemeView.b.G;
                            H.Z(tL_theme2.document, tL_theme2, 1, 1);
                        }
                    }
                } else {
                    Drawable mutate2 = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232600).mutate();
                    themesHorizontalListCell$InnerThemeView.U = mutate2;
                    int w02 = lvb.w0(null, lvb.E6, false);
                    themesHorizontalListCell$InnerThemeView.V = w02;
                    lvb.A1(w02, mutate2);
                }
            }
        }
        themesHorizontalListCell$InnerThemeView.a();
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        return new ue9(new ThemesHorizontalListCell$InnerThemeView(this.d, this.c));
    }
}
