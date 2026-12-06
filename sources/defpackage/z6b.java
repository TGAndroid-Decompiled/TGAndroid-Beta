package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class z6b extends FrameLayout implements ut7 {
    public final mhc a;
    public final nvb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final w6b h;
    public cac n;
    public String r;

    public z6b(Context context, boolean z, long j, int i, int i2, int i3, nvb nvbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = nvbVar;
        this.h = new w6b(i2, i, j, z);
        mhc mhcVar = new mhc(context, i2, i3, true, new x6b(this, (byte) 0), new rqa(this, (byte) 10), null, nvbVar);
        this.a = mhcVar;
        addView(mhcVar, n0f.c(-1.0f, -1));
        mhcVar.setOnScrollListener(new y6b(this, (byte) 0));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.C3;
        mhc mhcVar = this.a;
        if (i == i3) {
            mhcVar.h3.O(true);
            if (mhcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < mhcVar.getChildCount(); i4++) {
                    if (!(mhcVar.getChildAt(i4) instanceof wn4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == yt7.G3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                mhcVar.h3.O(true);
            }
        } else if (i == yt7.e4 && this.n != null && !TextUtils.equals(this.r, c.D(this.c).y())) {
            mhcVar.h3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            yt7.f(i2).b(this, yt7.G3);
        } else {
            yt7.f(i2).b(this, yt7.C3);
            if (this.e) {
                yt7.f(i2).b(this, yt7.e4);
            }
        }
        this.a.h3.O(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            yt7.f(i2).n(this, yt7.G3);
            return;
        }
        yt7.f(i2).n(this, yt7.C3);
        if (this.e) {
            yt7.f(i2).n(this, yt7.e4);
        }
    }
}
