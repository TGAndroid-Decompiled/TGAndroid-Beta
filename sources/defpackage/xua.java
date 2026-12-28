package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class xua extends FrameLayout {
    public final wua a;
    public float b;
    public float c;
    public boolean d;
    public final zua e;

    public xua(zua zuaVar, Context context) {
        super(context);
        this.e = zuaVar;
        setVisibility(4);
        wua wuaVar = new wua(zuaVar, context, (byte) 1);
        this.a = wuaVar;
        addView(wuaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        zua zuaVar = this.e;
        wua wuaVar = zuaVar.P;
        if (wuaVar == null) {
            return;
        }
        setTranslationX((wuaVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((zuaVar.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        wua wuaVar;
        int i2 = 4;
        if (this.d && (wuaVar = this.e.P) != null) {
            i = wuaVar.getVisibility();
        } else {
            i = 4;
        }
        if (i == 0) {
            i2 = 0;
        }
        setVisibility(i2);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }
}
