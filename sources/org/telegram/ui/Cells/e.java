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
public final class e extends no9 {
    public final Context c;
    public final f d;

    public e(f fVar, Context context) {
        this.d = fVar;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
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
    public final void t(pp9 pp9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        float f;
        nrd nrdVar;
        TLRPC.TL_theme tL_theme;
        ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) pp9Var.a;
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
        nrd nrdVar2 = (nrd) arrayList.get(i2);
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
        themesHorizontalListCell$InnerThemeView.b = nrdVar2;
        themesHorizontalListCell$InnerThemeView.s = z2;
        themesHorizontalListCell$InnerThemeView.r = z;
        themesHorizontalListCell$InnerThemeView.J = nrdVar2.c0;
        RadioButton radioButton = themesHorizontalListCell$InnerThemeView.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) radioButton.getLayoutParams();
        if (themesHorizontalListCell$InnerThemeView.s) {
            f = 49.0f;
        } else {
            f = 27.0f;
        }
        layoutParams.leftMargin = an.M(f);
        radioButton.setLayoutParams(layoutParams);
        themesHorizontalListCell$InnerThemeView.w = 0.0f;
        nrd nrdVar3 = themesHorizontalListCell$InnerThemeView.b;
        if (nrdVar3.b != null && !nrdVar3.X) {
            nrdVar3.U = ord.D0(ord.la);
            themesHorizontalListCell$InnerThemeView.b.V = ord.D0(ord.lb);
            boolean exists = new File(themesHorizontalListCell$InnerThemeView.b.b).exists();
            if ((!exists || !themesHorizontalListCell$InnerThemeView.c() || !exists) && (tL_theme = (nrdVar = themesHorizontalListCell$InnerThemeView.b).J) != null) {
                if (tL_theme.document != null) {
                    nrdVar.Y = false;
                    themesHorizontalListCell$InnerThemeView.w = 1.0f;
                    Drawable mutate = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232415).mutate();
                    themesHorizontalListCell$InnerThemeView.a0 = mutate;
                    int v0 = ord.v0(null, ord.y6, false);
                    themesHorizontalListCell$InnerThemeView.b0 = v0;
                    ord.B1(v0, mutate);
                    if (!exists) {
                        String t = hk4.t(null, themesHorizontalListCell$InnerThemeView.b.J.document);
                        if (!hashMap.containsKey(t)) {
                            hashMap.put(t, themesHorizontalListCell$InnerThemeView.b);
                            hk4 I = hk4.I(themesHorizontalListCell$InnerThemeView.b.I);
                            TLRPC.TL_theme tL_theme2 = themesHorizontalListCell$InnerThemeView.b.J;
                            I.a0(tL_theme2.document, tL_theme2, 1, 1);
                        }
                    }
                } else {
                    Drawable mutate2 = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232607).mutate();
                    themesHorizontalListCell$InnerThemeView.a0 = mutate2;
                    int v02 = ord.v0(null, ord.y6, false);
                    themesHorizontalListCell$InnerThemeView.b0 = v02;
                    ord.B1(v02, mutate2);
                }
            }
        }
        themesHorizontalListCell$InnerThemeView.a();
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        return new pp9(new ThemesHorizontalListCell$InnerThemeView(this.d, this.c));
    }
}
