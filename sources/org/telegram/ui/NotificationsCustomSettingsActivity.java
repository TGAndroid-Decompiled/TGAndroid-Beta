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
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements r28 {
    public final int[] H;
    public final int[] I;
    public final int[] J;
    public boolean K;
    public final ArrayList L;
    public final ArrayList M;
    public un9 a;
    public int addExceptionRow;
    public z91 b;
    public aa4 c;
    public e58 d;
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
        this.H = new int[]{2131743062, 2131744922, 2131743061, 2131748362, 2131747386};
        this.I = new int[]{2131747746, 2131747383, 2131747384, 2131754219};
        this.J = new int[]{2131747448, 2131747444, 2131747444, 2131747446, 2131747447, 2131747446};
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
                h58 h58Var = (h58) this.x.get(i2);
                this.y.put(Long.valueOf(h58Var.d), h58Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                h58 h58Var2 = (h58) this.w.get(i3);
                this.y.put(Long.valueOf(h58Var2.d), h58Var2);
            }
        }
        if (z) {
            w0();
        }
    }

    public static boolean k0(int i, long j) {
        SharedPreferences sharedPreferences = cq7.w1(i).c4;
        if (sharedPreferences.contains("stories_" + j)) {
            return jz6.x("stories_", j, sharedPreferences, true);
        }
        if (sharedPreferences.contains("EnableAllStories")) {
            return sharedPreferences.getBoolean("EnableAllStories", true);
        }
        return q0(i, j);
    }

    public static boolean q0(int i, long j) {
        ArrayList arrayList = new ArrayList(i57.e0(i).m1);
        Collections.sort(arrayList, Comparator$CC.comparingDouble(new x48((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (im3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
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
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.Z6));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(2131231249);
        v3b v3bVar = this.simpleActionBar;
        if (this.s == -1) {
            v3bVar.setTitle(uo6.M0(2131747477, "NotificationsExceptions"));
        } else {
            v3bVar.setTitle(uo6.M0(2131747489, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 12));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            c4b a = this.simpleActionBar.F().a(0, 2131232517);
            a.N();
            a.H0 = new j40(this, (byte) 18);
            a.setSearchFieldHint(uo6.M0(2131745398, "Search"));
        }
        this.d = new e58(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        aa4 aa4Var = new aa4(context, null);
        this.c = aa4Var;
        aa4Var.setTextSize(18);
        this.c.setText(uo6.M0(2131747780, "NoExceptions"));
        this.c.c();
        un9 un9Var = new un9(context, null);
        this.a = un9Var;
        un9Var.z1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new bi6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, eff.c(-1.0f, -1));
        frameLayout.addView(this.c, eff.c(-1.0f, -1));
        un9 un9Var2 = this.a;
        z91 z91Var = new z91(this, context, (byte) 1);
        this.b = z91Var;
        un9Var2.setAdapter(z91Var);
        this.a.setOnItemClickListener(new tu6(this, context, (byte) 13));
        z48 z48Var = new z48(this);
        z48Var.c = (short) 150;
        z48Var.e = (short) 350;
        z48Var.f = (short) 0;
        z48Var.g = (short) 0;
        z48Var.d = (short) 0;
        z48Var.C = false;
        z48Var.i = new OvershootInterpolator(1.1f);
        z48Var.o = k93.h;
        z48Var.m = false;
        this.a.setItemAnimator(z48Var);
        this.a.setOnScrollListener(new wj7(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.h0) {
            z91 z91Var = this.b;
            if (z91Var != null) {
                z91Var.f();
            }
        } else if (i == v28.U0) {
            w0();
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ie2 ie2Var = new ie2(this, (byte) 5);
        arrayList.add(new h8c(this.a, 16, new Class[]{tr5.class, a4c.class, c4c.class, u5c.class, vuc.class, g48.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        int i = d7c.G6;
        arrayList.add(new h8c(this.a, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i));
        int i2 = d7c.H6;
        arrayList.add(new h8c(this.a, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.a, 0, new Class[]{vuc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ie2Var, d7c.h6));
        arrayList.add(new h8c(this.a, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.a, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.a, 262144, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.o6));
        arrayList.add(new h8c(this.a, 262144, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.j7));
        arrayList.add(new h8c(this.a, 262144, new Class[]{w3c.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.p6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.l0():void");
    }

    public final void m0(h58 h58Var, View view) {
        String p = t48.p(h58Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        edit.remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(h58Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(h58Var);
        }
        if (q0(this.currentAccount, h58Var.d)) {
            h58Var.f = true;
            h58Var.c = 0;
            this.w.add(h58Var);
        }
        if (view instanceof vuc) {
            vuc vucVar = (vuc) view;
            vucVar.f(h58Var, null, vucVar.W);
        }
        getNotificationsController().c0(h58Var.d, 0L, false);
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
            if (c4c.f[i3] == i) {
                return c4c.e[i3];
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
        return uo6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        String str;
        Ringtone ringtone;
        if (i2 == -1) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            if (uri != null && (ringtone = RingtoneManager.getRingtone(getParentActivity(), uri)) != null) {
                if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = uo6.M0(2131744807, "SoundDefault");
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
            vo9 N = this.a.N(i);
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
        getNotificationCenter().n(this, v28.h0);
        getNotificationCenter().n(this, v28.U0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        z91 z91Var = this.b;
        if (z91Var != null) {
            z91Var.f();
        }
        getNotificationCenter().b(this, v28.h0);
        getNotificationCenter().b(this, v28.U0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            z0();
        } catch (Exception e) {
            rk4.g(e, true);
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
        return uo6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    public final void r0(android.content.Context r27, android.view.View r28, int r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.r0(android.content.Context, android.view.View, int, float, float):void");
    }

    public final void s0(h58 h58Var, View view) {
        this.simpleActionBar.z(true);
        x0(h58Var, view, true);
    }

    public final void t0(h58 h58Var, View view) {
        this.simpleActionBar.z(true);
        x0(h58Var, view, false);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(java.util.ArrayList r29) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.v0(java.util.ArrayList):void");
    }

    public final void w0() {
        ArrayList arrayList;
        if (this.s == 3) {
            i57.e0(this.currentAccount).Q0(true);
            arrayList = new ArrayList(i57.e0(this.currentAccount).m1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new t18(this, arrayList, (byte) 8));
    }

    public final void x0(h58 h58Var, View view, boolean z) {
        int i;
        String p = t48.p(h58Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean q0 = q0(this.currentAccount, h58Var.d);
        if (z) {
            i = Integer.MAX_VALUE;
        } else {
            i = 0;
        }
        h58Var.c = i;
        if (h58Var.f) {
            h58Var.f = false;
            edit.putBoolean(y50.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(h58Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, h58Var);
        } else if (q0) {
            edit.putBoolean(y50.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? !(bool == null || !bool.booleanValue()) : !(bool != null && bool.booleanValue())) {
                m0(h58Var, view);
                return;
            }
            edit.putBoolean(y50.i("stories_", p), !z).commit();
        }
        if (view instanceof vuc) {
            vuc vucVar = (vuc) view;
            vucVar.f(h58Var, null, vucVar.W);
        }
        getNotificationsController().c0(h58Var.d, 0L, false);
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
            String M0 = uo6.M0(2131747409, null);
            ?? naVar = new na(0, true);
            naVar.e = M0;
            arrayList4.add(naVar);
            if (i5 == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(c58.b(101, uo6.M0(2131747404, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    String M02 = uo6.M0(2131747406, null);
                    if (this.r && ((bool = this.n) == null || !bool.booleanValue())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList4.add(c58.b(102, M02, z3));
                }
                arrayList4.add(c58.d(-1, uo6.M0(2131744171, null)));
            } else if (i5 != 4 && i5 != 5) {
                if (i5 == 1) {
                    i3 = 2131747403;
                } else if (i5 == 0) {
                    i3 = 2131747407;
                } else {
                    i3 = 2131747408;
                }
                this.showRow = arrayList4.size();
                arrayList4.add(c58.b(100, uo6.M0(i3, null), getNotificationsController().v(i5)));
                arrayList4.add(c58.d(-1, null));
            } else {
                this.messagesRow = arrayList4.size();
                String M03 = uo6.M0(2131747405, null);
                if (!notificationsSettings.getBoolean("EnableReactionsMessages", true)) {
                    i = 2131747411;
                } else if (notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false)) {
                    i = 2131747413;
                } else {
                    i = 2131747412;
                }
                String M04 = uo6.M0(i, null);
                boolean z4 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                ?? naVar2 = new na(6, true);
                naVar2.c = 103;
                naVar2.d = 2131232231;
                naVar2.e = M03;
                naVar2.f = M04;
                naVar2.i = z4;
                arrayList4.add(naVar2);
                this.storiesRow = arrayList4.size();
                String M05 = uo6.M0(2131747402, null);
                if (!notificationsSettings.getBoolean("EnableReactionsStories", true)) {
                    i2 = 2131747411;
                } else if (notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false)) {
                    i2 = 2131747413;
                } else {
                    i2 = 2131747412;
                }
                String M06 = uo6.M0(i2, null);
                boolean z5 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                ?? naVar3 = new na(6, true);
                naVar3.c = 104;
                naVar3.d = 2131232406;
                naVar3.e = M05;
                naVar3.f = M06;
                naVar3.i = z5;
                arrayList4.add(naVar3);
                arrayList4.add(c58.d(-1, null));
            }
            String M07 = uo6.M0(2131745545, null);
            ?? naVar4 = new na(0, true);
            naVar4.e = M07;
            arrayList4.add(naVar4);
            arrayList4.size();
            if (i5 == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(c58.b(0, uo6.M0(2131747498, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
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
                arrayList4.add(c58.b(0, uo6.M0(2131748176, null), z2));
            } else {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(c58.b(0, uo6.M0(2131747498, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            }
            this.soundRow = arrayList4.size();
            String M08 = uo6.M0(2131744810, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M09 = uo6.M0(2131744807, "SoundDefault");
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
                    string = uo6.M0(2131751602, "CustomSound");
                } else {
                    string = m58.n0(c, mk4.D(c));
                }
            } else if (string.equals("NoSound")) {
                string = uo6.M0(2131747720, "NoSound");
            } else if (string.equals("Default")) {
                string = uo6.M0(2131744807, "SoundDefault");
            }
            arrayList4.add(c58.c(3, M08, string));
            if (this.K) {
                this.lightColorRow = arrayList4.size();
                String M010 = uo6.M0(2131748628, "LedColor");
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
                String M011 = uo6.M0(2131743063, "Vibrate");
                int[] iArr = this.H;
                arrayList4.add(c58.c(1, M011, uo6.M0(iArr[Utilities.j(i4, iArr.length - 1, 0)], null)));
                if (i5 == 1 || i5 == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(c58.c(2, uo6.M0(2131746662, "PopupNotification"), o0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(c58.c(4, uo6.M0(2131747471, "NotificationsImportance"), p0()));
                String M012 = uo6.M0(2131747410, null);
                ?? naVar6 = new na(8, true);
                naVar6.e = M012;
                naVar6.d = 0;
                arrayList4.add(naVar6);
            } else {
                String M013 = uo6.M0(2131747401, null);
                ?? naVar7 = new na(8, true);
                naVar7.e = M013;
                naVar7.d = 1;
                arrayList4.add(naVar7);
            }
            arrayList4.size();
            arrayList4.add(c58.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i5 != 4 && i5 != 5) {
            if (i5 != -1) {
                this.addExceptionRow = arrayList4.size();
                String M014 = uo6.M0(2131747488, "NotificationsAddAnException");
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
                    naVar9.g = (h58) this.w.get(i6);
                    arrayList4.add(naVar9);
                }
            }
            if (this.x != null) {
                for (int i7 = 0; i7 < this.x.size(); i7++) {
                    ?? naVar10 = new na(2, true);
                    naVar10.g = (h58) this.x.get(i7);
                    arrayList4.add(naVar10);
                }
            }
            arrayList4.size();
            if (i5 != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(c58.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M015 = uo6.M0(2131747480, "NotificationsDeleteAllException");
                ?? naVar11 = new na(7, true);
                naVar11.c = 7;
                naVar11.d = 0;
                naVar11.e = M015;
                arrayList4.add(naVar11);
            }
        }
        z91 z91Var = this.b;
        if (z91Var != null) {
            if (z) {
                z91Var.E(arrayList, arrayList4);
            } else {
                z91Var.f();
            }
        }
    }

    public final void z0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.a != null) {
                int v0 = d7c.v0(null, d7c.s6, false);
                int v02 = d7c.v0(null, d7c.Rl, false);
                for (int i = 0; i < 4; i++) {
                    if (i == 0) {
                        attachedScrapChildCount = this.a.getChildCount();
                    } else {
                        un9 un9Var = this.a;
                        if (i == 1) {
                            attachedScrapChildCount = un9Var.getHiddenChildCount();
                        } else if (i == 2) {
                            attachedScrapChildCount = un9Var.getCachedChildCount();
                        } else {
                            attachedScrapChildCount = un9Var.getAttachedScrapChildCount();
                        }
                    }
                    for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                        if (i == 0) {
                            R = this.a.getChildAt(i2);
                        } else {
                            un9 un9Var2 = this.a;
                            if (i == 1) {
                                R = un9Var2.Z(i2);
                            } else if (i == 2) {
                                R = un9Var2.S(i2);
                            } else {
                                R = un9Var2.R(i2);
                            }
                        }
                        if (R instanceof vuc) {
                            vuc vucVar = (vuc) R;
                            vucVar.e0 = true;
                            vucVar.U = v0;
                            vucVar.V = v02;
                            if (i != 0) {
                                ((vuc) R).i(0);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
