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
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements uv7 {
    public final int[] H;
    public final int[] I;
    public final int[] J;
    public boolean K;
    public final ArrayList L;
    public final ArrayList M;
    public kf9 a;
    public int addExceptionRow;
    public q81 b;
    public g64 c;
    public hy7 d;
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
                ky7 ky7Var = (ky7) this.x.get(i2);
                this.y.put(Long.valueOf(ky7Var.d), ky7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ky7 ky7Var2 = (ky7) this.w.get(i3);
                this.y.put(Long.valueOf(ky7Var2.d), ky7Var2);
            }
        }
        if (z) {
            w0();
        }
    }

    public static boolean l0(int i, long j) {
        SharedPreferences sharedPreferences = gj7.w1(i).c4;
        if (sharedPreferences.contains("stories_" + j)) {
            return ss6.y("stories_", j, sharedPreferences, true);
        }
        if (sharedPreferences.contains("EnableAllStories")) {
            return sharedPreferences.getBoolean("EnableAllStories", true);
        }
        return r0(i, j);
    }

    public static boolean r0(int i, long j) {
        ArrayList arrayList = new ArrayList(sy6.e0(i).m1);
        Collections.sort(arrayList, Comparator$CC.comparingDouble(new by7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (fj3.n(((tsc) arrayList.get(i3)).peer) == j) {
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
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.Z6));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(2131231249);
        mta mtaVar = this.simpleActionBar;
        if (this.s == -1) {
            mtaVar.setTitle(ki6.M0(2131747477, "NotificationsExceptions"));
        } else {
            mtaVar.setTitle(ki6.M0(2131747489, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 12));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            tta a = this.simpleActionBar.E().a(0, 2131232517);
            a.N();
            a.H0 = new s30(this, (byte) 18);
            a.setSearchFieldHint(ki6.M0(2131745398, "Search"));
        }
        this.d = new hy7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g64 g64Var = new g64(context, null);
        this.c = g64Var;
        g64Var.setTextSize(18);
        this.c.setText(ki6.M0(2131747780, "NoExceptions"));
        this.c.c();
        kf9 kf9Var = new kf9(context, null);
        this.a = kf9Var;
        kf9Var.z1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new tb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, nqh.c(-1.0f, -1));
        frameLayout.addView(this.c, nqh.c(-1.0f, -1));
        kf9 kf9Var2 = this.a;
        q81 q81Var = new q81(this, context, (byte) 1);
        this.b = q81Var;
        kf9Var2.setAdapter(q81Var);
        this.a.setOnItemClickListener(new ln6(this, context, (byte) 14));
        dy7 dy7Var = new dy7(this);
        dy7Var.c = (short) 150;
        dy7Var.e = (short) 350;
        dy7Var.f = (short) 0;
        dy7Var.g = (short) 0;
        dy7Var.d = (short) 0;
        dy7Var.C = false;
        dy7Var.i = new OvershootInterpolator(1.1f);
        dy7Var.o = h63.h;
        dy7Var.m = false;
        this.a.setItemAnimator(dy7Var);
        this.a.setOnScrollListener(new rc7(this, (byte) 4));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.h0) {
            q81 q81Var = this.b;
            if (q81Var != null) {
                q81Var.f();
            }
        } else if (i == yv7.U0) {
            w0();
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        yb2 yb2Var = new yb2(this, (byte) 5);
        arrayList.add(new eke(this.a, 16, new Class[]{zl5.class, xfe.class, zfe.class, rhe.class, y5f.class, kx7.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        int i = aje.G6;
        arrayList.add(new eke(this.a, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i));
        int i2 = aje.H6;
        arrayList.add(new eke(this.a, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.a, 0, new Class[]{y5f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, yb2Var, aje.h6));
        arrayList.add(new eke(this.a, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.a, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.o6));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.j7));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.p6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.m0():void");
    }

    public final void n0(ky7 ky7Var, View view) {
        String p = xx7.p(ky7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        edit.remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(ky7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(ky7Var);
        }
        if (r0(this.currentAccount, ky7Var.d)) {
            ky7Var.f = true;
            ky7Var.c = 0;
            this.w.add(ky7Var);
        }
        if (view instanceof y5f) {
            y5f y5fVar = (y5f) view;
            y5fVar.f(ky7Var, null, y5fVar.W);
        }
        getNotificationsController().c0(ky7Var.d, 0L, false);
        y0(true);
    }

    public final int o0() {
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
            if (zfe.f[i3] == i) {
                return zfe.e[i3];
            }
        }
        return i;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        String str;
        Ringtone ringtone;
        if (i2 == -1) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            if (uri != null && (ringtone = RingtoneManager.getRingtone(getParentActivity(), uri)) != null) {
                if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = ki6.M0(2131744807, "SoundDefault");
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
            kg9 N = this.a.N(i);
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
        getNotificationCenter().n(this, yv7.h0);
        getNotificationCenter().n(this, yv7.U0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        q81 q81Var = this.b;
        if (q81Var != null) {
            q81Var.f();
        }
        getNotificationCenter().b(this, yv7.h0);
        getNotificationCenter().b(this, yv7.U0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            z0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final String p0() {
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
        return ki6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    public final String q0() {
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
        return ki6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    public final void s0(android.content.Context r27, android.view.View r28, int r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.s0(android.content.Context, android.view.View, int, float, float):void");
    }

    public final void t0(ky7 ky7Var, View view) {
        this.simpleActionBar.y(true);
        x0(ky7Var, view, true);
    }

    public final void u0(ky7 ky7Var, View view) {
        this.simpleActionBar.y(true);
        x0(ky7Var, view, false);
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
            sy6.e0(this.currentAccount).Q0(true);
            arrayList = new ArrayList(sy6.e0(this.currentAccount).m1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new wu7(this, arrayList, (byte) 8));
    }

    public final void x0(ky7 ky7Var, View view, boolean z) {
        int i;
        String p = xx7.p(ky7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean r0 = r0(this.currentAccount, ky7Var.d);
        if (z) {
            i = Integer.MAX_VALUE;
        } else {
            i = 0;
        }
        ky7Var.c = i;
        if (ky7Var.f) {
            ky7Var.f = false;
            edit.putBoolean(h50.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(ky7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, ky7Var);
        } else if (r0) {
            edit.putBoolean(h50.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? !(bool == null || !bool.booleanValue()) : !(bool != null && bool.booleanValue())) {
                n0(ky7Var, view);
                return;
            }
            edit.putBoolean(h50.i("stories_", p), !z).commit();
        }
        if (view instanceof y5f) {
            y5f y5fVar = (y5f) view;
            y5fVar.f(ky7Var, null, y5fVar.W);
        }
        getNotificationsController().c0(ky7Var.d, 0L, false);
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
            String M0 = ki6.M0(2131747409, null);
            ?? laVar = new la(0, true);
            laVar.e = M0;
            arrayList4.add(laVar);
            if (i5 == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(fy7.b(101, ki6.M0(2131747404, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    String M02 = ki6.M0(2131747406, null);
                    if (this.r && ((bool = this.n) == null || !bool.booleanValue())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList4.add(fy7.b(102, M02, z3));
                }
                arrayList4.add(fy7.d(-1, ki6.M0(2131744171, null)));
            } else if (i5 != 4 && i5 != 5) {
                if (i5 == 1) {
                    i3 = 2131747403;
                } else if (i5 == 0) {
                    i3 = 2131747407;
                } else {
                    i3 = 2131747408;
                }
                this.showRow = arrayList4.size();
                arrayList4.add(fy7.b(100, ki6.M0(i3, null), getNotificationsController().v(i5)));
                arrayList4.add(fy7.d(-1, null));
            } else {
                this.messagesRow = arrayList4.size();
                String M03 = ki6.M0(2131747405, null);
                if (!notificationsSettings.getBoolean("EnableReactionsMessages", true)) {
                    i = 2131747411;
                } else if (notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false)) {
                    i = 2131747413;
                } else {
                    i = 2131747412;
                }
                String M04 = ki6.M0(i, null);
                boolean z4 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                ?? laVar2 = new la(6, true);
                laVar2.c = 103;
                laVar2.d = 2131232231;
                laVar2.e = M03;
                laVar2.f = M04;
                laVar2.i = z4;
                arrayList4.add(laVar2);
                this.storiesRow = arrayList4.size();
                String M05 = ki6.M0(2131747402, null);
                if (!notificationsSettings.getBoolean("EnableReactionsStories", true)) {
                    i2 = 2131747411;
                } else if (notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false)) {
                    i2 = 2131747413;
                } else {
                    i2 = 2131747412;
                }
                String M06 = ki6.M0(i2, null);
                boolean z5 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                ?? laVar3 = new la(6, true);
                laVar3.c = 104;
                laVar3.d = 2131232406;
                laVar3.e = M05;
                laVar3.f = M06;
                laVar3.i = z5;
                arrayList4.add(laVar3);
                arrayList4.add(fy7.d(-1, null));
            }
            String M07 = ki6.M0(2131745545, null);
            ?? laVar4 = new la(0, true);
            laVar4.e = M07;
            arrayList4.add(laVar4);
            arrayList4.size();
            if (i5 == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(fy7.b(0, ki6.M0(2131747498, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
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
                arrayList4.add(fy7.b(0, ki6.M0(2131748176, null), z2));
            } else {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(fy7.b(0, ki6.M0(2131747498, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            }
            this.soundRow = arrayList4.size();
            String M08 = ki6.M0(2131744810, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M09 = ki6.M0(2131744807, "SoundDefault");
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
                    string = ki6.M0(2131751602, "CustomSound");
                } else {
                    string = py7.o0(c, og4.D(c));
                }
            } else if (string.equals("NoSound")) {
                string = ki6.M0(2131747720, "NoSound");
            } else if (string.equals("Default")) {
                string = ki6.M0(2131744807, "SoundDefault");
            }
            arrayList4.add(fy7.c(3, M08, string));
            if (this.K) {
                this.lightColorRow = arrayList4.size();
                String M010 = ki6.M0(2131748628, "LedColor");
                int o0 = o0();
                ?? laVar5 = new la(3, true);
                laVar5.e = M010;
                laVar5.h = o0;
                arrayList4.add(laVar5);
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
                String M011 = ki6.M0(2131743063, "Vibrate");
                int[] iArr = this.H;
                arrayList4.add(fy7.c(1, M011, ki6.M0(iArr[Utilities.j(i4, iArr.length - 1, 0)], null)));
                if (i5 == 1 || i5 == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(fy7.c(2, ki6.M0(2131746662, "PopupNotification"), p0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(fy7.c(4, ki6.M0(2131747471, "NotificationsImportance"), q0()));
                String M012 = ki6.M0(2131747410, null);
                ?? laVar6 = new la(8, true);
                laVar6.e = M012;
                laVar6.d = 0;
                arrayList4.add(laVar6);
            } else {
                String M013 = ki6.M0(2131747401, null);
                ?? laVar7 = new la(8, true);
                laVar7.e = M013;
                laVar7.d = 1;
                arrayList4.add(laVar7);
            }
            arrayList4.size();
            arrayList4.add(fy7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i5 != 4 && i5 != 5) {
            if (i5 != -1) {
                this.addExceptionRow = arrayList4.size();
                String M014 = ki6.M0(2131747488, "NotificationsAddAnException");
                ?? laVar8 = new la(7, true);
                laVar8.c = 6;
                laVar8.d = 2131232114;
                laVar8.e = M014;
                arrayList4.add(laVar8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i6 = 0; i6 < this.w.size(); i6++) {
                    ?? laVar9 = new la(2, true);
                    laVar9.g = (ky7) this.w.get(i6);
                    arrayList4.add(laVar9);
                }
            }
            if (this.x != null) {
                for (int i7 = 0; i7 < this.x.size(); i7++) {
                    ?? laVar10 = new la(2, true);
                    laVar10.g = (ky7) this.x.get(i7);
                    arrayList4.add(laVar10);
                }
            }
            arrayList4.size();
            if (i5 != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(fy7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M015 = ki6.M0(2131747480, "NotificationsDeleteAllException");
                ?? laVar11 = new la(7, true);
                laVar11.c = 7;
                laVar11.d = 0;
                laVar11.e = M015;
                arrayList4.add(laVar11);
            }
        }
        q81 q81Var = this.b;
        if (q81Var != null) {
            if (z) {
                q81Var.E(arrayList, arrayList4);
            } else {
                q81Var.f();
            }
        }
    }

    public final void z0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.a != null) {
                int v0 = aje.v0(null, aje.s6, false);
                int v02 = aje.v0(null, aje.Rl, false);
                for (int i = 0; i < 4; i++) {
                    if (i == 0) {
                        attachedScrapChildCount = this.a.getChildCount();
                    } else {
                        kf9 kf9Var = this.a;
                        if (i == 1) {
                            attachedScrapChildCount = kf9Var.getHiddenChildCount();
                        } else if (i == 2) {
                            attachedScrapChildCount = kf9Var.getCachedChildCount();
                        } else {
                            attachedScrapChildCount = kf9Var.getAttachedScrapChildCount();
                        }
                    }
                    for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                        if (i == 0) {
                            R = this.a.getChildAt(i2);
                        } else {
                            kf9 kf9Var2 = this.a;
                            if (i == 1) {
                                R = kf9Var2.Z(i2);
                            } else if (i == 2) {
                                R = kf9Var2.S(i2);
                            } else {
                                R = kf9Var2.R(i2);
                            }
                        }
                        if (R instanceof y5f) {
                            y5f y5fVar = (y5f) R;
                            y5fVar.e0 = true;
                            y5fVar.U = v0;
                            y5fVar.V = v02;
                            if (i != 0) {
                                ((y5f) R).i(0);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
