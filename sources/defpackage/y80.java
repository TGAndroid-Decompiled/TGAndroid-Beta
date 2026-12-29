package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class y80 extends e implements ax7 {
    public x80 a;
    public x80 b;
    public x80 c;
    public x80 d;
    public x80 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public m8a r;

    public y80() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(fj6.M0(2131753804, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(getParentActivity(), (byte) 12);
        m8a m8aVar = new m8a(getParentActivity(), t1Var, this.resourceProvider, true);
        this.r = m8aVar;
        m8aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        t1Var.setOrientation(1);
        this.r.addView(t1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        tcb tcbVar = new tcb(context, this.currentAccount);
        tcbVar.setStickerNum(10);
        frameLayout2.addView(tcbVar, euh.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        t1Var.addView(frameLayout2, euh.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        ane.h(yle.X5, null, this.f);
        t1Var.addView(this.f, euh.o(-1, -2));
        bm5 bm5Var = new bm5(getParentActivity());
        bm5Var.setText(fj6.M0(2131748193, null));
        this.f.addView(bm5Var);
        ?? pc9Var = new pc9(getParentActivity(), null);
        this.a = pc9Var;
        pc9Var.c(fj6.M0(2131744884, null), false, true);
        x80 x80Var = this.a;
        x80Var.e = 0;
        this.f.addView(x80Var);
        ?? pc9Var2 = new pc9(getParentActivity(), null);
        this.b = pc9Var2;
        pc9Var2.c(fj6.M0(2131753829, null), false, true);
        x80 x80Var2 = this.b;
        x80Var2.e = 1440;
        this.f.addView(x80Var2);
        ?? pc9Var3 = new pc9(getParentActivity(), null);
        this.c = pc9Var3;
        pc9Var3.c(fj6.M0(2131753827, null), false, true);
        x80 x80Var3 = this.c;
        x80Var3.e = 10080;
        this.f.addView(x80Var3);
        ?? pc9Var4 = new pc9(getParentActivity(), null);
        this.d = pc9Var4;
        pc9Var4.c(fj6.M0(2131753828, null), false, true);
        x80 x80Var4 = this.d;
        x80Var4.e = 44640;
        this.f.addView(x80Var4);
        ?? pc9Var5 = new pc9(getParentActivity(), null);
        this.e = pc9Var5;
        pc9Var5.c(fj6.M0(2131745057, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        x80 x80Var5 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(x80Var5);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        k0();
        fje fjeVar = new fje(12, this.resourceProvider, context);
        fjeVar.setText(nm.S2(fj6.M0(2131749195, null), -1, 0, new o1(this, (byte) 6), null));
        t1Var.addView(fjeVar, euh.o(-1, -2));
        i0(this.n, false);
        return this.fragmentView;
    }

    @Override
    public final m8a getScrollViewForSimpleGlass() {
        return this.r;
    }

    public final int h0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((x80) arrayList.get(i)).b.f) {
                    return ((x80) arrayList.get(i)).e;
                }
                i++;
            } else {
                return this.n;
            }
        }
    }

    public final void i0(int i, boolean z) {
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        Fade fade = new Fade(1);
        fade.setDuration(150L);
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(changeBounds).addTransition(fade);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) i63.f);
        TransitionManager.beginDelayedTransition(this.f, transitionSet);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                if (((x80) arrayList.get(i2)).e == i) {
                    j0((View) arrayList.get(i2), z);
                    return;
                }
                i2++;
            } else {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((x80) arrayList.get(i3)).d) {
                        this.f.removeView((View) arrayList.get(i3));
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                int size = arrayList.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        break;
                    } else if (i < ((x80) arrayList.get(i4)).e) {
                        size = i4 + 1;
                        break;
                    } else {
                        i4++;
                    }
                }
                ?? pc9Var = new pc9(getParentActivity(), null);
                pc9Var.d = true;
                pc9Var.e = i;
                pc9Var.c(fj6.a0("AutoDeleteAfterShort", null, 2131753826, fj6.c0(i * 60)), false, true);
                arrayList.add(size, pc9Var);
                this.f.addView((View) pc9Var, size);
                k0();
                j0(pc9Var, z);
                return;
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(View view, boolean z) {
        int i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) == view) {
                ((x80) arrayList.get(i2)).a(true, this.fragmentBeginToShow);
            } else {
                ((x80) arrayList.get(i2)).a(false, this.fragmentBeginToShow);
            }
            i2++;
        }
        if (z && (i = ((x80) view).e) > 0) {
            h50.w(fj6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753811, fj6.c0(i * 60)), v41.b0(this), 2131624021, 36);
        }
    }

    public final void k0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                int i2 = yle.X5;
                int v0 = yle.v0(null, i2, false);
                int i3 = yle.c6;
                ane.R((View) arrayList.get(i), yle.e0(v0, yle.v0(null, i3, false)), ane.M(i2), ane.M(i3), null);
                ((x80) arrayList.get(i)).setOnClickListener(new j1(this, (byte) 15));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i = getUserConfig().t0;
        this.n = i;
        if (i < 0) {
            this.n = 0;
        }
        getUserConfig().s();
        getNotificationCenter().b(this, ex7.B5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.B5);
    }

    @Override
    public final void onPause() {
        super.onPause();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((x80) arrayList.get(i)).b.f) {
                    if (((x80) arrayList.get(i)).e != this.n) {
                        this.n = ((x80) arrayList.get(i)).e;
                        ?? tLMethod = new TLMethod();
                        tLMethod.period = ((x80) arrayList.get(i)).e * 60;
                        getConnectionsManager().sendRequest(tLMethod, new Object());
                        getUserConfig().t0 = this.n;
                        ex7.f(this.currentAccount).k(ex7.B5, new Object[0]);
                        return;
                    }
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
