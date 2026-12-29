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
public final class e extends bh9 {
    public final Context c;
    public final f d;

    public e(f fVar, Context context) {
        this.d = fVar;
        this.c = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override
    public final int b() {
        f fVar = this.d;
        int size = fVar.o3.size() + fVar.p3.size();
        fVar.r3 = size;
        return size;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        float f;
        xle xleVar;
        TLRPC.TL_theme tL_theme;
        ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) ci9Var.a;
        f fVar = this.d;
        ArrayList arrayList = fVar.p3;
        if (i < arrayList.size()) {
            i2 = i;
        } else {
            ArrayList arrayList2 = fVar.o3;
            int size = i - arrayList.size();
            arrayList = arrayList2;
            i2 = size;
        }
        xle xleVar2 = (xle) arrayList.get(i2);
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
        HashMap hashMap = themesHorizontalListCell$InnerThemeView.e0.k3;
        themesHorizontalListCell$InnerThemeView.b = xleVar2;
        themesHorizontalListCell$InnerThemeView.s = z2;
        themesHorizontalListCell$InnerThemeView.r = z;
        themesHorizontalListCell$InnerThemeView.J = xleVar2.c0;
        RadioButton radioButton = themesHorizontalListCell$InnerThemeView.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) radioButton.getLayoutParams();
        if (themesHorizontalListCell$InnerThemeView.s) {
            f = 49.0f;
        } else {
            f = 27.0f;
        }
        layoutParams.leftMargin = nm.M(f);
        radioButton.setLayoutParams(layoutParams);
        themesHorizontalListCell$InnerThemeView.w = 0.0f;
        xle xleVar3 = themesHorizontalListCell$InnerThemeView.b;
        if (xleVar3.b != null && !xleVar3.X) {
            xleVar3.U = yle.D0(yle.la);
            themesHorizontalListCell$InnerThemeView.b.V = yle.D0(yle.lb);
            boolean exists = new File(themesHorizontalListCell$InnerThemeView.b.b).exists();
            if ((!exists || !themesHorizontalListCell$InnerThemeView.c() || !exists) && (tL_theme = (xleVar = themesHorizontalListCell$InnerThemeView.b).J) != null) {
                if (tL_theme.document != null) {
                    xleVar.Y = false;
                    themesHorizontalListCell$InnerThemeView.w = 1.0f;
                    Drawable mutate = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232415).mutate();
                    themesHorizontalListCell$InnerThemeView.a0 = mutate;
                    int v0 = yle.v0(null, yle.y6, false);
                    themesHorizontalListCell$InnerThemeView.b0 = v0;
                    yle.B1(v0, mutate);
                    if (!exists) {
                        String t = pg4.t(null, themesHorizontalListCell$InnerThemeView.b.J.document);
                        if (!hashMap.containsKey(t)) {
                            hashMap.put(t, themesHorizontalListCell$InnerThemeView.b);
                            pg4 I = pg4.I(themesHorizontalListCell$InnerThemeView.b.I);
                            TLRPC.TL_theme tL_theme2 = themesHorizontalListCell$InnerThemeView.b.J;
                            I.a0(tL_theme2.document, tL_theme2, 1, 1);
                        }
                    }
                } else {
                    Drawable mutate2 = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232607).mutate();
                    themesHorizontalListCell$InnerThemeView.a0 = mutate2;
                    int v02 = yle.v0(null, yle.y6, false);
                    themesHorizontalListCell$InnerThemeView.b0 = v02;
                    yle.B1(v02, mutate2);
                }
            }
        }
        themesHorizontalListCell$InnerThemeView.a();
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        return new ci9(new ThemesHorizontalListCell$InnerThemeView(this.d, this.c));
    }
}
