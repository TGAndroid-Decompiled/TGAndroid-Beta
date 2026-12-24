package org.telegram.ui;

import android.animation.AnimatorSet;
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
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import j$.util.Comparator$CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements f38 {
    public final int[] H;
    public final int[] I;
    public final int[] J;
    public boolean K;
    public final ArrayList L;
    public final ArrayList M;
    public uo9 a;
    public int addExceptionRow;
    public ba1 b;
    public ca4 c;
    public s58 d;
    public int deleteExceptionsRow;
    public AnimatorSet e;
    public boolean f;
    public boolean h;
    public int importantRow;
    public int lightColorRow;
    public int messagesRow;
    public Boolean n;
    public int newRow;
    public int popupRow;
    public int previewRow;
    public int priorityRow;
    public boolean r;
    public final int s;
    public int showRow;
    public int showSenderRow;
    public int soundRow;
    public int storiesRow;
    public int vibrateRow;
    public ArrayList w;
    public ArrayList x;
    public final HashMap y;

    public NotificationsCustomSettingsActivity(int i, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        super(null);
        this.h = true;
        this.y = new HashMap();
        this.H = new int[]{2131743059, 2131744919, 2131743058, 2131748359, 2131747383};
        this.I = new int[]{2131747743, 2131747380, 2131747381, 2131754219};
        this.J = new int[]{2131747445, 2131747441, 2131747441, 2131747443, 2131747444, 2131747443};
        this.newRow = -1;
        this.showRow = -1;
        this.importantRow = -1;
        this.messagesRow = -1;
        this.storiesRow = -1;
        this.previewRow = -1;
        this.showSenderRow = -1;
        this.soundRow = -1;
        this.addExceptionRow = -1;
        this.deleteExceptionsRow = -1;
        this.lightColorRow = -1;
        this.vibrateRow = -1;
        this.popupRow = -1;
        this.priorityRow = -1;
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.s = i;
        this.w = arrayList2;
        this.x = arrayList;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                v58 v58Var = (v58) this.x.get(i2);
                this.y.put(Long.valueOf(v58Var.d), v58Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                v58 v58Var2 = (v58) this.w.get(i3);
                this.y.put(Long.valueOf(v58Var2.d), v58Var2);
            }
        }
        if (z) {
            w0();
        }
    }

    public static boolean k0(int i, long j) {
        SharedPreferences sharedPreferences = pq7.v1(i).c4;
        if (sharedPreferences.contains("stories_" + j)) {
            return yz6.w("stories_", j, sharedPreferences, true);
        }
        if (sharedPreferences.contains("EnableAllStories")) {
            return sharedPreferences.getBoolean("EnableAllStories", true);
        }
        return q0(i, j);
    }

    public static boolean q0(int i, long j) {
        ArrayList arrayList = new ArrayList(x57.e0(i).m1);
        Collections.sort(arrayList, Comparator$CC.comparingDouble(new l58((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (km3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
                i2 = i3;
            }
        }
        if (i2 >= 0 && i2 >= arrayList.size() - 5) {
            return true;
        }
        return false;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.Z6));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(2131231249);
        v4b v4bVar = this.simpleActionBar;
        if (this.s == -1) {
            v4bVar.setTitle(xo6.M0(2131747474, "NotificationsExceptions"));
        } else {
            v4bVar.setTitle(xo6.M0(2131747486, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 12));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            c5b a = this.simpleActionBar.E().a(0, 2131232517);
            a.N();
            a.H0 = new j40(this, (byte) 18);
            a.setSearchFieldHint(xo6.M0(2131745395, "Search"));
        }
        this.d = new s58(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ca4 ca4Var = new ca4(context, null);
        this.c = ca4Var;
        ca4Var.setTextSize(18);
        this.c.setText(xo6.M0(2131747777, "NoExceptions"));
        this.c.c();
        uo9 uo9Var = new uo9(context, null);
        this.a = uo9Var;
        uo9Var.z1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new di6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, mgf.c(-1.0f, -1));
        frameLayout.addView(this.c, mgf.c(-1.0f, -1));
        uo9 uo9Var2 = this.a;
        ba1 ba1Var = new ba1(this, context, (byte) 1);
        this.b = ba1Var;
        uo9Var2.setAdapter(ba1Var);
        this.a.setOnItemClickListener(new wu6(this, context, (byte) 13));
        n58 n58Var = new n58(this);
        n58Var.c = (short) 150;
        n58Var.e = (short) 350;
        n58Var.f = (short) 0;
        n58Var.g = (short) 0;
        n58Var.d = (short) 0;
        n58Var.C = false;
        n58Var.i = new OvershootInterpolator(1.1f);
        n58Var.o = m93.h;
        n58Var.m = false;
        this.a.setItemAnimator(n58Var);
        this.a.setOnScrollListener(new lk7(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.h0) {
            ba1 ba1Var = this.b;
            if (ba1Var != null) {
                ba1Var.f();
            }
        } else if (i == j38.U0) {
            w0();
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        je2 je2Var = new je2(this, (byte) 5);
        arrayList.add(new p9c(this.a, 16, new Class[]{xr5.class, g5c.class, i5c.class, b7c.class, ewc.class, u48.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        int i = l8c.G6;
        arrayList.add(new p9c(this.a, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i));
        int i2 = l8c.H6;
        arrayList.add(new p9c(this.a, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.a, 0, new Class[]{ewc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, je2Var, l8c.h6));
        arrayList.add(new p9c(this.a, 0, new Class[]{u48.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.a, 0, new Class[]{u48.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.o6));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.j7));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.p6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.l0():void");
    }

    public final void m0(v58 v58Var, View view) {
        String p = h58.p(v58Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        edit.remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(v58Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(v58Var);
        }
        if (q0(this.currentAccount, v58Var.d)) {
            v58Var.f = true;
            v58Var.c = 0;
            this.w.add(v58Var);
        }
        if (view instanceof ewc) {
            ewc ewcVar = (ewc) view;
            ewcVar.f(v58Var, null, ewcVar.W);
        }
        getNotificationsController().c0(v58Var.d, 0L, false);
        y0(true);
    }

    public final int n0() {
        int i = -16776961;
        int i2 = this.s;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4 || i2 == 5) {
                            i = getNotificationsSettings().getInt("ReactionsLed", -16776961);
                        }
                    } else {
                        i = getNotificationsSettings().getInt("StoriesLed", -16776961);
                    }
                } else {
                    i = getNotificationsSettings().getInt("ChannelLed", -16776961);
                }
            } else {
                i = getNotificationsSettings().getInt("MessagesLed", -16776961);
            }
        } else {
            i = getNotificationsSettings().getInt("GroupLed", -16776961);
        }
        for (int i3 = 0; i3 < 9; i3++) {
            if (i5c.f[i3] == i) {
                return i5c.e[i3];
            }
        }
        return i;
    }

    public final String o0() {
        int i;
        int i2 = this.s;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    i = 0;
                } else {
                    i = getNotificationsSettings().getInt("popupChannel", 0);
                }
            } else {
                i = getNotificationsSettings().getInt("popupAll", 0);
            }
        } else {
            i = getNotificationsSettings().getInt("popupGroup", 0);
        }
        int[] iArr = this.I;
        return xo6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        String str;
        Ringtone ringtone;
        if (i2 == -1) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            if (uri != null && (ringtone = RingtoneManager.getRingtone(getParentActivity(), uri)) != null) {
                if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = xo6.M0(2131744804, "SoundDefault");
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            } else {
                str = null;
            }
            SharedPreferences.Editor edit = getNotificationsSettings().edit();
            int i3 = this.s;
            if (i3 == 1) {
                if (str != null && uri != null) {
                    edit.putString("GlobalSound", str);
                    edit.putString("GlobalSoundPath", uri.toString());
                } else {
                    edit.putString("GlobalSound", "NoSound");
                    edit.putString("GlobalSoundPath", "NoSound");
                }
            } else if (i3 == 0) {
                if (str != null && uri != null) {
                    edit.putString("GroupSound", str);
                    edit.putString("GroupSoundPath", uri.toString());
                } else {
                    edit.putString("GroupSound", "NoSound");
                    edit.putString("GroupSoundPath", "NoSound");
                }
            } else if (i3 == 2) {
                if (str != null && uri != null) {
                    edit.putString("ChannelSound", str);
                    edit.putString("ChannelSoundPath", uri.toString());
                } else {
                    edit.putString("ChannelSound", "NoSound");
                    edit.putString("ChannelSoundPath", "NoSound");
                }
            } else if (i3 == 3) {
                if (str != null && uri != null) {
                    edit.putString("StoriesSound", str);
                    edit.putString("StoriesSoundPath", uri.toString());
                } else {
                    edit.putString("StoriesSound", "NoSound");
                    edit.putString("StoriesSoundPath", "NoSound");
                }
            }
            getNotificationsController().g(i3);
            edit.commit();
            getNotificationsController().b0(i3);
            vp9 N = this.a.N(i);
            if (N != null) {
                this.b.t(N, i);
            }
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        y0(true);
    }

    @Override
    public final boolean onFragmentCreate() {
        if (this.s == 3) {
            if (getNotificationsSettings().contains("EnableAllStories")) {
                this.n = Boolean.valueOf(getNotificationsSettings().getBoolean("EnableAllStories", true));
                this.r = false;
                this.h = false;
            } else {
                this.n = null;
                this.r = true;
                this.h = true;
            }
        }
        y0(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, j38.h0);
        getNotificationCenter().n(this, j38.U0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ba1 ba1Var = this.b;
        if (ba1Var != null) {
            ba1Var.f();
        }
        getNotificationCenter().b(this, j38.h0);
        getNotificationCenter().b(this, j38.U0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            z0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final String p0() {
        int i;
        int i2 = this.s;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4 && i2 != 5) {
                            i = 1;
                        } else {
                            i = getNotificationsSettings().getInt("priority_react", 1);
                        }
                    } else {
                        i = getNotificationsSettings().getInt("priority_stories", 1);
                    }
                } else {
                    i = getNotificationsSettings().getInt("priority_channel", 1);
                }
            } else {
                i = getNotificationsSettings().getInt("priority_messages", 1);
            }
        } else {
            i = getNotificationsSettings().getInt("priority_group", 1);
        }
        int[] iArr = this.J;
        return xo6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    public final void r0(android.content.Context r27, android.view.View r28, int r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.r0(android.content.Context, android.view.View, int, float, float):void");
    }

    public final void s0(v58 v58Var, View view) {
        this.simpleActionBar.y(true);
        x0(v58Var, view, true);
    }

    public final void t0(v58 v58Var, View view) {
        this.simpleActionBar.y(true);
        x0(v58Var, view, false);
    }

    public final void u0(java.util.ArrayList r29) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.u0(java.util.ArrayList):void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        ArrayList arrayList;
        if (this.s == 3) {
            x57.e0(this.currentAccount).Q0(true);
            arrayList = new ArrayList(x57.e0(this.currentAccount).m1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new d28(this, arrayList, (byte) 9));
    }

    public final void x0(v58 v58Var, View view, boolean z) {
        int i;
        String p = h58.p(v58Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean q0 = q0(this.currentAccount, v58Var.d);
        if (z) {
            i = Integer.MAX_VALUE;
        } else {
            i = 0;
        }
        v58Var.c = i;
        if (v58Var.f) {
            v58Var.f = false;
            edit.putBoolean(y50.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(v58Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, v58Var);
        } else if (q0) {
            edit.putBoolean(y50.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? !(bool == null || !bool.booleanValue()) : !(bool != null && bool.booleanValue())) {
                m0(v58Var, view);
                return;
            }
            edit.putBoolean(y50.i("stories_", p), !z).commit();
        }
        if (view instanceof ewc) {
            ewc ewcVar = (ewc) view;
            ewcVar.f(v58Var, null, ewcVar.W);
        }
        getNotificationsController().c0(v58Var.d, 0L, false);
        y0(true);
    }

    public final void y0(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        int i2;
        int i3;
        boolean z2;
        String string;
        long j;
        int i4;
        boolean z3;
        Boolean bool;
        this.newRow = -1;
        this.showRow = -1;
        this.importantRow = -1;
        this.messagesRow = -1;
        this.storiesRow = -1;
        this.previewRow = -1;
        this.showSenderRow = -1;
        this.soundRow = -1;
        this.addExceptionRow = -1;
        this.deleteExceptionsRow = -1;
        this.lightColorRow = -1;
        this.popupRow = -1;
        this.vibrateRow = -1;
        this.priorityRow = -1;
        ArrayList arrayList3 = this.L;
        arrayList3.clear();
        ArrayList arrayList4 = this.M;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        SharedPreferences notificationsSettings = getNotificationsSettings();
        int i5 = this.s;
        if (i5 != -1) {
            String M0 = xo6.M0(2131747406, null);
            ?? naVar = new na(0, true);
            naVar.e = M0;
            arrayList4.add(naVar);
            if (i5 == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(q58.b(101, xo6.M0(2131747401, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    String M02 = xo6.M0(2131747403, null);
                    if (this.r && ((bool = this.n) == null || !bool.booleanValue())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList4.add(q58.b(102, M02, z3));
                }
                arrayList4.add(q58.d(-1, xo6.M0(2131744168, null)));
            } else if (i5 != 4 && i5 != 5) {
                if (i5 == 1) {
                    i3 = 2131747400;
                } else if (i5 == 0) {
                    i3 = 2131747404;
                } else {
                    i3 = 2131747405;
                }
                this.showRow = arrayList4.size();
                arrayList4.add(q58.b(100, xo6.M0(i3, null), getNotificationsController().v(i5)));
                arrayList4.add(q58.d(-1, null));
            } else {
                this.messagesRow = arrayList4.size();
                String M03 = xo6.M0(2131747402, null);
                if (!notificationsSettings.getBoolean("EnableReactionsMessages", true)) {
                    i = 2131747408;
                } else if (notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false)) {
                    i = 2131747410;
                } else {
                    i = 2131747409;
                }
                String M04 = xo6.M0(i, null);
                boolean z4 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                ?? naVar2 = new na(6, true);
                naVar2.c = 103;
                naVar2.d = 2131232231;
                naVar2.e = M03;
                naVar2.f = M04;
                naVar2.i = z4;
                arrayList4.add(naVar2);
                this.storiesRow = arrayList4.size();
                String M05 = xo6.M0(2131747399, null);
                if (!notificationsSettings.getBoolean("EnableReactionsStories", true)) {
                    i2 = 2131747408;
                } else if (notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false)) {
                    i2 = 2131747410;
                } else {
                    i2 = 2131747409;
                }
                String M06 = xo6.M0(i2, null);
                boolean z5 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                ?? naVar3 = new na(6, true);
                naVar3.c = 104;
                naVar3.d = 2131232406;
                naVar3.e = M05;
                naVar3.f = M06;
                naVar3.i = z5;
                arrayList4.add(naVar3);
                arrayList4.add(q58.d(-1, null));
            }
            String M07 = xo6.M0(2131745542, null);
            ?? naVar4 = new na(0, true);
            naVar4.e = M07;
            arrayList4.add(naVar4);
            arrayList4.size();
            if (i5 == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(q58.b(0, xo6.M0(2131747495, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
            } else if (i5 != 4 && i5 != 5) {
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            z2 = false;
                        } else {
                            z2 = notificationsSettings.getBoolean("EnablePreviewChannel", true);
                        }
                    } else {
                        z2 = notificationsSettings.getBoolean("EnablePreviewAll", true);
                    }
                } else {
                    z2 = notificationsSettings.getBoolean("EnablePreviewGroup", true);
                }
                this.previewRow = arrayList4.size();
                arrayList4.add(q58.b(0, xo6.M0(2131748173, null), z2));
            } else {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(q58.b(0, xo6.M0(2131747495, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            }
            this.soundRow = arrayList4.size();
            String M08 = xo6.M0(2131744807, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M09 = xo6.M0(2131744804, "SoundDefault");
            arrayList = arrayList3;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 3) {
                        if (i5 != 4 && i5 != 5) {
                            string = notificationsSettings2.getString("ChannelSound", M09);
                            j = notificationsSettings2.getLong("ChannelDocId", 0L);
                        } else {
                            string = notificationsSettings2.getString("ReactionSound", M09);
                            j = notificationsSettings2.getLong("ReactionSoundDocId", 0L);
                        }
                    } else {
                        string = notificationsSettings2.getString("StoriesSound", M09);
                        j = notificationsSettings2.getLong("StoriesSoundDocId", 0L);
                    }
                } else {
                    string = notificationsSettings2.getString("GlobalSound", M09);
                    j = notificationsSettings2.getLong("GlobalSoundDocId", 0L);
                }
            } else {
                string = notificationsSettings2.getString("GroupSound", M09);
                j = notificationsSettings2.getLong("GroupSoundDocId", 0L);
            }
            long j2 = j;
            if (j2 != 0) {
                TLRPC.Document c = getMediaDataController().D0.c(j2);
                if (c == null) {
                    string = xo6.M0(2131751602, "CustomSound");
                } else {
                    string = a68.n0(c, ok4.D(c));
                }
            } else if (string.equals("NoSound")) {
                string = xo6.M0(2131747717, "NoSound");
            } else if (string.equals("Default")) {
                string = xo6.M0(2131744804, "SoundDefault");
            }
            arrayList4.add(q58.c(3, M08, string));
            if (this.K) {
                this.lightColorRow = arrayList4.size();
                String M010 = xo6.M0(2131748625, "LedColor");
                int n0 = n0();
                ?? naVar5 = new na(3, true);
                naVar5.e = M010;
                naVar5.h = n0;
                arrayList4.add(naVar5);
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                if (i5 != 4 && i5 != 5) {
                                    i4 = 0;
                                } else {
                                    i4 = notificationsSettings.getInt("vibrate_react", 0);
                                }
                            } else {
                                i4 = notificationsSettings.getInt("vibrate_stories", 0);
                            }
                        } else {
                            i4 = notificationsSettings.getInt("vibrate_channel", 0);
                        }
                    } else {
                        i4 = notificationsSettings.getInt("vibrate_messages", 0);
                    }
                } else {
                    i4 = notificationsSettings.getInt("vibrate_group", 0);
                }
                this.vibrateRow = arrayList4.size();
                String M011 = xo6.M0(2131743060, "Vibrate");
                int[] iArr = this.H;
                arrayList4.add(q58.c(1, M011, xo6.M0(iArr[Utilities.j(i4, iArr.length - 1, 0)], null)));
                if (i5 == 1 || i5 == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(q58.c(2, xo6.M0(2131746659, "PopupNotification"), o0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(q58.c(4, xo6.M0(2131747468, "NotificationsImportance"), p0()));
                String M012 = xo6.M0(2131747407, null);
                ?? naVar6 = new na(8, true);
                naVar6.e = M012;
                naVar6.d = 0;
                arrayList4.add(naVar6);
            } else {
                String M013 = xo6.M0(2131747398, null);
                ?? naVar7 = new na(8, true);
                naVar7.e = M013;
                naVar7.d = 1;
                arrayList4.add(naVar7);
            }
            arrayList4.size();
            arrayList4.add(q58.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i5 != 4 && i5 != 5) {
            if (i5 != -1) {
                this.addExceptionRow = arrayList4.size();
                String M014 = xo6.M0(2131747485, "NotificationsAddAnException");
                ?? naVar8 = new na(7, true);
                naVar8.c = 6;
                naVar8.d = 2131232114;
                naVar8.e = M014;
                arrayList4.add(naVar8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i6 = 0; i6 < this.w.size(); i6++) {
                    ?? naVar9 = new na(2, true);
                    naVar9.g = (v58) this.w.get(i6);
                    arrayList4.add(naVar9);
                }
            }
            if (this.x != null) {
                for (int i7 = 0; i7 < this.x.size(); i7++) {
                    ?? naVar10 = new na(2, true);
                    naVar10.g = (v58) this.x.get(i7);
                    arrayList4.add(naVar10);
                }
            }
            arrayList4.size();
            if (i5 != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(q58.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M015 = xo6.M0(2131747477, "NotificationsDeleteAllException");
                ?? naVar11 = new na(7, true);
                naVar11.c = 7;
                naVar11.d = 0;
                naVar11.e = M015;
                arrayList4.add(naVar11);
            }
        }
        ba1 ba1Var = this.b;
        if (ba1Var != null) {
            if (z) {
                ba1Var.E(arrayList, arrayList4);
            } else {
                ba1Var.f();
            }
        }
    }

    public final void z0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.a != null) {
                int v0 = l8c.v0(null, l8c.s6, false);
                int v02 = l8c.v0(null, l8c.Rl, false);
                for (int i = 0; i < 4; i++) {
                    if (i == 0) {
                        attachedScrapChildCount = this.a.getChildCount();
                    } else {
                        uo9 uo9Var = this.a;
                        if (i == 1) {
                            attachedScrapChildCount = uo9Var.getHiddenChildCount();
                        } else if (i == 2) {
                            attachedScrapChildCount = uo9Var.getCachedChildCount();
                        } else {
                            attachedScrapChildCount = uo9Var.getAttachedScrapChildCount();
                        }
                    }
                    for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                        if (i == 0) {
                            R = this.a.getChildAt(i2);
                        } else {
                            uo9 uo9Var2 = this.a;
                            if (i == 1) {
                                R = uo9Var2.Z(i2);
                            } else if (i == 2) {
                                R = uo9Var2.S(i2);
                            } else {
                                R = uo9Var2.R(i2);
                            }
                        }
                        if (R instanceof ewc) {
                            ewc ewcVar = (ewc) R;
                            ewcVar.e0 = true;
                            ewcVar.U = v0;
                            ewcVar.V = v02;
                            if (i != 0) {
                                ((ewc) R).i(0);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
