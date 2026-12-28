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
public final class y80 extends e implements uv7 {
    public x80 a;
    public x80 b;
    public x80 c;
    public x80 d;
    public x80 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public q6a r;

    public y80() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131753804, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(getParentActivity(), (byte) 12);
        q6a q6aVar = new q6a(getParentActivity(), t1Var, this.resourceProvider, true);
        this.r = q6aVar;
        q6aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        t1Var.setOrientation(1);
        this.r.addView(t1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        abb abbVar = new abb(context, this.currentAccount);
        abbVar.setStickerNum(10);
        frameLayout2.addView(abbVar, nqh.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        t1Var.addView(frameLayout2, nqh.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        cke.h(aje.X5, null, this.f);
        t1Var.addView(this.f, nqh.o(-1, -2));
        zl5 zl5Var = new zl5(getParentActivity());
        zl5Var.setText(ki6.M0(2131748226, null));
        this.f.addView(zl5Var);
        ?? wa9Var = new wa9(getParentActivity(), null);
        this.a = wa9Var;
        wa9Var.c(ki6.M0(2131744917, null), false, true);
        x80 x80Var = this.a;
        x80Var.e = 0;
        this.f.addView(x80Var);
        ?? wa9Var2 = new wa9(getParentActivity(), null);
        this.b = wa9Var2;
        wa9Var2.c(ki6.M0(2131753829, null), false, true);
        x80 x80Var2 = this.b;
        x80Var2.e = 1440;
        this.f.addView(x80Var2);
        ?? wa9Var3 = new wa9(getParentActivity(), null);
        this.c = wa9Var3;
        wa9Var3.c(ki6.M0(2131753827, null), false, true);
        x80 x80Var3 = this.c;
        x80Var3.e = 10080;
        this.f.addView(x80Var3);
        ?? wa9Var4 = new wa9(getParentActivity(), null);
        this.d = wa9Var4;
        wa9Var4.c(ki6.M0(2131753828, null), false, true);
        x80 x80Var4 = this.d;
        x80Var4.e = 44640;
        this.f.addView(x80Var4);
        ?? wa9Var5 = new wa9(getParentActivity(), null);
        this.e = wa9Var5;
        wa9Var5.c(ki6.M0(2131745090, null), false, false);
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
        jge jgeVar = new jge(12, this.resourceProvider, context);
        jgeVar.setText(nm.S2(ki6.M0(2131749195, null), -1, 0, new o1(this, (byte) 6), null));
        t1Var.addView(jgeVar, nqh.o(-1, -2));
        i0(this.n, false);
        return this.fragmentView;
    }

    @Override
    public final q6a getScrollViewForSimpleGlass() {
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
        transitionSet.setInterpolator((TimeInterpolator) h63.f);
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
                ?? wa9Var = new wa9(getParentActivity(), null);
                wa9Var.d = true;
                wa9Var.e = i;
                wa9Var.c(ki6.a0("AutoDeleteAfterShort", null, 2131753826, ki6.c0(i * 60)), false, true);
                arrayList.add(size, wa9Var);
                this.f.addView((View) wa9Var, size);
                k0();
                j0(wa9Var, z);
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
            h50.w(ki6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753811, ki6.c0(i * 60)), u41.b0(this), 2131624021, 36);
        }
    }

    public final void k0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                int i2 = aje.X5;
                int v0 = aje.v0(null, i2, false);
                int i3 = aje.c6;
                cke.R((View) arrayList.get(i), aje.e0(v0, aje.v0(null, i3, false)), cke.M(i2), cke.M(i3), null);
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
        getNotificationCenter().b(this, yv7.B5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.B5);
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
                        yv7.f(this.currentAccount).k(yv7.B5, new Object[0]);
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
