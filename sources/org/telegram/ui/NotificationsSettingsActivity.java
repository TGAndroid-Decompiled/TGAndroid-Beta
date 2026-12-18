package org.telegram.ui;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
public class NotificationsSettingsActivity extends org.telegram.ui.ActionBar.e implements r18 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public bn9 a;
    public boolean a0;
    private int accountsAllRow;
    public boolean b;
    public boolean b0;
    private int badgeNumberMessagesRow;
    private int badgeNumberMutedRow;
    private int badgeNumberShowRow;
    public w92 c;
    private int channelsRow;
    private int contactJoinedRow;
    public ArrayList d;
    public ArrayList e;
    public ArrayList f;
    private int groupRow;
    public ArrayList h;
    private int inappPreviewRow;
    private int inappPriorityRow;
    private int inappSoundRow;
    private int inappVibrateRow;
    private int inchatSoundRow;
    public ArrayList n;
    private int pinnedMessageRow;
    private int privateRow;
    public int r;
    private int reactionsRow;
    private int resetNotificationsRow;
    public int s;
    private int storiesRow;
    public int w;
    public int x;
    public int y;

    public NotificationsSettingsActivity() {
        super(null);
        this.b = false;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = null;
        this.Y = 0;
    }

    public final void H0(float r23, int r24, android.view.View r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsSettingsActivity.H0(float, int, android.view.View):void");
    }

    public final void I0() {
        getMessagesController().getClass();
        this.b = false;
        SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
        edit.clear();
        edit.commit();
        this.e.clear();
        this.d.clear();
        this.c.f();
        if (getParentActivity() != null) {
            Toast.makeText(getParentActivity(), on6.M0(2131745697, "ResetNotificationsText"), 0).show();
        }
        sr7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new qp7(messagesStorage, (byte) 14));
    }

    public final void J0() {
        if (this.b) {
            return;
        }
        this.b = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetNotifySettings(), new ic5(this, (byte) 16));
    }

    public final void K0(int i, int i2) {
        int i3 = 5;
        if (i2 != 1) {
            if (i2 == 2) {
                i3 = 10;
            } else if (i2 == 3) {
                i3 = 30;
            } else if (i2 == 4) {
                i3 = 60;
            } else if (i2 == 5) {
                i3 = 120;
            } else if (i2 == 6) {
                i3 = 240;
            } else {
                i3 = 0;
            }
        }
        ep7.s1(this.currentAccount).c4.edit().putInt("repeat_messages", i3).commit();
        this.b0 = true;
        this.c.g(i);
    }

    public final void L0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, ArrayList arrayList7, ArrayList arrayList8, wy2 wy2Var) {
        ep7.s1(this.currentAccount).k4(arrayList, true);
        ep7.s1(this.currentAccount).d4(arrayList2, true);
        ep7.s1(this.currentAccount).h4(arrayList3);
        this.d = arrayList4;
        this.e = arrayList5;
        this.f = arrayList6;
        this.h = arrayList7;
        this.n = arrayList8;
        w92 w92Var = this.c;
        if (w92Var != null) {
            w92Var.g(this.privateRow);
            this.c.g(this.groupRow);
            this.c.g(this.channelsRow);
            this.c.g(this.storiesRow);
        }
        if (wy2Var != null) {
            wy2Var.run();
        }
    }

    public final void M0(java.util.ArrayList r29, defpackage.wy2 r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsSettingsActivity.M0(java.util.ArrayList, wy2):void");
    }

    public final void N0(wy2 wy2Var) {
        l47.d0(this.currentAccount).P0(true);
        sr7.a0(this.currentAccount).a.b(new ln7(this, new ArrayList(l47.d0(this.currentAccount).m1), wy2Var, (byte) 21));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131747528, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 13));
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.a = bn9Var;
        bn9Var.y1();
        this.a.setItemAnimator(null);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        this.a.setLayoutManager(new zs((byte) 9, 1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, zdf.c(-1.0f, -1));
        bn9 bn9Var2 = this.a;
        w92 w92Var = new w92(this, context, (byte) 7);
        this.c = w92Var;
        bn9Var2.setAdapter(w92Var);
        this.a.setOnItemClickListener(new e48(this));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.h0) {
            this.c.f();
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.a, 16, new Class[]{qq5.class, f3c.class, m3c.class, z4c.class, g38.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        int i = j6c.G6;
        arrayList.add(new o7c(this.a, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.H6;
        arrayList.add(new o7c(this.a, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.a, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.a, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        String str;
        Ringtone ringtone;
        if (i2 == -1) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            if (uri != null && (ringtone = RingtoneManager.getRingtone(getParentActivity(), uri)) != null) {
                if (i == this.M) {
                    if (uri.equals(Settings.System.DEFAULT_RINGTONE_URI)) {
                        str = on6.M0(2131751558, "DefaultRingtone");
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = on6.M0(2131744878, "SoundDefault");
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            } else {
                str = null;
            }
            SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
            if (i == this.M) {
                if (str != null && uri != null) {
                    edit.putString("CallsRingtone", str);
                    edit.putString("CallsRingtonePath", uri.toString());
                } else {
                    edit.putString("CallsRingtone", "NoSound");
                    edit.putString("CallsRingtonePath", "NoSound");
                }
                this.a0 = true;
            }
            edit.commit();
            this.c.g(i);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ep7 s1 = ep7.s1(this.currentAccount);
        if (!s1.q2) {
            s1.q2 = true;
            s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new pj7(s1, (byte) 13));
        }
        N0(null);
        if (ztc.c() > 1) {
            int i = this.Y;
            this.r = i;
            this.accountsAllRow = i + 1;
            this.Y = i + 3;
            this.s = i + 2;
        } else {
            this.r = -1;
            this.accountsAllRow = -1;
            this.s = -1;
        }
        int i2 = this.Y;
        this.y = i2;
        this.privateRow = i2 + 1;
        this.groupRow = i2 + 2;
        this.channelsRow = i2 + 3;
        this.storiesRow = i2 + 4;
        this.reactionsRow = i2 + 5;
        this.H = i2 + 6;
        this.K = i2 + 7;
        this.L = i2 + 8;
        this.M = i2 + 9;
        this.N = i2 + 10;
        this.R = i2 + 11;
        this.badgeNumberShowRow = i2 + 12;
        this.badgeNumberMutedRow = i2 + 13;
        this.badgeNumberMessagesRow = i2 + 14;
        this.S = i2 + 15;
        this.I = i2 + 16;
        this.inappSoundRow = i2 + 17;
        this.inappVibrateRow = i2 + 18;
        this.inappPreviewRow = i2 + 19;
        this.inchatSoundRow = i2 + 20;
        this.inappPriorityRow = i2 + 21;
        this.J = i2 + 22;
        this.O = i2 + 23;
        this.contactJoinedRow = i2 + 24;
        this.pinnedMessageRow = i2 + 25;
        this.P = i2 + 26;
        this.Q = i2 + 27;
        this.w = i2 + 28;
        this.x = i2 + 29;
        this.T = -1;
        this.U = i2 + 30;
        this.V = i2 + 31;
        this.W = i2 + 32;
        this.resetNotificationsRow = i2 + 33;
        this.Y = i2 + 35;
        this.X = i2 + 34;
        v18.f(this.currentAccount).b(this, v18.h0);
        ep7 messagesController = getMessagesController();
        messagesController.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new pj7(messagesController, (byte) 16));
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.h0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        w92 w92Var = this.c;
        if (w92Var != null) {
            w92Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
