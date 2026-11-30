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
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements hq7 {
    public final int[] E;
    public final int[] F;
    public final int[] G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public ra9 a;
    public int addExceptionRow;
    public y61 b;
    public n34 c;
    public vs7 d;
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
        this.E = new int[]{2131743260, 2131745086, 2131743259, 2131748469, 2131747540};
        this.F = new int[]{2131747900, 2131747537, 2131747538, 2131754251};
        this.G = new int[]{2131747602, 2131747598, 2131747598, 2131747600, 2131747601, 2131747600};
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
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.s = i;
        this.w = arrayList2;
        this.x = arrayList;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ys7 ys7Var = (ys7) this.x.get(i2);
                this.y.put(Long.valueOf(ys7Var.d), ys7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ys7 ys7Var2 = (ys7) this.w.get(i3);
                this.y.put(Long.valueOf(ys7Var2.d), ys7Var2);
            }
        }
        if (z) {
            n0();
        }
    }

    public static boolean c0(int i, long j) {
        SharedPreferences sharedPreferences = ef7.s1(i).X3;
        if (sharedPreferences.contains("stories_" + j)) {
            return uv6.w("stories_", j, sharedPreferences, true);
        }
        if (sharedPreferences.contains("EnableAllStories")) {
            return sharedPreferences.getBoolean("EnableAllStories", true);
        }
        return i0(i, j);
    }

    public static boolean i0(int i, long j) {
        ArrayList arrayList = new ArrayList(qu6.d0(i).j1);
        Collections.sort(arrayList, Comparator$CC.comparingDouble(new ps7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (ig3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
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
        hashSet.add(Integer.valueOf(xrb.I6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.f7));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(2131231246);
        cpa cpaVar = this.simpleActionBar;
        if (this.s == -1) {
            cpaVar.setTitle(xd6.M0(2131747631, "NotificationsExceptions"));
        } else {
            cpaVar.setTitle(xd6.M0(2131747643, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new co5(this, (byte) 13));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            kpa a = this.simpleActionBar.u().a(0, 2131232505);
            a.N();
            a.C0 = new q10(this, (byte) 17);
            a.setSearchFieldHint(xd6.M0(2131745556, "Search"));
        }
        this.d = new vs7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n34 n34Var = new n34(context, null);
        this.c = n34Var;
        n34Var.setTextSize(18);
        this.c.setText(xd6.M0(2131747934, "NoExceptions"));
        this.c.c();
        ra9 ra9Var = new ra9(context, null);
        this.a = ra9Var;
        ra9Var.u1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new e76(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, rwe.c(-1.0f, -1));
        frameLayout.addView(this.c, rwe.c(-1.0f, -1));
        ra9 ra9Var2 = this.a;
        y61 y61Var = new y61(this, context, (byte) 1);
        this.b = y61Var;
        ra9Var2.setAdapter(y61Var);
        this.a.setOnItemClickListener(new yo6(this, context));
        rs7 rs7Var = new rs7(this);
        rs7Var.c = (short) 150;
        rs7Var.e = (short) 350;
        rs7Var.f = (short) 0;
        rs7Var.g = (short) 0;
        rs7Var.d = (short) 0;
        rs7Var.C = false;
        rs7Var.i = new OvershootInterpolator(1.1f);
        rs7Var.o = v43.h;
        rs7Var.m = false;
        this.a.setItemAnimator(rs7Var);
        this.a.setOnScrollListener(new dp2(this, (byte) 29));
        return this.fragmentView;
    }

    public final void d0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.d0():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.f0) {
            y61 y61Var = this.b;
            if (y61Var != null) {
                y61Var.f();
            }
        } else if (i == lq7.S0) {
            n0();
        }
    }

    public final void e0(ys7 ys7Var, View view) {
        String p = ls7.p(ys7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        edit.remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(ys7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(ys7Var);
        }
        if (i0(this.currentAccount, ys7Var.d)) {
            ys7Var.f = true;
            ys7Var.c = 0;
            this.w.add(ys7Var);
        }
        if (view instanceof tec) {
            tec tecVar = (tec) view;
            tecVar.f(ys7Var, null, tecVar.T);
        }
        getNotificationsController().c0(ys7Var.d, 0L, false);
        p0(true);
    }

    public final int f0() {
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
            if (vob.f[i3] == i) {
                return vob.e[i3];
            }
        }
        return i;
    }

    public final String g0() {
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
        int[] iArr = this.F;
        return xd6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        la2 la2Var = new la2(this, (byte) 5);
        arrayList.add(new xsb(this.a, 16, new Class[]{oh5.class, tob.class, vob.class, oqb.class, tec.class, wr7.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        int i = xrb.M6;
        arrayList.add(new xsb(this.a, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i));
        int i2 = xrb.N6;
        arrayList.add(new xsb(this.a, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.a, 0, new Class[]{tec.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, la2Var, xrb.n6));
        arrayList.add(new xsb(this.a, 0, new Class[]{wr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.a, 0, new Class[]{wr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.a, 262144, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.u6));
        arrayList.add(new xsb(this.a, 262144, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.p7));
        arrayList.add(new xsb(this.a, 262144, new Class[]{pob.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.v6));
        return arrayList;
    }

    public final String h0() {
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
        int[] iArr = this.G;
        return xd6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(android.content.Context r27, android.view.View r28, int r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.j0(android.content.Context, android.view.View, int, float, float):void");
    }

    public final void k0(ys7 ys7Var, View view) {
        this.simpleActionBar.o(true);
        o0(ys7Var, view, true);
    }

    public final void l0(ys7 ys7Var, View view) {
        this.simpleActionBar.o(true);
        o0(ys7Var, view, false);
    }

    public final void m0(java.util.ArrayList r29) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.m0(java.util.ArrayList):void");
    }

    public final void n0() {
        ArrayList arrayList;
        if (this.s == 3) {
            qu6.d0(this.currentAccount).P0(true);
            arrayList = new ArrayList(qu6.d0(this.currentAccount).j1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.c(new co7(this, arrayList, (byte) 14));
    }

    public final void o0(ys7 ys7Var, View view, boolean z) {
        int i;
        String p = ls7.p(ys7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean i0 = i0(this.currentAccount, ys7Var.d);
        if (z) {
            i = Integer.MAX_VALUE;
        } else {
            i = 0;
        }
        ys7Var.c = i;
        if (ys7Var.f) {
            ys7Var.f = false;
            edit.putBoolean(b00.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(ys7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, ys7Var);
        } else if (i0) {
            edit.putBoolean(b00.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? !(bool == null || !bool.booleanValue()) : !(bool != null && bool.booleanValue())) {
                e0(ys7Var, view);
                return;
            }
            edit.putBoolean(b00.i("stories_", p), !z).commit();
        }
        if (view instanceof tec) {
            tec tecVar = (tec) view;
            tecVar.f(ys7Var, null, tecVar.T);
        }
        getNotificationsController().c0(ys7Var.d, 0L, false);
        p0(true);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        String str;
        Ringtone ringtone;
        if (i2 == -1) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            if (uri != null && (ringtone = RingtoneManager.getRingtone(getParentActivity(), uri)) != null) {
                if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = xd6.M0(2131745000, "SoundDefault");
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
            ub9 L = this.a.L(i);
            if (L != null) {
                this.b.t(L, i);
            }
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        p0(true);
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
        p0(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, lq7.f0);
        getNotificationCenter().n(this, lq7.S0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        y61 y61Var = this.b;
        if (y61Var != null) {
            y61Var.f();
        }
        getNotificationCenter().b(this, lq7.f0);
        getNotificationCenter().b(this, lq7.S0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            q0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void p0(boolean z) {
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
        ArrayList arrayList3 = this.I;
        arrayList3.clear();
        ArrayList arrayList4 = this.J;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        SharedPreferences notificationsSettings = getNotificationsSettings();
        int i5 = this.s;
        if (i5 != -1) {
            String M0 = xd6.M0(2131747563, null);
            ?? kaVar = new ka(0, true);
            kaVar.e = M0;
            arrayList4.add(kaVar);
            if (i5 == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(ts7.b(101, xd6.M0(2131747558, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    String M02 = xd6.M0(2131747560, null);
                    if (this.r && ((bool = this.n) == null || !bool.booleanValue())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList4.add(ts7.b(102, M02, z3));
                }
                arrayList4.add(ts7.d(-1, xd6.M0(2131744367, null)));
            } else if (i5 != 4 && i5 != 5) {
                if (i5 == 1) {
                    i3 = 2131747557;
                } else if (i5 == 0) {
                    i3 = 2131747561;
                } else {
                    i3 = 2131747562;
                }
                this.showRow = arrayList4.size();
                arrayList4.add(ts7.b(100, xd6.M0(i3, null), getNotificationsController().v(i5)));
                arrayList4.add(ts7.d(-1, null));
            } else {
                this.messagesRow = arrayList4.size();
                String M03 = xd6.M0(2131747559, null);
                if (!notificationsSettings.getBoolean("EnableReactionsMessages", true)) {
                    i = 2131747565;
                } else if (notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false)) {
                    i = 2131747567;
                } else {
                    i = 2131747566;
                }
                String M04 = xd6.M0(i, null);
                boolean z4 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                ?? kaVar2 = new ka(6, true);
                kaVar2.c = 103;
                kaVar2.d = 2131232224;
                kaVar2.e = M03;
                kaVar2.f = M04;
                kaVar2.i = z4;
                arrayList4.add(kaVar2);
                this.storiesRow = arrayList4.size();
                String M05 = xd6.M0(2131747556, null);
                if (!notificationsSettings.getBoolean("EnableReactionsStories", true)) {
                    i2 = 2131747565;
                } else if (notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false)) {
                    i2 = 2131747567;
                } else {
                    i2 = 2131747566;
                }
                String M06 = xd6.M0(i2, null);
                boolean z5 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                ?? kaVar3 = new ka(6, true);
                kaVar3.c = 104;
                kaVar3.d = 2131232399;
                kaVar3.e = M05;
                kaVar3.f = M06;
                kaVar3.i = z5;
                arrayList4.add(kaVar3);
                arrayList4.add(ts7.d(-1, null));
            }
            String M07 = xd6.M0(2131745703, null);
            ?? kaVar4 = new ka(0, true);
            kaVar4.e = M07;
            arrayList4.add(kaVar4);
            arrayList4.size();
            if (i5 == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(ts7.b(0, xd6.M0(2131747652, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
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
                arrayList4.add(ts7.b(0, xd6.M0(2131748283, null), z2));
            } else {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(ts7.b(0, xd6.M0(2131747652, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            }
            this.soundRow = arrayList4.size();
            String M08 = xd6.M0(2131745003, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M09 = xd6.M0(2131745000, "SoundDefault");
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
                TLRPC.Document c = getMediaDataController().A0.c(j2);
                if (c == null) {
                    string = xd6.M0(2131751636, "CustomSound");
                } else {
                    string = dt7.f0(c, zc4.C(c));
                }
            } else if (string.equals("NoSound")) {
                string = xd6.M0(2131747874, "NoSound");
            } else if (string.equals("Default")) {
                string = xd6.M0(2131745000, "SoundDefault");
            }
            arrayList4.add(ts7.c(3, M08, string));
            if (this.H) {
                this.lightColorRow = arrayList4.size();
                String M010 = xd6.M0(2131748735, "LedColor");
                int f0 = f0();
                ?? kaVar5 = new ka(3, true);
                kaVar5.e = M010;
                kaVar5.h = f0;
                arrayList4.add(kaVar5);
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
                String M011 = xd6.M0(2131743261, "Vibrate");
                int[] iArr = this.E;
                arrayList4.add(ts7.c(1, M011, xd6.M0(iArr[Utilities.j(i4, iArr.length - 1, 0)], null)));
                if (i5 == 1 || i5 == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(ts7.c(2, xd6.M0(2131746817, "PopupNotification"), g0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(ts7.c(4, xd6.M0(2131747625, "NotificationsImportance"), h0()));
                String M012 = xd6.M0(2131747564, null);
                ?? kaVar6 = new ka(8, true);
                kaVar6.e = M012;
                kaVar6.d = 0;
                arrayList4.add(kaVar6);
            } else {
                String M013 = xd6.M0(2131747555, null);
                ?? kaVar7 = new ka(8, true);
                kaVar7.e = M013;
                kaVar7.d = 1;
                arrayList4.add(kaVar7);
            }
            arrayList4.size();
            arrayList4.add(ts7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i5 != 4 && i5 != 5) {
            if (i5 != -1) {
                this.addExceptionRow = arrayList4.size();
                String M014 = xd6.M0(2131747642, "NotificationsAddAnException");
                ?? kaVar8 = new ka(7, true);
                kaVar8.c = 6;
                kaVar8.d = 2131232107;
                kaVar8.e = M014;
                arrayList4.add(kaVar8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i6 = 0; i6 < this.w.size(); i6++) {
                    ?? kaVar9 = new ka(2, true);
                    kaVar9.g = (ys7) this.w.get(i6);
                    arrayList4.add(kaVar9);
                }
            }
            if (this.x != null) {
                for (int i7 = 0; i7 < this.x.size(); i7++) {
                    ?? kaVar10 = new ka(2, true);
                    kaVar10.g = (ys7) this.x.get(i7);
                    arrayList4.add(kaVar10);
                }
            }
            arrayList4.size();
            if (i5 != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(ts7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M015 = xd6.M0(2131747634, "NotificationsDeleteAllException");
                ?? kaVar11 = new ka(7, true);
                kaVar11.c = 7;
                kaVar11.d = 0;
                kaVar11.e = M015;
                arrayList4.add(kaVar11);
            }
        }
        y61 y61Var = this.b;
        if (y61Var != null) {
            if (z) {
                y61Var.E(arrayList, arrayList4);
            } else {
                y61Var.f();
            }
        }
    }

    public final void q0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.a != null) {
                int w0 = xrb.w0(null, xrb.y6, false);
                int w02 = xrb.w0(null, xrb.Zl, false);
                for (int i = 0; i < 4; i++) {
                    if (i == 0) {
                        attachedScrapChildCount = this.a.getChildCount();
                    } else {
                        ra9 ra9Var = this.a;
                        if (i == 1) {
                            attachedScrapChildCount = ra9Var.getHiddenChildCount();
                        } else if (i == 2) {
                            attachedScrapChildCount = ra9Var.getCachedChildCount();
                        } else {
                            attachedScrapChildCount = ra9Var.getAttachedScrapChildCount();
                        }
                    }
                    for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                        if (i == 0) {
                            P = this.a.getChildAt(i2);
                        } else {
                            ra9 ra9Var2 = this.a;
                            if (i == 1) {
                                P = ra9Var2.X(i2);
                            } else if (i == 2) {
                                P = ra9Var2.Q(i2);
                            } else {
                                P = ra9Var2.P(i2);
                            }
                        }
                        if (P instanceof tec) {
                            tec tecVar = (tec) P;
                            tecVar.b0 = true;
                            tecVar.R = w0;
                            tecVar.S = w02;
                            if (i != 0) {
                                ((tec) P).i(0);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
