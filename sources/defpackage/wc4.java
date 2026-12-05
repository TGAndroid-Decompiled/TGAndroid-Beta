package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;
public final class wc4 extends TextView implements evb {
    public final boolean a;
    public final xc4 b;

    public wc4(xc4 xc4Var, Context context, boolean z) {
        super(context);
        this.b = xc4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(pl.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        setMinWidth(pl.M(72.0f));
        x6f.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2;
        int p1;
        int p12;
        float f;
        hvb hvbVar = this.b.a;
        boolean z = this.a;
        if (z) {
            i = lvb.Fi;
        } else {
            i = lvb.n6;
        }
        int v0 = lvb.v0(i, hvbVar);
        if (z) {
            i2 = lvb.Ji;
        } else {
            i2 = lvb.n6;
        }
        int v02 = lvb.v0(i2, hvbVar);
        if (isEnabled()) {
            p1 = v02;
        } else {
            p1 = lvb.p1(0.6f, v02);
        }
        setTextColor(p1);
        int M = pl.M(15.0f);
        if (z) {
            p12 = v0;
        } else {
            p12 = lvb.p1(0.1f, v0);
        }
        setBackground(lvb.b0(M, p12));
        int M2 = pl.M(15.0f);
        if (z) {
            f = 0.18f;
            v0 = v02;
        } else {
            f = 0.25f;
        }
        int p13 = lvb.p1(f, v0);
        setForeground(lvb.i0(M2, M2, M2, M2, 0, p13, p13));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
