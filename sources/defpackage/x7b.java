package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class x7b extends LinearLayout implements zu7 {
    public final int a;
    public final mrc b;
    public final w7b c;
    public final FrameLayout d;
    public final cta e;
    public final long f;

    public x7b(Context context, int i, boolean z, long j, int i2, iwb iwbVar, cta ctaVar) {
        super(context);
        mrc kf9Var;
        kf9 kf9Var2;
        int i3;
        this.e = ctaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (ctaVar == null) {
            kf9Var = new mrc(context, null);
        } else {
            kf9Var = new kf9(context, iwbVar, ctaVar);
        }
        mrc mrcVar = kf9Var;
        this.b = mrcVar;
        w7b w7bVar = new w7b(context, i, z, j, i2, iwbVar);
        this.c = w7bVar;
        if (ctaVar == null) {
            kf9Var2 = null;
        } else {
            kf9Var2 = (kf9) mrcVar;
        }
        w7bVar.g = kf9Var2;
        mrcVar.setAdapter(w7bVar);
        if (ctaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View k = mrcVar.k(i3, true);
        View view = new View(context);
        lxb.h(nwb.d7, iwbVar, view);
        if (ctaVar == null) {
            this.d = null;
            addView(k, k1f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(k1f.z(-1.0f), k1f.z(1.0f / bm.p)));
            setBackgroundColor(nwb.w0(nwb.h5, iwbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            frameLayout.addView(k, k1f.e(-1, 48, 48));
        }
        addView(mrcVar, k1f.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        mrc mrcVar = this.b;
        cta ctaVar = this.e;
        w7b w7bVar = this.c;
        if (ctaVar == null) {
            w7bVar.i();
            mrcVar.l(z);
            return;
        }
        ArrayList arrayList = w7bVar.i;
        ArrayList arrayList2 = w7bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((sgc) arrayList.get(i3)).A;
        }
        View currentView = mrcVar.getCurrentView();
        if (currentView instanceof v7b) {
            i = ((v7b) currentView).d;
        } else {
            i = 0;
        }
        w7bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((sgc) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            mrcVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((sgc) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            mrcVar.setPosition(i6);
            mrcVar.J();
            mrcVar.l(false);
            ctaVar.s();
        } else if (!z) {
            mrcVar.l(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == dv7.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public hf9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof v7b)) {
            return null;
        }
        return ((v7b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public mrc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        dv7 f = dv7.f(this.a);
        if (this.f == 0) {
            i = dv7.C3;
        } else {
            i = dv7.G3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        dv7 f = dv7.f(this.a);
        if (this.f == 0) {
            i = dv7.C3;
        } else {
            i = dv7.G3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(y35 y35Var) {
        View[] viewPages;
        if (y35Var != null) {
            w7b w7bVar = this.c;
            if (w7bVar.h != y35Var) {
                w7bVar.h = y35Var;
                mrc mrcVar = this.b;
                y35Var.c(mrcVar);
                for (View view : mrcVar.getViewPages()) {
                    if (view instanceof v7b) {
                        y35Var.b(((v7b) view).a);
                    }
                }
            }
        }
    }
}
