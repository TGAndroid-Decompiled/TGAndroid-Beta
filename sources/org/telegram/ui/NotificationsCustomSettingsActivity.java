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
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements zu7 {
    public final int[] E;
    public final int[] F;
    public final int[] G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public hf9 a;
    public int addExceptionRow;
    public g81 b;
    public n54 c;
    public mx7 d;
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
        this.E = new int[]{2131743201, 2131745030, 2131743200, 2131748458, 2131747487};
        this.F = new int[]{2131747847, 2131747484, 2131747485, 2131754251};
        this.G = new int[]{2131747549, 2131747545, 2131747545, 2131747547, 2131747548, 2131747547};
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
                px7 px7Var = (px7) this.x.get(i2);
                this.y.put(Long.valueOf(px7Var.d), px7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                px7 px7Var2 = (px7) this.w.get(i3);
                this.y.put(Long.valueOf(px7Var2.d), px7Var2);
            }
        }
        if (z) {
            o0();
        }
    }

    public static boolean d0(int i, long j) {
        SharedPreferences sharedPreferences = xi7.s1(i).Z3;
        if (sharedPreferences.contains("stories_" + j)) {
            return j07.v("stories_", j, sharedPreferences, true);
        }
        if (sharedPreferences.contains("EnableAllStories")) {
            return sharedPreferences.getBoolean("EnableAllStories", true);
        }
        return j0(i, j);
    }

    public static boolean j0(int i, long j) {
        ArrayList arrayList = new ArrayList(dy6.d0(i).j1);
        Collections.sort(arrayList, Comparator$CC.comparingDouble(new gx7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (gi3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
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
        hashSet.add(Integer.valueOf(nwb.I6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.f7));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(2131231246);
        xta xtaVar = this.simpleActionBar;
        if (this.s == -1) {
            xtaVar.setTitle(kh6.M0(2131747578, "NotificationsExceptions"));
        } else {
            xtaVar.setTitle(kh6.M0(2131747590, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 12));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            eua a = this.simpleActionBar.E().a(0, 2131232512);
            a.N();
            a.E0 = new z20(this, (byte) 18);
            a.setSearchFieldHint(kh6.M0(2131745500, "Search"));
        }
        this.d = new mx7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n54 n54Var = new n54(context, null);
        this.c = n54Var;
        n54Var.setTextSize(18);
        this.c.setText(kh6.M0(2131747881, "NoExceptions"));
        this.c.c();
        hf9 hf9Var = new hf9(context, null);
        this.a = hf9Var;
        hf9Var.y1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new ra6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, k1f.c(-1.0f, -1));
        frameLayout.addView(this.c, k1f.c(-1.0f, -1));
        hf9 hf9Var2 = this.a;
        g81 g81Var = new g81(this, context, (byte) 1);
        this.b = g81Var;
        hf9Var2.setAdapter(g81Var);
        this.a.setOnItemClickListener(new ns6(this, context));
        ix7 ix7Var = new ix7(this);
        ix7Var.c = (short) 150;
        ix7Var.e = (short) 350;
        ix7Var.f = (short) 0;
        ix7Var.g = (short) 0;
        ix7Var.d = (short) 0;
        ix7Var.C = false;
        ix7Var.i = new OvershootInterpolator(1.1f);
        ix7Var.o = t63.h;
        ix7Var.m = false;
        this.a.setItemAnimator(ix7Var);
        this.a.setOnScrollListener(new no7(this, (byte) 2));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.h0) {
            g81 g81Var = this.b;
            if (g81Var != null) {
                g81Var.f();
            }
        } else if (i == dv7.U0) {
            o0();
        }
    }

    public final void e0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.e0():void");
    }

    public final void f0(px7 px7Var, View view) {
        String p = cx7.p(px7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        edit.remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(px7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(px7Var);
        }
        if (j0(this.currentAccount, px7Var.d)) {
            px7Var.f = true;
            px7Var.c = 0;
            this.w.add(px7Var);
        }
        if (view instanceof kjc) {
            kjc kjcVar = (kjc) view;
            kjcVar.f(px7Var, null, kjcVar.T);
        }
        getNotificationsController().c0(px7Var.d, 0L, false);
        q0(true);
    }

    public final int g0() {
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
            if (mtb.f[i3] == i) {
                return mtb.e[i3];
            }
        }
        return i;
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cc2 cc2Var = new cc2(this, (byte) 5);
        arrayList.add(new nxb(this.a, 16, new Class[]{zk5.class, ktb.class, mtb.class, evb.class, kjc.class, ow7.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        int i = nwb.M6;
        arrayList.add(new nxb(this.a, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i));
        int i2 = nwb.N6;
        arrayList.add(new nxb(this.a, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.a, 0, new Class[]{kjc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, cc2Var, nwb.n6));
        arrayList.add(new nxb(this.a, 0, new Class[]{ow7.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.a, 0, new Class[]{ow7.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.u6));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.p7));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.v6));
        return arrayList;
    }

    public final String h0() {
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
        return kh6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    public final String i0() {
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
        return kh6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(android.content.Context r27, android.view.View r28, int r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.k0(android.content.Context, android.view.View, int, float, float):void");
    }

    public final void l0(px7 px7Var, View view) {
        this.simpleActionBar.x(true);
        p0(px7Var, view, true);
    }

    public final void m0(px7 px7Var, View view) {
        this.simpleActionBar.x(true);
        p0(px7Var, view, false);
    }

    public final void n0(java.util.ArrayList r29) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.n0(java.util.ArrayList):void");
    }

    public final void o0() {
        ArrayList arrayList;
        if (this.s == 3) {
            dy6.d0(this.currentAccount).P0(true);
            arrayList = new ArrayList(dy6.d0(this.currentAccount).j1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new sk7(this, arrayList, (byte) 26));
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        String str;
        Ringtone ringtone;
        if (i2 == -1) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            if (uri != null && (ringtone = RingtoneManager.getRingtone(getParentActivity(), uri)) != null) {
                if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = kh6.M0(2131744944, "SoundDefault");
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
            ig9 L = this.a.L(i);
            if (L != null) {
                this.b.t(L, i);
            }
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        q0(true);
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
        q0(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, dv7.h0);
        getNotificationCenter().n(this, dv7.U0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        g81 g81Var = this.b;
        if (g81Var != null) {
            g81Var.f();
        }
        getNotificationCenter().b(this, dv7.h0);
        getNotificationCenter().b(this, dv7.U0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            r0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void p0(px7 px7Var, View view, boolean z) {
        int i;
        String p = cx7.p(px7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean j0 = j0(this.currentAccount, px7Var.d);
        if (z) {
            i = Integer.MAX_VALUE;
        } else {
            i = 0;
        }
        px7Var.c = i;
        if (px7Var.f) {
            px7Var.f = false;
            edit.putBoolean(k10.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(px7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, px7Var);
        } else if (j0) {
            edit.putBoolean(k10.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? !(bool == null || !bool.booleanValue()) : !(bool != null && bool.booleanValue())) {
                f0(px7Var, view);
                return;
            }
            edit.putBoolean(k10.i("stories_", p), !z).commit();
        }
        if (view instanceof kjc) {
            kjc kjcVar = (kjc) view;
            kjcVar.f(px7Var, null, kjcVar.T);
        }
        getNotificationsController().c0(px7Var.d, 0L, false);
        q0(true);
    }

    public final void q0(boolean z) {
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
            String M0 = kh6.M0(2131747510, null);
            ?? naVar = new na(0, true);
            naVar.e = M0;
            arrayList4.add(naVar);
            if (i5 == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(kx7.b(101, kh6.M0(2131747505, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    String M02 = kh6.M0(2131747507, null);
                    if (this.r && ((bool = this.n) == null || !bool.booleanValue())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList4.add(kx7.b(102, M02, z3));
                }
                arrayList4.add(kx7.d(-1, kh6.M0(2131744308, null)));
            } else if (i5 != 4 && i5 != 5) {
                if (i5 == 1) {
                    i3 = 2131747504;
                } else if (i5 == 0) {
                    i3 = 2131747508;
                } else {
                    i3 = 2131747509;
                }
                this.showRow = arrayList4.size();
                arrayList4.add(kx7.b(100, kh6.M0(i3, null), getNotificationsController().v(i5)));
                arrayList4.add(kx7.d(-1, null));
            } else {
                this.messagesRow = arrayList4.size();
                String M03 = kh6.M0(2131747506, null);
                if (!notificationsSettings.getBoolean("EnableReactionsMessages", true)) {
                    i = 2131747512;
                } else if (notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false)) {
                    i = 2131747514;
                } else {
                    i = 2131747513;
                }
                String M04 = kh6.M0(i, null);
                boolean z4 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                ?? naVar2 = new na(6, true);
                naVar2.c = 103;
                naVar2.d = 2131232226;
                naVar2.e = M03;
                naVar2.f = M04;
                naVar2.i = z4;
                arrayList4.add(naVar2);
                this.storiesRow = arrayList4.size();
                String M05 = kh6.M0(2131747503, null);
                if (!notificationsSettings.getBoolean("EnableReactionsStories", true)) {
                    i2 = 2131747512;
                } else if (notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false)) {
                    i2 = 2131747514;
                } else {
                    i2 = 2131747513;
                }
                String M06 = kh6.M0(i2, null);
                boolean z5 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                ?? naVar3 = new na(6, true);
                naVar3.c = 104;
                naVar3.d = 2131232401;
                naVar3.e = M05;
                naVar3.f = M06;
                naVar3.i = z5;
                arrayList4.add(naVar3);
                arrayList4.add(kx7.d(-1, null));
            }
            String M07 = kh6.M0(2131745647, null);
            ?? naVar4 = new na(0, true);
            naVar4.e = M07;
            arrayList4.add(naVar4);
            arrayList4.size();
            if (i5 == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(kx7.b(0, kh6.M0(2131747599, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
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
                arrayList4.add(kx7.b(0, kh6.M0(2131748272, null), z2));
            } else {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(kx7.b(0, kh6.M0(2131747599, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            }
            this.soundRow = arrayList4.size();
            String M08 = kh6.M0(2131744947, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M09 = kh6.M0(2131744944, "SoundDefault");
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
                    string = kh6.M0(2131751637, "CustomSound");
                } else {
                    string = ux7.g0(c, hf4.C(c));
                }
            } else if (string.equals("NoSound")) {
                string = kh6.M0(2131747821, "NoSound");
            } else if (string.equals("Default")) {
                string = kh6.M0(2131744944, "SoundDefault");
            }
            arrayList4.add(kx7.c(3, M08, string));
            if (this.H) {
                this.lightColorRow = arrayList4.size();
                String M010 = kh6.M0(2131748724, "LedColor");
                int g0 = g0();
                ?? naVar5 = new na(3, true);
                naVar5.e = M010;
                naVar5.h = g0;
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
                String M011 = kh6.M0(2131743202, "Vibrate");
                int[] iArr = this.E;
                arrayList4.add(kx7.c(1, M011, kh6.M0(iArr[Utilities.j(i4, iArr.length - 1, 0)], null)));
                if (i5 == 1 || i5 == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(kx7.c(2, kh6.M0(2131746764, "PopupNotification"), h0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(kx7.c(4, kh6.M0(2131747572, "NotificationsImportance"), i0()));
                String M012 = kh6.M0(2131747511, null);
                ?? naVar6 = new na(8, true);
                naVar6.e = M012;
                naVar6.d = 0;
                arrayList4.add(naVar6);
            } else {
                String M013 = kh6.M0(2131747502, null);
                ?? naVar7 = new na(8, true);
                naVar7.e = M013;
                naVar7.d = 1;
                arrayList4.add(naVar7);
            }
            arrayList4.size();
            arrayList4.add(kx7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i5 != 4 && i5 != 5) {
            if (i5 != -1) {
                this.addExceptionRow = arrayList4.size();
                String M014 = kh6.M0(2131747589, "NotificationsAddAnException");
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
                    naVar9.g = (px7) this.w.get(i6);
                    arrayList4.add(naVar9);
                }
            }
            if (this.x != null) {
                for (int i7 = 0; i7 < this.x.size(); i7++) {
                    ?? naVar10 = new na(2, true);
                    naVar10.g = (px7) this.x.get(i7);
                    arrayList4.add(naVar10);
                }
            }
            arrayList4.size();
            if (i5 != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(kx7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M015 = kh6.M0(2131747581, "NotificationsDeleteAllException");
                ?? naVar11 = new na(7, true);
                naVar11.c = 7;
                naVar11.d = 0;
                naVar11.e = M015;
                arrayList4.add(naVar11);
            }
        }
        g81 g81Var = this.b;
        if (g81Var != null) {
            if (z) {
                g81Var.E(arrayList, arrayList4);
            } else {
                g81Var.f();
            }
        }
    }

    public final void r0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.a != null) {
                int x0 = nwb.x0(null, nwb.y6, false);
                int x02 = nwb.x0(null, nwb.Xl, false);
                for (int i = 0; i < 4; i++) {
                    if (i == 0) {
                        attachedScrapChildCount = this.a.getChildCount();
                    } else {
                        hf9 hf9Var = this.a;
                        if (i == 1) {
                            attachedScrapChildCount = hf9Var.getHiddenChildCount();
                        } else if (i == 2) {
                            attachedScrapChildCount = hf9Var.getCachedChildCount();
                        } else {
                            attachedScrapChildCount = hf9Var.getAttachedScrapChildCount();
                        }
                    }
                    for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                        if (i == 0) {
                            P = this.a.getChildAt(i2);
                        } else {
                            hf9 hf9Var2 = this.a;
                            if (i == 1) {
                                P = hf9Var2.X(i2);
                            } else if (i == 2) {
                                P = hf9Var2.Q(i2);
                            } else {
                                P = hf9Var2.P(i2);
                            }
                        }
                        if (P instanceof kjc) {
                            kjc kjcVar = (kjc) P;
                            kjcVar.b0 = true;
                            kjcVar.R = x0;
                            kjcVar.S = x02;
                            if (i != 0) {
                                ((kjc) P).i(0);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
