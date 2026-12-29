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
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements ax7 {
    public final int[] H;
    public final int[] I;
    public final int[] J;
    public boolean K;
    public final ArrayList L;
    public final ArrayList M;
    public ch9 a;
    public int addExceptionRow;
    public r81 b;
    public h64 c;
    public nz7 d;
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
        this.H = new int[]{2131743028, 2131744889, 2131743027, 2131748329, 2131747353};
        this.I = new int[]{2131747713, 2131747350, 2131747351, 2131754219};
        this.J = new int[]{2131747415, 2131747411, 2131747411, 2131747413, 2131747414, 2131747413};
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
                qz7 qz7Var = (qz7) this.x.get(i2);
                this.y.put(Long.valueOf(qz7Var.d), qz7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                qz7 qz7Var2 = (qz7) this.w.get(i3);
                this.y.put(Long.valueOf(qz7Var2.d), qz7Var2);
            }
        }
        if (z) {
            w0();
        }
    }

    public static boolean l0(int i, long j) {
        SharedPreferences sharedPreferences = mk7.w1(i).c4;
        if (sharedPreferences.contains("stories_" + j)) {
            return zt6.y("stories_", j, sharedPreferences, true);
        }
        if (sharedPreferences.contains("EnableAllStories")) {
            return sharedPreferences.getBoolean("EnableAllStories", true);
        }
        return r0(i, j);
    }

    public static boolean r0(int i, long j) {
        ArrayList arrayList = new ArrayList(zz6.e0(i).m1);
        Collections.sort(arrayList, Comparator$CC.comparingDouble(new hz7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (gj3.n(((mvc) arrayList.get(i3)).peer) == j) {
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
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(2131231249);
        gva gvaVar = this.simpleActionBar;
        if (this.s == -1) {
            gvaVar.setTitle(fj6.M0(2131747444, "NotificationsExceptions"));
        } else {
            gvaVar.setTitle(fj6.M0(2131747456, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 12));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            nva a = this.simpleActionBar.E().a(0, 2131232517);
            a.O();
            a.H0 = new s30(this, (byte) 18);
            a.setSearchFieldHint(fj6.M0(2131745365, "Search"));
        }
        this.d = new nz7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        h64 h64Var = new h64(context, null);
        this.c = h64Var;
        h64Var.setTextSize(18);
        this.c.setText(fj6.M0(2131747747, "NoExceptions"));
        this.c.c();
        ch9 ch9Var = new ch9(context, null);
        this.a = ch9Var;
        ch9Var.z1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new xb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, euh.c(-1.0f, -1));
        frameLayout.addView(this.c, euh.c(-1.0f, -1));
        ch9 ch9Var2 = this.a;
        r81 r81Var = new r81(this, context, (byte) 1);
        this.b = r81Var;
        ch9Var2.setAdapter(r81Var);
        this.a.setOnItemClickListener(new ao6(this, context, (byte) 15));
        jz7 jz7Var = new jz7(this);
        jz7Var.c = (short) 150;
        jz7Var.e = (short) 350;
        jz7Var.f = (short) 0;
        jz7Var.g = (short) 0;
        jz7Var.d = (short) 0;
        jz7Var.C = false;
        jz7Var.i = new OvershootInterpolator(1.1f);
        jz7Var.o = i63.h;
        jz7Var.m = false;
        this.a.setItemAnimator(jz7Var);
        this.a.setOnScrollListener(new xd7(this, (byte) 4));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.h0) {
            r81 r81Var = this.b;
            if (r81Var != null) {
                r81Var.f();
            }
        } else if (i == ex7.U0) {
            w0();
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        zb2 zb2Var = new zb2(this, (byte) 5);
        arrayList.add(new cne(this.a, 16, new Class[]{bm5.class, tie.class, vie.class, nke.class, q9f.class, qy7.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        int i = yle.G6;
        arrayList.add(new cne(this.a, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i));
        int i2 = yle.H6;
        arrayList.add(new cne(this.a, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.a, 0, new Class[]{q9f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, zb2Var, yle.h6));
        arrayList.add(new cne(this.a, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.a, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.o6));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.j7));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.p6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.m0():void");
    }

    public final void n0(qz7 qz7Var, View view) {
        String p = dz7.p(qz7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        edit.remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(qz7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(qz7Var);
        }
        if (r0(this.currentAccount, qz7Var.d)) {
            qz7Var.f = true;
            qz7Var.c = 0;
            this.w.add(qz7Var);
        }
        if (view instanceof q9f) {
            q9f q9fVar = (q9f) view;
            q9fVar.f(qz7Var, null, q9fVar.W);
        }
        getNotificationsController().c0(qz7Var.d, 0L, false);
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
            if (vie.f[i3] == i) {
                return vie.e[i3];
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
                    str = fj6.M0(2131744774, "SoundDefault");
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
            ci9 N = this.a.N(i);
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
        getNotificationCenter().n(this, ex7.h0);
        getNotificationCenter().n(this, ex7.U0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        r81 r81Var = this.b;
        if (r81Var != null) {
            r81Var.f();
        }
        getNotificationCenter().b(this, ex7.h0);
        getNotificationCenter().b(this, ex7.U0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            z0();
        } catch (Exception e) {
            ug4.g(e, true);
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
        return fj6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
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
        return fj6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    public final void s0(android.content.Context r27, android.view.View r28, int r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.s0(android.content.Context, android.view.View, int, float, float):void");
    }

    public final void t0(qz7 qz7Var, View view) {
        this.simpleActionBar.y(true);
        x0(qz7Var, view, true);
    }

    public final void u0(qz7 qz7Var, View view) {
        this.simpleActionBar.y(true);
        x0(qz7Var, view, false);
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
            zz6.e0(this.currentAccount).Q0(true);
            arrayList = new ArrayList(zz6.e0(this.currentAccount).m1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new lv7(this, arrayList, (byte) 11));
    }

    public final void x0(qz7 qz7Var, View view, boolean z) {
        int i;
        String p = dz7.p(qz7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean r0 = r0(this.currentAccount, qz7Var.d);
        if (z) {
            i = Integer.MAX_VALUE;
        } else {
            i = 0;
        }
        qz7Var.c = i;
        if (qz7Var.f) {
            qz7Var.f = false;
            edit.putBoolean(h50.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(qz7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, qz7Var);
        } else if (r0) {
            edit.putBoolean(h50.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? !(bool == null || !bool.booleanValue()) : !(bool != null && bool.booleanValue())) {
                n0(qz7Var, view);
                return;
            }
            edit.putBoolean(h50.i("stories_", p), !z).commit();
        }
        if (view instanceof q9f) {
            q9f q9fVar = (q9f) view;
            q9fVar.f(qz7Var, null, q9fVar.W);
        }
        getNotificationsController().c0(qz7Var.d, 0L, false);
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
            String M0 = fj6.M0(2131747376, null);
            ?? laVar = new la(0, true);
            laVar.e = M0;
            arrayList4.add(laVar);
            if (i5 == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(lz7.b(101, fj6.M0(2131747371, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    String M02 = fj6.M0(2131747373, null);
                    if (this.r && ((bool = this.n) == null || !bool.booleanValue())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList4.add(lz7.b(102, M02, z3));
                }
                arrayList4.add(lz7.d(-1, fj6.M0(2131744138, null)));
            } else if (i5 != 4 && i5 != 5) {
                if (i5 == 1) {
                    i3 = 2131747370;
                } else if (i5 == 0) {
                    i3 = 2131747374;
                } else {
                    i3 = 2131747375;
                }
                this.showRow = arrayList4.size();
                arrayList4.add(lz7.b(100, fj6.M0(i3, null), getNotificationsController().v(i5)));
                arrayList4.add(lz7.d(-1, null));
            } else {
                this.messagesRow = arrayList4.size();
                String M03 = fj6.M0(2131747372, null);
                if (!notificationsSettings.getBoolean("EnableReactionsMessages", true)) {
                    i = 2131747378;
                } else if (notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false)) {
                    i = 2131747380;
                } else {
                    i = 2131747379;
                }
                String M04 = fj6.M0(i, null);
                boolean z4 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                ?? laVar2 = new la(6, true);
                laVar2.c = 103;
                laVar2.d = 2131232231;
                laVar2.e = M03;
                laVar2.f = M04;
                laVar2.i = z4;
                arrayList4.add(laVar2);
                this.storiesRow = arrayList4.size();
                String M05 = fj6.M0(2131747369, null);
                if (!notificationsSettings.getBoolean("EnableReactionsStories", true)) {
                    i2 = 2131747378;
                } else if (notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false)) {
                    i2 = 2131747380;
                } else {
                    i2 = 2131747379;
                }
                String M06 = fj6.M0(i2, null);
                boolean z5 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                ?? laVar3 = new la(6, true);
                laVar3.c = 104;
                laVar3.d = 2131232406;
                laVar3.e = M05;
                laVar3.f = M06;
                laVar3.i = z5;
                arrayList4.add(laVar3);
                arrayList4.add(lz7.d(-1, null));
            }
            String M07 = fj6.M0(2131745512, null);
            ?? laVar4 = new la(0, true);
            laVar4.e = M07;
            arrayList4.add(laVar4);
            arrayList4.size();
            if (i5 == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(lz7.b(0, fj6.M0(2131747465, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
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
                arrayList4.add(lz7.b(0, fj6.M0(2131748143, null), z2));
            } else {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(lz7.b(0, fj6.M0(2131747465, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            }
            this.soundRow = arrayList4.size();
            String M08 = fj6.M0(2131744777, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M09 = fj6.M0(2131744774, "SoundDefault");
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
                    string = fj6.M0(2131751602, "CustomSound");
                } else {
                    string = vz7.o0(c, pg4.D(c));
                }
            } else if (string.equals("NoSound")) {
                string = fj6.M0(2131747687, "NoSound");
            } else if (string.equals("Default")) {
                string = fj6.M0(2131744774, "SoundDefault");
            }
            arrayList4.add(lz7.c(3, M08, string));
            if (this.K) {
                this.lightColorRow = arrayList4.size();
                String M010 = fj6.M0(2131748625, "LedColor");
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
                String M011 = fj6.M0(2131743029, "Vibrate");
                int[] iArr = this.H;
                arrayList4.add(lz7.c(1, M011, fj6.M0(iArr[Utilities.j(i4, iArr.length - 1, 0)], null)));
                if (i5 == 1 || i5 == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(lz7.c(2, fj6.M0(2131746629, "PopupNotification"), p0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(lz7.c(4, fj6.M0(2131747438, "NotificationsImportance"), q0()));
                String M012 = fj6.M0(2131747377, null);
                ?? laVar6 = new la(8, true);
                laVar6.e = M012;
                laVar6.d = 0;
                arrayList4.add(laVar6);
            } else {
                String M013 = fj6.M0(2131747368, null);
                ?? laVar7 = new la(8, true);
                laVar7.e = M013;
                laVar7.d = 1;
                arrayList4.add(laVar7);
            }
            arrayList4.size();
            arrayList4.add(lz7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i5 != 4 && i5 != 5) {
            if (i5 != -1) {
                this.addExceptionRow = arrayList4.size();
                String M014 = fj6.M0(2131747455, "NotificationsAddAnException");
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
                    laVar9.g = (qz7) this.w.get(i6);
                    arrayList4.add(laVar9);
                }
            }
            if (this.x != null) {
                for (int i7 = 0; i7 < this.x.size(); i7++) {
                    ?? laVar10 = new la(2, true);
                    laVar10.g = (qz7) this.x.get(i7);
                    arrayList4.add(laVar10);
                }
            }
            arrayList4.size();
            if (i5 != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(lz7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M015 = fj6.M0(2131747447, "NotificationsDeleteAllException");
                ?? laVar11 = new la(7, true);
                laVar11.c = 7;
                laVar11.d = 0;
                laVar11.e = M015;
                arrayList4.add(laVar11);
            }
        }
        r81 r81Var = this.b;
        if (r81Var != null) {
            if (z) {
                r81Var.E(arrayList, arrayList4);
            } else {
                r81Var.f();
            }
        }
    }

    public final void z0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.a != null) {
                int v0 = yle.v0(null, yle.s6, false);
                int v02 = yle.v0(null, yle.Rl, false);
                for (int i = 0; i < 4; i++) {
                    if (i == 0) {
                        attachedScrapChildCount = this.a.getChildCount();
                    } else {
                        ch9 ch9Var = this.a;
                        if (i == 1) {
                            attachedScrapChildCount = ch9Var.getHiddenChildCount();
                        } else if (i == 2) {
                            attachedScrapChildCount = ch9Var.getCachedChildCount();
                        } else {
                            attachedScrapChildCount = ch9Var.getAttachedScrapChildCount();
                        }
                    }
                    for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                        if (i == 0) {
                            R = this.a.getChildAt(i2);
                        } else {
                            ch9 ch9Var2 = this.a;
                            if (i == 1) {
                                R = ch9Var2.Z(i2);
                            } else if (i == 2) {
                                R = ch9Var2.S(i2);
                            } else {
                                R = ch9Var2.R(i2);
                            }
                        }
                        if (R instanceof q9f) {
                            q9f q9fVar = (q9f) R;
                            q9fVar.e0 = true;
                            q9fVar.U = v0;
                            q9fVar.V = v02;
                            if (i != 0) {
                                ((q9f) R).i(0);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
