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
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements kv7 {
    public final int[] E;
    public final int[] F;
    public final int[] G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public ag9 a;
    public int addExceptionRow;
    public j81 b;
    public z54 c;
    public wx7 d;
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
        this.E = new int[]{2131743171, 2131745000, 2131743170, 2131748441, 2131747463};
        this.F = new int[]{2131747823, 2131747460, 2131747461, 2131754251};
        this.G = new int[]{2131747525, 2131747521, 2131747521, 2131747523, 2131747524, 2131747523};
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
                zx7 zx7Var = (zx7) this.x.get(i2);
                this.y.put(Long.valueOf(zx7Var.d), zx7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                zx7 zx7Var2 = (zx7) this.w.get(i3);
                this.y.put(Long.valueOf(zx7Var2.d), zx7Var2);
            }
        }
        if (z) {
            p0();
        }
    }

    public static boolean e0(int i, long j) {
        SharedPreferences sharedPreferences = ij7.s1(i).Z3;
        if (sharedPreferences.contains("stories_" + j)) {
            return a37.v("stories_", j, sharedPreferences, true);
        }
        if (sharedPreferences.contains("EnableAllStories")) {
            return sharedPreferences.getBoolean("EnableAllStories", true);
        }
        return k0(i, j);
    }

    public static boolean k0(int i, long j) {
        ArrayList arrayList = new ArrayList(my6.d0(i).j1);
        Collections.sort(arrayList, Comparator$CC.comparingDouble(new qx7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (ri3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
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
        hashSet.add(Integer.valueOf(vxb.C6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.Z6));
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.s6));
        hashSet.add(Integer.valueOf(vxb.g6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(2131231246);
        yua yuaVar = this.simpleActionBar;
        if (this.s == -1) {
            yuaVar.setTitle(fi6.M0(2131747554, "NotificationsExceptions"));
        } else {
            yuaVar.setTitle(fi6.M0(2131747566, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ly5(this, (byte) 12));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            fva a = this.simpleActionBar.D().a(0, 2131232512);
            a.N();
            a.E0 = new y20(this, (byte) 18);
            a.setSearchFieldHint(fi6.M0(2131745476, "Search"));
        }
        this.d = new wx7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        z54 z54Var = new z54(context, null);
        this.c = z54Var;
        z54Var.setTextSize(18);
        this.c.setText(fi6.M0(2131747857, "NoExceptions"));
        this.c.c();
        ag9 ag9Var = new ag9(context, null);
        this.a = ag9Var;
        ag9Var.y1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new lb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, x2f.c(-1.0f, -1));
        frameLayout.addView(this.c, x2f.c(-1.0f, -1));
        ag9 ag9Var2 = this.a;
        j81 j81Var = new j81(this, context, (byte) 1);
        this.b = j81Var;
        ag9Var2.setAdapter(j81Var);
        this.a.setOnItemClickListener(new et6(this, context, (byte) 11));
        sx7 sx7Var = new sx7(this);
        sx7Var.c = (short) 150;
        sx7Var.e = (short) 350;
        sx7Var.f = (short) 0;
        sx7Var.g = (short) 0;
        sx7Var.d = (short) 0;
        sx7Var.C = false;
        sx7Var.i = new OvershootInterpolator(1.1f);
        sx7Var.o = f73.h;
        sx7Var.m = false;
        this.a.setItemAnimator(sx7Var);
        this.a.setOnScrollListener(new wo7(this, (byte) 2));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.h0) {
            j81 j81Var = this.b;
            if (j81Var != null) {
                j81Var.f();
            }
        } else if (i == ov7.U0) {
            p0();
        }
    }

    public final void f0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.f0():void");
    }

    public final void g0(zx7 zx7Var, View view) {
        String p = mx7.p(zx7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        edit.remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(zx7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(zx7Var);
        }
        if (k0(this.currentAccount, zx7Var.d)) {
            zx7Var.f = true;
            zx7Var.c = 0;
            this.w.add(zx7Var);
        }
        if (view instanceof tkc) {
            tkc tkcVar = (tkc) view;
            tkcVar.f(zx7Var, null, tkcVar.T);
        }
        getNotificationsController().c0(zx7Var.d, 0L, false);
        r0(true);
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 5);
        arrayList.add(new zyb(this.a, 16, new Class[]{tl5.class, tub.class, vub.class, nwb.class, tkc.class, zw7.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        int i = vxb.G6;
        arrayList.add(new zyb(this.a, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i));
        int i2 = vxb.H6;
        arrayList.add(new zyb(this.a, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.a, 0, new Class[]{tkc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, vxb.h6));
        arrayList.add(new zyb(this.a, 0, new Class[]{zw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.a, 0, new Class[]{zw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.a, 262144, new Class[]{pub.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.o6));
        arrayList.add(new zyb(this.a, 262144, new Class[]{pub.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.j7));
        arrayList.add(new zyb(this.a, 262144, new Class[]{pub.class}, new String[]{"imageView"}, (Drawable[]) null, (yyb) null, vxb.p6));
        return arrayList;
    }

    public final int h0() {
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
            if (vub.f[i3] == i) {
                return vub.e[i3];
            }
        }
        return i;
    }

    public final String i0() {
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
        return fi6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final String j0() {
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
        return fi6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    public final void l0(android.content.Context r27, android.view.View r28, int r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.l0(android.content.Context, android.view.View, int, float, float):void");
    }

    public final void m0(zx7 zx7Var, View view) {
        this.simpleActionBar.x(true);
        q0(zx7Var, view, true);
    }

    public final void n0(zx7 zx7Var, View view) {
        this.simpleActionBar.x(true);
        q0(zx7Var, view, false);
    }

    public final void o0(java.util.ArrayList r29) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.o0(java.util.ArrayList):void");
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        String str;
        Ringtone ringtone;
        if (i2 == -1) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            if (uri != null && (ringtone = RingtoneManager.getRingtone(getParentActivity(), uri)) != null) {
                if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = fi6.M0(2131744914, "SoundDefault");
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
            bh9 M = this.a.M(i);
            if (M != null) {
                this.b.t(M, i);
            }
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        r0(true);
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
        r0(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, ov7.h0);
        getNotificationCenter().n(this, ov7.U0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        j81 j81Var = this.b;
        if (j81Var != null) {
            j81Var.f();
        }
        getNotificationCenter().b(this, ov7.h0);
        getNotificationCenter().b(this, ov7.U0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            s0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void p0() {
        ArrayList arrayList;
        if (this.s == 3) {
            my6.d0(this.currentAccount).P0(true);
            arrayList = new ArrayList(my6.d0(this.currentAccount).j1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new cl7(this, arrayList, (byte) 25));
    }

    public final void q0(zx7 zx7Var, View view, boolean z) {
        int i;
        String p = mx7.p(zx7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean k0 = k0(this.currentAccount, zx7Var.d);
        if (z) {
            i = Integer.MAX_VALUE;
        } else {
            i = 0;
        }
        zx7Var.c = i;
        if (zx7Var.f) {
            zx7Var.f = false;
            edit.putBoolean(o40.j("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(zx7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, zx7Var);
        } else if (k0) {
            edit.putBoolean(o40.j("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? !(bool == null || !bool.booleanValue()) : !(bool != null && bool.booleanValue())) {
                g0(zx7Var, view);
                return;
            }
            edit.putBoolean(o40.j("stories_", p), !z).commit();
        }
        if (view instanceof tkc) {
            tkc tkcVar = (tkc) view;
            tkcVar.f(zx7Var, null, tkcVar.T);
        }
        getNotificationsController().c0(zx7Var.d, 0L, false);
        r0(true);
    }

    public final void r0(boolean z) {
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
            String M0 = fi6.M0(2131747486, null);
            ?? naVar = new na(0, true);
            naVar.e = M0;
            arrayList4.add(naVar);
            if (i5 == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(ux7.b(101, fi6.M0(2131747481, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    String M02 = fi6.M0(2131747483, null);
                    if (this.r && ((bool = this.n) == null || !bool.booleanValue())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList4.add(ux7.b(102, M02, z3));
                }
                arrayList4.add(ux7.d(-1, fi6.M0(2131744278, null)));
            } else if (i5 != 4 && i5 != 5) {
                if (i5 == 1) {
                    i3 = 2131747480;
                } else if (i5 == 0) {
                    i3 = 2131747484;
                } else {
                    i3 = 2131747485;
                }
                this.showRow = arrayList4.size();
                arrayList4.add(ux7.b(100, fi6.M0(i3, null), getNotificationsController().v(i5)));
                arrayList4.add(ux7.d(-1, null));
            } else {
                this.messagesRow = arrayList4.size();
                String M03 = fi6.M0(2131747482, null);
                if (!notificationsSettings.getBoolean("EnableReactionsMessages", true)) {
                    i = 2131747488;
                } else if (notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false)) {
                    i = 2131747490;
                } else {
                    i = 2131747489;
                }
                String M04 = fi6.M0(i, null);
                boolean z4 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                ?? naVar2 = new na(6, true);
                naVar2.c = 103;
                naVar2.d = 2131232226;
                naVar2.e = M03;
                naVar2.f = M04;
                naVar2.i = z4;
                arrayList4.add(naVar2);
                this.storiesRow = arrayList4.size();
                String M05 = fi6.M0(2131747479, null);
                if (!notificationsSettings.getBoolean("EnableReactionsStories", true)) {
                    i2 = 2131747488;
                } else if (notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false)) {
                    i2 = 2131747490;
                } else {
                    i2 = 2131747489;
                }
                String M06 = fi6.M0(i2, null);
                boolean z5 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                ?? naVar3 = new na(6, true);
                naVar3.c = 104;
                naVar3.d = 2131232401;
                naVar3.e = M05;
                naVar3.f = M06;
                naVar3.i = z5;
                arrayList4.add(naVar3);
                arrayList4.add(ux7.d(-1, null));
            }
            String M07 = fi6.M0(2131745623, null);
            ?? naVar4 = new na(0, true);
            naVar4.e = M07;
            arrayList4.add(naVar4);
            arrayList4.size();
            if (i5 == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(ux7.b(0, fi6.M0(2131747575, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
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
                arrayList4.add(ux7.b(0, fi6.M0(2131748255, null), z2));
            } else {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(ux7.b(0, fi6.M0(2131747575, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            }
            this.soundRow = arrayList4.size();
            String M08 = fi6.M0(2131744917, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M09 = fi6.M0(2131744914, "SoundDefault");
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
                    string = fi6.M0(2131751638, "CustomSound");
                } else {
                    string = ey7.h0(c, uf4.C(c));
                }
            } else if (string.equals("NoSound")) {
                string = fi6.M0(2131747797, "NoSound");
            } else if (string.equals("Default")) {
                string = fi6.M0(2131744914, "SoundDefault");
            }
            arrayList4.add(ux7.c(3, M08, string));
            if (this.H) {
                this.lightColorRow = arrayList4.size();
                String M010 = fi6.M0(2131748707, "LedColor");
                int h0 = h0();
                ?? naVar5 = new na(3, true);
                naVar5.e = M010;
                naVar5.h = h0;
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
                String M011 = fi6.M0(2131743172, "Vibrate");
                int[] iArr = this.E;
                arrayList4.add(ux7.c(1, M011, fi6.M0(iArr[Utilities.j(i4, iArr.length - 1, 0)], null)));
                if (i5 == 1 || i5 == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(ux7.c(2, fi6.M0(2131746740, "PopupNotification"), i0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(ux7.c(4, fi6.M0(2131747548, "NotificationsImportance"), j0()));
                String M012 = fi6.M0(2131747487, null);
                ?? naVar6 = new na(8, true);
                naVar6.e = M012;
                naVar6.d = 0;
                arrayList4.add(naVar6);
            } else {
                String M013 = fi6.M0(2131747478, null);
                ?? naVar7 = new na(8, true);
                naVar7.e = M013;
                naVar7.d = 1;
                arrayList4.add(naVar7);
            }
            arrayList4.size();
            arrayList4.add(ux7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i5 != 4 && i5 != 5) {
            if (i5 != -1) {
                this.addExceptionRow = arrayList4.size();
                String M014 = fi6.M0(2131747565, "NotificationsAddAnException");
                ?? naVar8 = new na(7, true);
                naVar8.c = 6;
                naVar8.d = 2131232109;
                naVar8.e = M014;
                arrayList4.add(naVar8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i6 = 0; i6 < this.w.size(); i6++) {
                    ?? naVar9 = new na(2, true);
                    naVar9.g = (zx7) this.w.get(i6);
                    arrayList4.add(naVar9);
                }
            }
            if (this.x != null) {
                for (int i7 = 0; i7 < this.x.size(); i7++) {
                    ?? naVar10 = new na(2, true);
                    naVar10.g = (zx7) this.x.get(i7);
                    arrayList4.add(naVar10);
                }
            }
            arrayList4.size();
            if (i5 != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(ux7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M015 = fi6.M0(2131747557, "NotificationsDeleteAllException");
                ?? naVar11 = new na(7, true);
                naVar11.c = 7;
                naVar11.d = 0;
                naVar11.e = M015;
                arrayList4.add(naVar11);
            }
        }
        j81 j81Var = this.b;
        if (j81Var != null) {
            if (z) {
                j81Var.E(arrayList, arrayList4);
            } else {
                j81Var.f();
            }
        }
    }

    public final void s0() {
        int attachedScrapChildCount;
        View Q;
        try {
            if (this.a != null) {
                int v0 = vxb.v0(null, vxb.s6, false);
                int v02 = vxb.v0(null, vxb.Rl, false);
                for (int i = 0; i < 4; i++) {
                    if (i == 0) {
                        attachedScrapChildCount = this.a.getChildCount();
                    } else {
                        ag9 ag9Var = this.a;
                        if (i == 1) {
                            attachedScrapChildCount = ag9Var.getHiddenChildCount();
                        } else if (i == 2) {
                            attachedScrapChildCount = ag9Var.getCachedChildCount();
                        } else {
                            attachedScrapChildCount = ag9Var.getAttachedScrapChildCount();
                        }
                    }
                    for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                        if (i == 0) {
                            Q = this.a.getChildAt(i2);
                        } else {
                            ag9 ag9Var2 = this.a;
                            if (i == 1) {
                                Q = ag9Var2.Y(i2);
                            } else if (i == 2) {
                                Q = ag9Var2.R(i2);
                            } else {
                                Q = ag9Var2.Q(i2);
                            }
                        }
                        if (Q instanceof tkc) {
                            tkc tkcVar = (tkc) Q;
                            tkcVar.b0 = true;
                            tkcVar.R = v0;
                            tkcVar.S = v02;
                            if (i != 0) {
                                ((tkc) Q).i(0);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
