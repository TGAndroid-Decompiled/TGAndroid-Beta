package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class zua extends FrameLayout {
    public final yua a;
    public float b;
    public float c;
    public boolean d;
    public final bva e;

    public zua(bva bvaVar, Context context) {
        super(context);
        this.e = bvaVar;
        setVisibility(4);
        yua yuaVar = new yua(bvaVar, context, (byte) 1);
        this.a = yuaVar;
        addView(yuaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        bva bvaVar = this.e;
        yua yuaVar = bvaVar.M;
        if (yuaVar == null) {
            return;
        }
        setTranslationX((yuaVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((bvaVar.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        yua yuaVar;
        int i2 = 4;
        if (this.d && (yuaVar = this.e.M) != null) {
            i = yuaVar.getVisibility();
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
