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
public final class e extends tn9 {
    public final Context c;
    public final f d;

    public e(f fVar, Context context) {
        this.d = fVar;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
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
    public final void t(vo9 vo9Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        float f;
        c7c c7cVar;
        TLRPC.TL_theme tL_theme;
        ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) vo9Var.a;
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
        c7c c7cVar2 = (c7c) arrayList.get(i2);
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
        themesHorizontalListCell$InnerThemeView.b = c7cVar2;
        themesHorizontalListCell$InnerThemeView.s = z2;
        themesHorizontalListCell$InnerThemeView.r = z;
        themesHorizontalListCell$InnerThemeView.J = c7cVar2.c0;
        RadioButton radioButton = themesHorizontalListCell$InnerThemeView.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) radioButton.getLayoutParams();
        if (themesHorizontalListCell$InnerThemeView.s) {
            f = 49.0f;
        } else {
            f = 27.0f;
        }
        layoutParams.leftMargin = cn.M(f);
        radioButton.setLayoutParams(layoutParams);
        themesHorizontalListCell$InnerThemeView.w = 0.0f;
        c7c c7cVar3 = themesHorizontalListCell$InnerThemeView.b;
        if (c7cVar3.b != null && !c7cVar3.X) {
            c7cVar3.U = d7c.D0(d7c.la);
            themesHorizontalListCell$InnerThemeView.b.V = d7c.D0(d7c.lb);
            boolean exists = new File(themesHorizontalListCell$InnerThemeView.b.b).exists();
            if ((!exists || !themesHorizontalListCell$InnerThemeView.c() || !exists) && (tL_theme = (c7cVar = themesHorizontalListCell$InnerThemeView.b).J) != null) {
                if (tL_theme.document != null) {
                    c7cVar.Y = false;
                    themesHorizontalListCell$InnerThemeView.w = 1.0f;
                    Drawable mutate = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232415).mutate();
                    themesHorizontalListCell$InnerThemeView.a0 = mutate;
                    int v0 = d7c.v0(null, d7c.y6, false);
                    themesHorizontalListCell$InnerThemeView.b0 = v0;
                    d7c.B1(v0, mutate);
                    if (!exists) {
                        String t = mk4.t(null, themesHorizontalListCell$InnerThemeView.b.J.document);
                        if (!hashMap.containsKey(t)) {
                            hashMap.put(t, themesHorizontalListCell$InnerThemeView.b);
                            mk4 I = mk4.I(themesHorizontalListCell$InnerThemeView.b.I);
                            TLRPC.TL_theme tL_theme2 = themesHorizontalListCell$InnerThemeView.b.J;
                            I.a0(tL_theme2.document, tL_theme2, 1, 1);
                        }
                    }
                } else {
                    Drawable mutate2 = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(2131232607).mutate();
                    themesHorizontalListCell$InnerThemeView.a0 = mutate2;
                    int v02 = d7c.v0(null, d7c.y6, false);
                    themesHorizontalListCell$InnerThemeView.b0 = v02;
                    d7c.B1(v02, mutate2);
                }
            }
        }
        themesHorizontalListCell$InnerThemeView.a();
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        return new vo9(new ThemesHorizontalListCell$InnerThemeView(this.d, this.c));
    }
}
