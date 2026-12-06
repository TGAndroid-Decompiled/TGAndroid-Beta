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
public final class e extends be9 {
    public final Context c;
    public final f d;

    public e(f fVar, Context context) {
        this.d = fVar;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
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
    public final void t(ef9 ef9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        float f;
        rvb rvbVar;
        TLRPC.TL_theme tL_theme;
        ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) ef9Var.a;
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
        rvb rvbVar2 = (rvb) arrayList.get(i2);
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
        themesHorizontalListCell$InnerThemeView.b = rvbVar2;
        themesHorizontalListCell$InnerThemeView.s = z2;
        themesHorizontalListCell$InnerThemeView.r = z;
        themesHorizontalListCell$InnerThemeView.G = rvbVar2.Z;
        RadioButton radioButton = themesHorizontalListCell$InnerThemeView.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) radioButton.getLayoutParams();
        if (themesHorizontalListCell$InnerThemeView.s) {
            f = 49.0f;
        } else {
            f = 27.0f;
        }
        layoutParams.leftMargin = ul.M(f);
        radioButton.setLayoutParams(layoutParams);
        themesHorizontalListCell$InnerThemeView.w = 0.0f;
        rvb rvbVar3 = themesHorizontalListCell$InnerThemeView.b;
        if (rvbVar3.b != null && !rvbVar3.U) {
            rvbVar3.R = svb.E0(svb.ra);
            themesHorizontalListCell$InnerThemeView.b.S = svb.E0(svb.rb);
            boolean exists = new File(themesHorizontalListCell$InnerThemeView.b.b).exists();
            if ((!exists || !themesHorizontalListCell$InnerThemeView.c() || !exists) && (tL_theme = (rvbVar = themesHorizontalListCell$InnerThemeView.b).G) != null) {
                if (tL_theme.document != null) {
                    rvbVar.V = false;
                    themesHorizontalListCell$InnerThemeView.w = 1.0f;
                    Drawable mutate = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232408).mutate();
                    themesHorizontalListCell$InnerThemeView.U = mutate;
                    int x0 = svb.x0(null, svb.E6, false);
                    themesHorizontalListCell$InnerThemeView.V = x0;
                    svb.C1(x0, mutate);
                    if (!exists) {
                        String s = df4.s(null, themesHorizontalListCell$InnerThemeView.b.G.document);
                        if (!hashMap.containsKey(s)) {
                            hashMap.put(s, themesHorizontalListCell$InnerThemeView.b);
                            df4 H = df4.H(themesHorizontalListCell$InnerThemeView.b.F);
                            TLRPC.TL_theme tL_theme2 = themesHorizontalListCell$InnerThemeView.b.G;
                            H.Z(tL_theme2.document, tL_theme2, 1, 1);
                        }
                    }
                } else {
                    Drawable mutate2 = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232600).mutate();
                    themesHorizontalListCell$InnerThemeView.U = mutate2;
                    int x02 = svb.x0(null, svb.E6, false);
                    themesHorizontalListCell$InnerThemeView.V = x02;
                    svb.C1(x02, mutate2);
                }
            }
        }
        themesHorizontalListCell$InnerThemeView.a();
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        return new ef9(new ThemesHorizontalListCell$InnerThemeView(this.d, this.c));
    }
}
