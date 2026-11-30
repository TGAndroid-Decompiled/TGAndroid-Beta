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
public final class w60 extends e implements hq7 {
    public v60 a;
    public v60 b;
    public v60 c;
    public v60 d;
    public v60 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public f2a r;

    public w60() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    public final int Y() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((v60) arrayList.get(i)).b.f) {
                    return ((v60) arrayList.get(i)).e;
                }
                i++;
            } else {
                return this.n;
            }
        }
    }

    public final void Z(int i, boolean z) {
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        Fade fade = new Fade(1);
        fade.setDuration(150L);
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(changeBounds).addTransition(fade);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) v43.f);
        TransitionManager.beginDelayedTransition(this.f, transitionSet);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                if (((v60) arrayList.get(i2)).e == i) {
                    a0((View) arrayList.get(i2), z);
                    return;
                }
                i2++;
            } else {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((v60) arrayList.get(i3)).d) {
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
                    } else if (i < ((v60) arrayList.get(i4)).e) {
                        size = i4 + 1;
                        break;
                    } else {
                        i4++;
                    }
                }
                ?? w59Var = new w59(getParentActivity(), null);
                w59Var.d = true;
                w59Var.e = i;
                w59Var.c(xd6.a0("AutoDeleteAfterShort", null, 2131753857, xd6.c0(i * 60)), false, true);
                arrayList.add(size, w59Var);
                this.f.addView((View) w59Var, size);
                b0();
                a0(w59Var, z);
                return;
            }
        }
    }

    public final void a0(View view, boolean z) {
        int i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) == view) {
                ((v60) arrayList.get(i2)).a(true, this.fragmentBeginToShow);
            } else {
                ((v60) arrayList.get(i2)).a(false, this.fragmentBeginToShow);
            }
            i2++;
        }
        if (z && (i = ((v60) view).e) > 0) {
            b00.v(xd6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753842, xd6.c0(i * 60)), e31.b0(this), 2131624021, 36);
        }
    }

    public final void b0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                int i2 = xrb.d6;
                int w0 = xrb.w0(null, i2, false);
                int i3 = xrb.i6;
                vsb.R((View) arrayList.get(i), xrb.g0(w0, xrb.w0(null, i3, false)), vsb.M(i2), vsb.M(i3), null);
                ((v60) arrayList.get(i)).setOnClickListener(new k1(this, (byte) 13));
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
        this.simpleActionBar.setTitle(xd6.M0(2131753835, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(getParentActivity(), (byte) 9);
        f2a f2aVar = new f2a(getParentActivity(), u1Var, this.resourceProvider, true);
        this.r = f2aVar;
        f2aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        u1Var.setOrientation(1);
        this.r.addView(u1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        v6b v6bVar = new v6b(context, this.currentAccount);
        v6bVar.setStickerNum(10);
        frameLayout2.addView(v6bVar, rwe.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        u1Var.addView(frameLayout2, rwe.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        vsb.h(xrb.d6, null, this.f);
        u1Var.addView(this.f, rwe.o(-1, -2));
        oh5 oh5Var = new oh5(getParentActivity());
        oh5Var.setText(xd6.M0(2131748333, null));
        this.f.addView(oh5Var);
        ?? w59Var = new w59(getParentActivity(), null);
        this.a = w59Var;
        w59Var.c(xd6.M0(2131745081, null), false, true);
        v60 v60Var = this.a;
        v60Var.e = 0;
        this.f.addView(v60Var);
        ?? w59Var2 = new w59(getParentActivity(), null);
        this.b = w59Var2;
        w59Var2.c(xd6.M0(2131753860, null), false, true);
        v60 v60Var2 = this.b;
        v60Var2.e = 1440;
        this.f.addView(v60Var2);
        ?? w59Var3 = new w59(getParentActivity(), null);
        this.c = w59Var3;
        w59Var3.c(xd6.M0(2131753858, null), false, true);
        v60 v60Var3 = this.c;
        v60Var3.e = 10080;
        this.f.addView(v60Var3);
        ?? w59Var4 = new w59(getParentActivity(), null);
        this.d = w59Var4;
        w59Var4.c(xd6.M0(2131753859, null), false, true);
        v60 v60Var4 = this.d;
        v60Var4.e = 44640;
        this.f.addView(v60Var4);
        ?? w59Var5 = new w59(getParentActivity(), null);
        this.e = w59Var5;
        w59Var5.c(xd6.M0(2131745254, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        v60 v60Var5 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(v60Var5);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        b0();
        fpb fpbVar = new fpb(12, this.resourceProvider, context);
        fpbVar.setText(hl.O2(xd6.M0(2131749299, null), -1, 0, new p1(this, (byte) 5), null));
        u1Var.addView(fpbVar, rwe.o(-1, -2));
        Z(this.n, false);
        return this.fragmentView;
    }

    @Override
    public final f2a getScrollViewForSimpleGlass() {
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
        getNotificationCenter().b(this, lq7.v5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, lq7.v5);
    }

    @Override
    public final void onPause() {
        super.onPause();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((v60) arrayList.get(i)).b.f) {
                    if (((v60) arrayList.get(i)).e != this.n) {
                        this.n = ((v60) arrayList.get(i)).e;
                        TLRPC.TL_messages_setDefaultHistoryTTL tL_messages_setDefaultHistoryTTL = new TLRPC.TL_messages_setDefaultHistoryTTL();
                        tL_messages_setDefaultHistoryTTL.period = ((v60) arrayList.get(i)).e * 60;
                        getConnectionsManager().sendRequest(tL_messages_setDefaultHistoryTTL, new Object());
                        getUserConfig().q0 = this.n;
                        lq7.f(this.currentAccount).k(lq7.v5, new Object[0]);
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
