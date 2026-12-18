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
public final class e extends an9 {
    public final Context c;
    public final f d;

    public e(f fVar, Context context) {
        this.d = fVar;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override
    public final int b() {
        f fVar = this.d;
        int size = fVar.p3.size() + fVar.q3.size();
        fVar.s3 = size;
        return size;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        float f;
        i6c i6cVar;
        TLRPC.TL_theme tL_theme;
        ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) co9Var.a;
        f fVar = this.d;
        ArrayList arrayList = fVar.q3;
        if (i < arrayList.size()) {
            i2 = i;
        } else {
            ArrayList arrayList2 = fVar.p3;
            int size = i - arrayList.size();
            arrayList = arrayList2;
            i2 = size;
        }
        i6c i6cVar2 = (i6c) arrayList.get(i2);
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
        HashMap hashMap = themesHorizontalListCell$InnerThemeView.e0.l3;
        themesHorizontalListCell$InnerThemeView.b = i6cVar2;
        themesHorizontalListCell$InnerThemeView.s = z2;
        themesHorizontalListCell$InnerThemeView.r = z;
        themesHorizontalListCell$InnerThemeView.J = i6cVar2.c0;
        RadioButton radioButton = themesHorizontalListCell$InnerThemeView.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) radioButton.getLayoutParams();
        if (themesHorizontalListCell$InnerThemeView.s) {
            f = 49.0f;
        } else {
            f = 27.0f;
        }
        layoutParams.leftMargin = cm.M(f);
        radioButton.setLayoutParams(layoutParams);
        themesHorizontalListCell$InnerThemeView.w = 0.0f;
        i6c i6cVar3 = themesHorizontalListCell$InnerThemeView.b;
        if (i6cVar3.b != null && !i6cVar3.X) {
            i6cVar3.U = j6c.C0(j6c.la);
            themesHorizontalListCell$InnerThemeView.b.V = j6c.C0(j6c.lb);
            boolean exists = new File(themesHorizontalListCell$InnerThemeView.b.b).exists();
            if ((!exists || !themesHorizontalListCell$InnerThemeView.c() || !exists) && (tL_theme = (i6cVar = themesHorizontalListCell$InnerThemeView.b).J) != null) {
                if (tL_theme.document != null) {
                    i6cVar.Y = false;
                    themesHorizontalListCell$InnerThemeView.w = 1.0f;
                    Drawable mutate = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232414).mutate();
                    themesHorizontalListCell$InnerThemeView.a0 = mutate;
                    int v0 = j6c.v0(null, j6c.y6, false);
                    themesHorizontalListCell$InnerThemeView.b0 = v0;
                    j6c.A1(v0, mutate);
                    if (!exists) {
                        String s = kj4.s(null, themesHorizontalListCell$InnerThemeView.b.J.document);
                        if (!hashMap.containsKey(s)) {
                            hashMap.put(s, themesHorizontalListCell$InnerThemeView.b);
                            kj4 H = kj4.H(themesHorizontalListCell$InnerThemeView.b.I);
                            TLRPC.TL_theme tL_theme2 = themesHorizontalListCell$InnerThemeView.b.J;
                            H.Z(tL_theme2.document, tL_theme2, 1, 1);
                        }
                    }
                } else {
                    Drawable mutate2 = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232606).mutate();
                    themesHorizontalListCell$InnerThemeView.a0 = mutate2;
                    int v02 = j6c.v0(null, j6c.y6, false);
                    themesHorizontalListCell$InnerThemeView.b0 = v02;
                    j6c.A1(v02, mutate2);
                }
            }
        }
        themesHorizontalListCell$InnerThemeView.a();
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        return new co9(new ThemesHorizontalListCell$InnerThemeView(this.d, this.c));
    }
}
