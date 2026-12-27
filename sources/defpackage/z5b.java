package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class z5b extends FrameLayout {
    public final y5b a;
    public float b;
    public float c;
    public boolean d;
    public final b6b e;

    public z5b(b6b b6bVar, Context context) {
        super(context);
        this.e = b6bVar;
        setVisibility(4);
        y5b y5bVar = new y5b(b6bVar, context, (byte) 1);
        this.a = y5bVar;
        addView(y5bVar, new FrameLayout.LayoutParams(0, 0, 51));
    }

    public final void a() {
        b6b b6bVar = this.e;
        y5b y5bVar = b6bVar.P;
        if (y5bVar == null) {
            return;
        }
        setTranslationX((y5bVar.getLeft() + this.b) - ((getWidth() / 2.0f) + getLeft()));
        setTranslationY((b6bVar.P.getTop() + this.c) - ((getHeight() / 2.0f) + getTop()));
    }

    public final void b() {
        int i;
        y5b y5bVar;
        int i2 = 4;
        if (this.d && (y5bVar = this.e.P) != null) {
            i = y5bVar.getVisibility();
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
