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
public final class w70 extends e implements kp7 {
    public v70 a;
    public v70 b;
    public v70 c;
    public v70 d;
    public v70 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public g1a r;

    public w70() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    public final int Z() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((v70) arrayList.get(i)).b.f) {
                    return ((v70) arrayList.get(i)).e;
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
        transitionSet.setInterpolator((TimeInterpolator) r53.f);
        TransitionManager.beginDelayedTransition(this.f, transitionSet);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                if (((v70) arrayList.get(i2)).e == i) {
                    b0((View) arrayList.get(i2), z);
                    return;
                }
                i2++;
            } else {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((v70) arrayList.get(i3)).d) {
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
                    } else if (i < ((v70) arrayList.get(i4)).e) {
                        size = i4 + 1;
                        break;
                    } else {
                        i4++;
                    }
                }
                ?? x49Var = new x49(getParentActivity(), null);
                x49Var.d = true;
                x49Var.e = i;
                x49Var.c(nd6.a0("AutoDeleteAfterShort", null, 2131753833, nd6.c0(i * 60)), false, true);
                arrayList.add(size, x49Var);
                this.f.addView((View) x49Var, size);
                c0();
                b0(x49Var, z);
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
                ((v70) arrayList.get(i2)).a(true, this.fragmentBeginToShow);
            } else {
                ((v70) arrayList.get(i2)).a(false, this.fragmentBeginToShow);
            }
            i2++;
        }
        if (z && (i = ((v70) view).e) > 0) {
            b10.v(nd6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753818, nd6.c0(i * 60)), d41.b0(this), 2131624021, 36);
        }
    }

    public final void c0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                int i2 = brb.d6;
                int w0 = brb.w0(null, i2, false);
                int i3 = brb.i6;
                asb.R((View) arrayList.get(i), brb.g0(w0, brb.w0(null, i3, false)), asb.M(i2), asb.M(i3), null);
                ((v70) arrayList.get(i)).setOnClickListener(new k1(this, (byte) 14));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setTitle(nd6.M0(2131753811, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(getParentActivity(), (byte) 9);
        g1a g1aVar = new g1a(getParentActivity(), u1Var, this.resourceProvider, true);
        this.r = g1aVar;
        g1aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        u1Var.setOrientation(1);
        this.r.addView(u1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        w5b w5bVar = new w5b(context, this.currentAccount);
        w5bVar.setStickerNum(10);
        frameLayout2.addView(w5bVar, dve.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        u1Var.addView(frameLayout2, dve.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        asb.h(brb.d6, null, this.f);
        u1Var.addView(this.f, dve.o(-1, -2));
        fh5 fh5Var = new fh5(getParentActivity());
        fh5Var.setText(nd6.M0(2131748309, null));
        this.f.addView(fh5Var);
        ?? x49Var = new x49(getParentActivity(), null);
        this.a = x49Var;
        x49Var.c(nd6.M0(2131745057, null), false, true);
        v70 v70Var = this.a;
        v70Var.e = 0;
        this.f.addView(v70Var);
        ?? x49Var2 = new x49(getParentActivity(), null);
        this.b = x49Var2;
        x49Var2.c(nd6.M0(2131753836, null), false, true);
        v70 v70Var2 = this.b;
        v70Var2.e = 1440;
        this.f.addView(v70Var2);
        ?? x49Var3 = new x49(getParentActivity(), null);
        this.c = x49Var3;
        x49Var3.c(nd6.M0(2131753834, null), false, true);
        v70 v70Var3 = this.c;
        v70Var3.e = 10080;
        this.f.addView(v70Var3);
        ?? x49Var4 = new x49(getParentActivity(), null);
        this.d = x49Var4;
        x49Var4.c(nd6.M0(2131753835, null), false, true);
        v70 v70Var4 = this.d;
        v70Var4.e = 44640;
        this.f.addView(v70Var4);
        ?? x49Var5 = new x49(getParentActivity(), null);
        this.e = x49Var5;
        x49Var5.c(nd6.M0(2131745230, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        v70 v70Var5 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(v70Var5);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        c0();
        job jobVar = new job(12, this.resourceProvider, context);
        jobVar.setText(hm.N2(nd6.M0(2131749275, null), -1, 0, new p1(this, (byte) 5), null));
        u1Var.addView(jobVar, dve.o(-1, -2));
        a0(this.n, false);
        return this.fragmentView;
    }

    @Override
    public final g1a getScrollViewForSimpleGlass() {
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
        getNotificationCenter().b(this, op7.v5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.v5);
    }

    @Override
    public final void onPause() {
        super.onPause();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((v70) arrayList.get(i)).b.f) {
                    if (((v70) arrayList.get(i)).e != this.n) {
                        this.n = ((v70) arrayList.get(i)).e;
                        TLRPC.TL_messages_setDefaultHistoryTTL tL_messages_setDefaultHistoryTTL = new TLRPC.TL_messages_setDefaultHistoryTTL();
                        tL_messages_setDefaultHistoryTTL.period = ((v70) arrayList.get(i)).e * 60;
                        getConnectionsManager().sendRequest(tL_messages_setDefaultHistoryTTL, new Object());
                        getUserConfig().q0 = this.n;
                        op7.f(this.currentAccount).k(op7.v5, new Object[0]);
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
