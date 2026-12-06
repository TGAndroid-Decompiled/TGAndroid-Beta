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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class z70 extends e implements ut7 {
    public y70 a;
    public y70 b;
    public y70 c;
    public y70 d;
    public y70 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public q5a r;

    public z70() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    public final int Z() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((y70) arrayList.get(i)).b.f) {
                    return ((y70) arrayList.get(i)).e;
                }
                i++;
            } else {
                return this.n;
            }
        }
    }

    public final void a0(int i, boolean z) {
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        Fade fade = new Fade(1);
        fade.setDuration(150L);
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(changeBounds).addTransition(fade);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) n63.f);
        TransitionManager.beginDelayedTransition(this.f, transitionSet);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                if (((y70) arrayList.get(i2)).e == i) {
                    b0((View) arrayList.get(i2), z);
                    return;
                }
                i2++;
            } else {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((y70) arrayList.get(i3)).d) {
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
                    } else if (i < ((y70) arrayList.get(i4)).e) {
                        size = i4 + 1;
                        break;
                    } else {
                        i4++;
                    }
                }
                ?? k99Var = new k99(getParentActivity(), null);
                k99Var.d = true;
                k99Var.e = i;
                k99Var.c(fg6.a0("AutoDeleteAfterShort", null, 2131753857, fg6.c0(i * 60)), false, true);
                arrayList.add(size, k99Var);
                this.f.addView((View) k99Var, size);
                c0();
                b0(k99Var, z);
                return;
            }
        }
    }

    public final void b0(View view, boolean z) {
        int i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) == view) {
                ((y70) arrayList.get(i2)).a(true, this.fragmentBeginToShow);
            } else {
                ((y70) arrayList.get(i2)).a(false, this.fragmentBeginToShow);
            }
            i2++;
        }
        if (z && (i = ((y70) view).e) > 0) {
            f10.v(fg6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753842, fg6.c0(i * 60)), h41.b0(this), 2131624021, 36);
        }
    }

    public final void c0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                int i2 = svb.d6;
                int x0 = svb.x0(null, i2, false);
                int i3 = svb.i6;
                qwb.R((View) arrayList.get(i), svb.g0(x0, svb.x0(null, i3, false)), qwb.M(i2), qwb.M(i3), null);
                ((y70) arrayList.get(i)).setOnClickListener(new k1(this, (byte) 13));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(fg6.M0(2131753835, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(getParentActivity(), (byte) 9);
        q5a q5aVar = new q5a(getParentActivity(), u1Var, this.resourceProvider, true);
        this.r = q5aVar;
        q5aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        u1Var.setOrientation(1);
        this.r.addView(u1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        qab qabVar = new qab(context, this.currentAccount);
        qabVar.setStickerNum(10);
        frameLayout2.addView(qabVar, n0f.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        u1Var.addView(frameLayout2, n0f.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        qwb.h(svb.d6, null, this.f);
        u1Var.addView(this.f, n0f.o(-1, -2));
        vj5 vj5Var = new vj5(getParentActivity());
        vj5Var.setText(fg6.M0(2131748331, null));
        this.f.addView(vj5Var);
        ?? k99Var = new k99(getParentActivity(), null);
        this.a = k99Var;
        k99Var.c(fg6.M0(2131745034, null), false, true);
        y70 y70Var = this.a;
        y70Var.e = 0;
        this.f.addView(y70Var);
        ?? k99Var2 = new k99(getParentActivity(), null);
        this.b = k99Var2;
        k99Var2.c(fg6.M0(2131753860, null), false, true);
        y70 y70Var2 = this.b;
        y70Var2.e = 1440;
        this.f.addView(y70Var2);
        ?? k99Var3 = new k99(getParentActivity(), null);
        this.c = k99Var3;
        k99Var3.c(fg6.M0(2131753858, null), false, true);
        y70 y70Var3 = this.c;
        y70Var3.e = 10080;
        this.f.addView(y70Var3);
        ?? k99Var4 = new k99(getParentActivity(), null);
        this.d = k99Var4;
        k99Var4.c(fg6.M0(2131753859, null), false, true);
        y70 y70Var4 = this.d;
        y70Var4.e = 44640;
        this.f.addView(y70Var4);
        ?? k99Var5 = new k99(getParentActivity(), null);
        this.e = k99Var5;
        k99Var5.c(fg6.M0(2131745207, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        y70 y70Var5 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(y70Var5);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        c0();
        atb atbVar = new atb(12, this.resourceProvider, context);
        atbVar.setText(ul.P2(fg6.M0(2131749300, null), -1, 0, new p1(this, (byte) 6), null));
        u1Var.addView(atbVar, n0f.o(-1, -2));
        a0(this.n, false);
        return this.fragmentView;
    }

    @Override
    public final q5a getScrollViewForSimpleGlass() {
        return this.r;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        int i = getUserConfig().q0;
        this.n = i;
        if (i < 0) {
            this.n = 0;
        }
        getUserConfig().s();
        getNotificationCenter().b(this, yt7.x5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yt7.x5);
    }

    @Override
    public final void onPause() {
        super.onPause();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((y70) arrayList.get(i)).b.f) {
                    if (((y70) arrayList.get(i)).e != this.n) {
                        this.n = ((y70) arrayList.get(i)).e;
                        TLRPC.TL_messages_setDefaultHistoryTTL tL_messages_setDefaultHistoryTTL = new TLRPC.TL_messages_setDefaultHistoryTTL();
                        tL_messages_setDefaultHistoryTTL.period = ((y70) arrayList.get(i)).e * 60;
                        getConnectionsManager().sendRequest(tL_messages_setDefaultHistoryTTL, new Object());
                        getUserConfig().q0 = this.n;
                        yt7.f(this.currentAccount).k(yt7.x5, new Object[0]);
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
