package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
public final class yv1 extends TextView implements fwb {
    public final pg0 a;
    public int b;
    public boolean c;
    public final kw1 d;

    public yv1(kw1 kw1Var, Activity activity) {
        super(activity);
        this.d = kw1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        lxb.X(this, nwb.Hi, kw1Var.getResourceProvider());
        int themedColor = kw1Var.getThemedColor(nwb.Di);
        this.b = themedColor;
        pg0 e = ewb.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(bm.o());
        setGravity(17);
        setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (bm.q.x * 0.45f)), Integer.MIN_VALUE), i2);
    }

    @Override
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(nwb.Di);
            if (themedColor != this.b || this.c != nwb.I.o()) {
                Drawable background = getBackground();
                pg0 pg0Var = this.a;
                if (background == pg0Var) {
                    this.c = nwb.I.o();
                    nwb.H1(pg0Var, themedColor, false);
                    nwb.H1(pg0Var, ewb.b(themedColor), true);
                    this.b = themedColor;
                    invalidate();
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
