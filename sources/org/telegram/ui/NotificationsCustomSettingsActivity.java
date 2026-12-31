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
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public final int[] H;
    public final int[] I;
    public final int[] J;
    public boolean K;
    public final ArrayList L;
    public final ArrayList M;
    public rb9 a;
    public int addExceptionRow;
    public f81 b;
    public j44 c;
    public fv7 d;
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
        this.H = new int[]{2131743026, 2131744889, 2131743025, 2131748329, 2131747353};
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
                iv7 iv7Var = (iv7) this.x.get(i2);
                this.y.put(Long.valueOf(iv7Var.d), iv7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                iv7 iv7Var2 = (iv7) this.w.get(i3);
                this.y.put(Long.valueOf(iv7Var2.d), iv7Var2);
            }
        }
        if (z) {
            v0();
        }
    }

    public static boolean k0(int i, long j) {
        SharedPreferences sharedPreferences = gg7.w1(i).c4;
        if (sharedPreferences.contains("stories_" + j)) {
            return zo6.y("stories_", j, sharedPreferences, true);
        }
        if (sharedPreferences.contains("EnableAllStories")) {
            return sharedPreferences.getBoolean("EnableAllStories", true);
        }
        return q0(i, j);
    }

    public static boolean q0(int i, long j) {
        ArrayList arrayList = new ArrayList(cw6.e0(i).m1);
        Collections.sort(arrayList, Comparator$CC.comparingDouble(new zu7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (nth.n(((v1d) arrayList.get(i3)).peer) == j) {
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
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.Z6));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(2131231249);
        poa poaVar = this.simpleActionBar;
        if (this.s == -1) {
            poaVar.setTitle(rf6.M0(2131747444, "NotificationsExceptions"));
        } else {
            poaVar.setTitle(rf6.M0(2131747456, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 13));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            woa a = this.simpleActionBar.E().a(0, 2131232517);
            a.O();
            a.H0 = new n30(this, (byte) 18);
            a.setSearchFieldHint(rf6.M0(2131745365, "Search"));
        }
        this.d = new fv7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.c = j44Var;
        j44Var.setTextSize(18);
        this.c.setText(rf6.M0(2131747747, "NoExceptions"));
        this.c.c();
        rb9 rb9Var = new rb9(context, null);
        this.a = rb9Var;
        rb9Var.z1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new l86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, g2i.c(-1.0f, -1));
        frameLayout.addView(this.c, g2i.c(-1.0f, -1));
        rb9 rb9Var2 = this.a;
        f81 f81Var = new f81(this, context, (byte) 2);
        this.b = f81Var;
        rb9Var2.setAdapter(f81Var);
        this.a.setOnItemClickListener(new jk6(this, context, (byte) 14));
        bv7 bv7Var = new bv7(this);
        bv7Var.c = (short) 150;
        bv7Var.e = (short) 350;
        bv7Var.f = (short) 0;
        bv7Var.g = (short) 0;
        bv7Var.d = (short) 0;
        bv7Var.C = false;
        bv7Var.i = new OvershootInterpolator(1.1f);
        bv7Var.o = t43.h;
        bv7Var.m = false;
        this.a.setItemAnimator(bv7Var);
        this.a.setOnScrollListener(new q87(this, (byte) 5));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.h0) {
            f81 f81Var = this.b;
            if (f81Var != null) {
                f81Var.f();
            }
        } else if (i == ws7.U0) {
            v0();
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ra2 ra2Var = new ra2(this, (byte) 5);
        arrayList.add(new dwe(this.a, 16, new Class[]{xi5.class, vre.class, xre.class, pte.class, whf.class, iu7.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        int i = ave.G6;
        arrayList.add(new dwe(this.a, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i));
        int i2 = ave.H6;
        arrayList.add(new dwe(this.a, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.a, 0, new Class[]{whf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ra2Var, ave.h6));
        arrayList.add(new dwe(this.a, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.a, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.o6));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.j7));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.p6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.l0():void");
    }

    public final void m0(iv7 iv7Var, View view) {
        String r = vu7.r(iv7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        edit.remove("stories_" + r).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(iv7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(iv7Var);
        }
        if (q0(this.currentAccount, iv7Var.d)) {
            iv7Var.f = true;
            iv7Var.c = 0;
            this.w.add(iv7Var);
        }
        if (view instanceof whf) {
            whf whfVar = (whf) view;
            whfVar.f(iv7Var, null, whfVar.W);
        }
        getNotificationsController().g0(iv7Var.d, 0L, false);
        x0(true);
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
            if (xre.f[i3] == i) {
                return xre.e[i3];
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
        return rf6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        String str;
        Ringtone ringtone;
        if (i2 == -1) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            if (uri != null && (ringtone = RingtoneManager.getRingtone(getParentActivity(), uri)) != null) {
                if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = rf6.M0(2131744772, "SoundDefault");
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
            getNotificationsController().f0(i3);
            rc9 N = this.a.N(i);
            if (N != null) {
                this.b.t(N, i);
            }
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        x0(true);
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
        x0(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, ws7.h0);
        getNotificationCenter().n(this, ws7.U0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        f81 f81Var = this.b;
        if (f81Var != null) {
            f81Var.f();
        }
        getNotificationCenter().b(this, ws7.h0);
        getNotificationCenter().b(this, ws7.U0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            y0();
        } catch (Exception e) {
            qe4.g(e, true);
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
        return rf6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    public final void r0(android.content.Context r27, android.view.View r28, int r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.r0(android.content.Context, android.view.View, int, float, float):void");
    }

    public final void s0(iv7 iv7Var, View view) {
        this.simpleActionBar.y(true);
        w0(iv7Var, view, true);
    }

    public final void t0(iv7 iv7Var, View view) {
        this.simpleActionBar.y(true);
        w0(iv7Var, view, false);
    }

    public final void u0(java.util.ArrayList r29) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.u0(java.util.ArrayList):void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ArrayList arrayList;
        if (this.s == 3) {
            cw6.e0(this.currentAccount).Q0(true);
            arrayList = new ArrayList(cw6.e0(this.currentAccount).m1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new dr7(this, arrayList, (byte) 11));
    }

    public final void w0(iv7 iv7Var, View view, boolean z) {
        int i;
        String r = vu7.r(iv7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean q0 = q0(this.currentAccount, iv7Var.d);
        if (z) {
            i = Integer.MAX_VALUE;
        } else {
            i = 0;
        }
        iv7Var.c = i;
        if (iv7Var.f) {
            iv7Var.f = false;
            edit.putBoolean(c50.i("stories_", r), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(iv7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, iv7Var);
        } else if (q0) {
            edit.putBoolean(c50.i("stories_", r), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? !(bool == null || !bool.booleanValue()) : !(bool != null && bool.booleanValue())) {
                m0(iv7Var, view);
                return;
            }
            edit.putBoolean(c50.i("stories_", r), !z).commit();
        }
        if (view instanceof whf) {
            whf whfVar = (whf) view;
            whfVar.f(iv7Var, null, whfVar.W);
        }
        getNotificationsController().g0(iv7Var.d, 0L, false);
        x0(true);
    }

    public final void x0(boolean z) {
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
            String M0 = rf6.M0(2131747376, null);
            ?? naVar = new na(0, true);
            naVar.e = M0;
            arrayList4.add(naVar);
            if (i5 == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(dv7.b(101, rf6.M0(2131747371, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    String M02 = rf6.M0(2131747373, null);
                    if (this.r && ((bool = this.n) == null || !bool.booleanValue())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList4.add(dv7.b(102, M02, z3));
                }
                arrayList4.add(dv7.d(-1, rf6.M0(2131744136, null)));
            } else if (i5 != 4 && i5 != 5) {
                if (i5 == 1) {
                    i3 = 2131747370;
                } else if (i5 == 0) {
                    i3 = 2131747374;
                } else {
                    i3 = 2131747375;
                }
                this.showRow = arrayList4.size();
                arrayList4.add(dv7.b(100, rf6.M0(i3, null), getNotificationsController().y(i5)));
                arrayList4.add(dv7.d(-1, null));
            } else {
                this.messagesRow = arrayList4.size();
                String M03 = rf6.M0(2131747372, null);
                if (!notificationsSettings.getBoolean("EnableReactionsMessages", true)) {
                    i = 2131747378;
                } else if (notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false)) {
                    i = 2131747380;
                } else {
                    i = 2131747379;
                }
                String M04 = rf6.M0(i, null);
                boolean z4 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                ?? naVar2 = new na(6, true);
                naVar2.c = 103;
                naVar2.d = 2131232231;
                naVar2.e = M03;
                naVar2.f = M04;
                naVar2.i = z4;
                arrayList4.add(naVar2);
                this.storiesRow = arrayList4.size();
                String M05 = rf6.M0(2131747369, null);
                if (!notificationsSettings.getBoolean("EnableReactionsStories", true)) {
                    i2 = 2131747378;
                } else if (notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false)) {
                    i2 = 2131747380;
                } else {
                    i2 = 2131747379;
                }
                String M06 = rf6.M0(i2, null);
                boolean z5 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                ?? naVar3 = new na(6, true);
                naVar3.c = 104;
                naVar3.d = 2131232406;
                naVar3.e = M05;
                naVar3.f = M06;
                naVar3.i = z5;
                arrayList4.add(naVar3);
                arrayList4.add(dv7.d(-1, null));
            }
            String M07 = rf6.M0(2131745512, null);
            ?? naVar4 = new na(0, true);
            naVar4.e = M07;
            arrayList4.add(naVar4);
            arrayList4.size();
            if (i5 == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(dv7.b(0, rf6.M0(2131747465, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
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
                arrayList4.add(dv7.b(0, rf6.M0(2131748143, null), z2));
            } else {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(dv7.b(0, rf6.M0(2131747465, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            }
            this.soundRow = arrayList4.size();
            String M08 = rf6.M0(2131744775, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M09 = rf6.M0(2131744772, "SoundDefault");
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
                    string = rf6.M0(2131751602, "CustomSound");
                } else {
                    string = ov7.n0(c, le4.D(c));
                }
            } else if (string.equals("NoSound")) {
                string = rf6.M0(2131747687, "NoSound");
            } else if (string.equals("Default")) {
                string = rf6.M0(2131744772, "SoundDefault");
            }
            arrayList4.add(dv7.c(3, M08, string));
            if (this.K) {
                this.lightColorRow = arrayList4.size();
                String M010 = rf6.M0(2131748625, "LedColor");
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
                String M011 = rf6.M0(2131743027, "Vibrate");
                int[] iArr = this.H;
                arrayList4.add(dv7.c(1, M011, rf6.M0(iArr[Utilities.j(i4, iArr.length - 1, 0)], null)));
                if (i5 == 1 || i5 == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(dv7.c(2, rf6.M0(2131746629, "PopupNotification"), o0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(dv7.c(4, rf6.M0(2131747438, "NotificationsImportance"), p0()));
                String M012 = rf6.M0(2131747377, null);
                ?? naVar6 = new na(8, true);
                naVar6.e = M012;
                naVar6.d = 0;
                arrayList4.add(naVar6);
            } else {
                String M013 = rf6.M0(2131747368, null);
                ?? naVar7 = new na(8, true);
                naVar7.e = M013;
                naVar7.d = 1;
                arrayList4.add(naVar7);
            }
            arrayList4.size();
            arrayList4.add(dv7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i5 != 4 && i5 != 5) {
            if (i5 != -1) {
                this.addExceptionRow = arrayList4.size();
                String M014 = rf6.M0(2131747455, "NotificationsAddAnException");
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
                    naVar9.g = (iv7) this.w.get(i6);
                    arrayList4.add(naVar9);
                }
            }
            if (this.x != null) {
                for (int i7 = 0; i7 < this.x.size(); i7++) {
                    ?? naVar10 = new na(2, true);
                    naVar10.g = (iv7) this.x.get(i7);
                    arrayList4.add(naVar10);
                }
            }
            arrayList4.size();
            if (i5 != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(dv7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M015 = rf6.M0(2131747447, "NotificationsDeleteAllException");
                ?? naVar11 = new na(7, true);
                naVar11.c = 7;
                naVar11.d = 0;
                naVar11.e = M015;
                arrayList4.add(naVar11);
            }
        }
        f81 f81Var = this.b;
        if (f81Var != null) {
            if (z) {
                f81Var.E(arrayList, arrayList4);
            } else {
                f81Var.f();
            }
        }
    }

    public final void y0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.a != null) {
                int v0 = ave.v0(null, ave.s6, false);
                int v02 = ave.v0(null, ave.Rl, false);
                for (int i = 0; i < 4; i++) {
                    if (i == 0) {
                        attachedScrapChildCount = this.a.getChildCount();
                    } else {
                        rb9 rb9Var = this.a;
                        if (i == 1) {
                            attachedScrapChildCount = rb9Var.getHiddenChildCount();
                        } else if (i == 2) {
                            attachedScrapChildCount = rb9Var.getCachedChildCount();
                        } else {
                            attachedScrapChildCount = rb9Var.getAttachedScrapChildCount();
                        }
                    }
                    for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                        if (i == 0) {
                            R = this.a.getChildAt(i2);
                        } else {
                            rb9 rb9Var2 = this.a;
                            if (i == 1) {
                                R = rb9Var2.Z(i2);
                            } else if (i == 2) {
                                R = rb9Var2.S(i2);
                            } else {
                                R = rb9Var2.R(i2);
                            }
                        }
                        if (R instanceof whf) {
                            whf whfVar = (whf) R;
                            whfVar.e0 = true;
                            whfVar.U = v0;
                            whfVar.V = v02;
                            if (i != 0) {
                                ((whf) R).i(0);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
