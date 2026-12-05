package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class xta extends FrameLayout {
    public final vta a;
    public float b;
    public float c;
    public boolean d;
    public final bua e;

    public xta(bua buaVar, Context context) {
        super(context);
        this.e = buaVar;
        setVisibility(4);
        vta vtaVar = new vta(buaVar, context, (byte) 1);
        this.a = vtaVar;
        addView(vtaVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        bua buaVar = this.e;
        vta vtaVar = buaVar.M;
        if (vtaVar == null) {
            return;
        }
        setTranslationX((vtaVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((buaVar.M.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        vta vtaVar;
        int i2 = 4;
        if (this.d && (vtaVar = this.e.M) != null) {
            i = vtaVar.getVisibility();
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
