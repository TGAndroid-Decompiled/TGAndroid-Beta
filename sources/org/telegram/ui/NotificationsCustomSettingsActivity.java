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
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements ut7 {
    public final int[] E;
    public final int[] F;
    public final int[] G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public ce9 a;
    public int addExceptionRow;
    public b81 b;
    public j54 c;
    public hw7 d;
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
        this.E = new int[]{2131743210, 2131745039, 2131743209, 2131748467, 2131747496};
        this.F = new int[]{2131747856, 2131747493, 2131747494, 2131754251};
        this.G = new int[]{2131747558, 2131747554, 2131747554, 2131747556, 2131747557, 2131747556};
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
                kw7 kw7Var = (kw7) this.x.get(i2);
                this.y.put(Long.valueOf(kw7Var.d), kw7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                kw7 kw7Var2 = (kw7) this.w.get(i3);
                this.y.put(Long.valueOf(kw7Var2.d), kw7Var2);
            }
        }
        if (z) {
            o0();
        }
    }

    public static boolean d0(int i, long j) {
        SharedPreferences sharedPreferences = qh7.s1(i).Z3;
        if (sharedPreferences.contains("stories_" + j)) {
            return ez6.v("stories_", j, sharedPreferences, true);
        }
        if (sharedPreferences.contains("EnableAllStories")) {
            return sharedPreferences.getBoolean("EnableAllStories", true);
        }
        return j0(i, j);
    }

    public static boolean j0(int i, long j) {
        ArrayList arrayList = new ArrayList(yw6.d0(i).j1);
        Collections.sort(arrayList, Comparator$CC.comparingDouble(new bw7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (ai3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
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
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.f7));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(2131231246);
        ata ataVar = this.simpleActionBar;
        if (this.s == -1) {
            ataVar.setTitle(fg6.M0(2131747587, "NotificationsExceptions"));
        } else {
            ataVar.setTitle(fg6.M0(2131747599, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 12));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            hta a = this.simpleActionBar.D().a(0, 2131232510);
            a.N();
            a.E0 = new u20(this, (byte) 18);
            a.setSearchFieldHint(fg6.M0(2131745509, "Search"));
        }
        this.d = new hw7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j54 j54Var = new j54(context, null);
        this.c = j54Var;
        j54Var.setTextSize(18);
        this.c.setText(fg6.M0(2131747890, "NoExceptions"));
        this.c.c();
        ce9 ce9Var = new ce9(context, null);
        this.a = ce9Var;
        ce9Var.y1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new l96(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, n0f.c(-1.0f, -1));
        frameLayout.addView(this.c, n0f.c(-1.0f, -1));
        ce9 ce9Var2 = this.a;
        b81 b81Var = new b81(this, context, (byte) 1);
        this.b = b81Var;
        ce9Var2.setAdapter(b81Var);
        this.a.setOnItemClickListener(new ir6(this, context));
        dw7 dw7Var = new dw7(this);
        dw7Var.c = (short) 150;
        dw7Var.e = (short) 350;
        dw7Var.f = (short) 0;
        dw7Var.g = (short) 0;
        dw7Var.d = (short) 0;
        dw7Var.C = false;
        dw7Var.i = new OvershootInterpolator(1.1f);
        dw7Var.o = n63.h;
        dw7Var.m = false;
        this.a.setItemAnimator(dw7Var);
        this.a.setOnScrollListener(new wr7(this, (byte) 1));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.h0) {
            b81 b81Var = this.b;
            if (b81Var != null) {
                b81Var.f();
            }
        } else if (i == yt7.U0) {
            o0();
        }
    }

    public final void e0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.e0():void");
    }

    public final void f0(kw7 kw7Var, View view) {
        String p = xv7.p(kw7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        edit.remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(kw7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(kw7Var);
        }
        if (j0(this.currentAccount, kw7Var.d)) {
            kw7Var.f = true;
            kw7Var.c = 0;
            this.w.add(kw7Var);
        }
        if (view instanceof ric) {
            ric ricVar = (ric) view;
            ricVar.f(kw7Var, null, ricVar.T);
        }
        getNotificationsController().c0(kw7Var.d, 0L, false);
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
            if (qsb.f[i3] == i) {
                return qsb.e[i3];
            }
        }
        return i;
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xb2 xb2Var = new xb2(this, (byte) 5);
        arrayList.add(new swb(this.a, 16, new Class[]{vj5.class, osb.class, qsb.class, iub.class, ric.class, jv7.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        int i = svb.M6;
        arrayList.add(new swb(this.a, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i));
        int i2 = svb.N6;
        arrayList.add(new swb(this.a, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.a, 0, new Class[]{ric.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, xb2Var, svb.n6));
        arrayList.add(new swb(this.a, 0, new Class[]{jv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.a, 0, new Class[]{jv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.a, 262144, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.u6));
        arrayList.add(new swb(this.a, 262144, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.p7));
        arrayList.add(new swb(this.a, 262144, new Class[]{ksb.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.v6));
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
        return fg6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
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
        return fg6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(android.content.Context r27, android.view.View r28, int r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.k0(android.content.Context, android.view.View, int, float, float):void");
    }

    public final void l0(kw7 kw7Var, View view) {
        this.simpleActionBar.x(true);
        p0(kw7Var, view, true);
    }

    public final void m0(kw7 kw7Var, View view) {
        this.simpleActionBar.x(true);
        p0(kw7Var, view, false);
    }

    public final void n0(java.util.ArrayList r29) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.n0(java.util.ArrayList):void");
    }

    public final void o0() {
        ArrayList arrayList;
        if (this.s == 3) {
            yw6.d0(this.currentAccount).P0(true);
            arrayList = new ArrayList(yw6.d0(this.currentAccount).j1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new sj7(this, arrayList, (byte) 23));
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        String str;
        Ringtone ringtone;
        if (i2 == -1) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            if (uri != null && (ringtone = RingtoneManager.getRingtone(getParentActivity(), uri)) != null) {
                if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = fg6.M0(2131744953, "SoundDefault");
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
            ef9 L = this.a.L(i);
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
        getNotificationCenter().n(this, yt7.h0);
        getNotificationCenter().n(this, yt7.U0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        b81 b81Var = this.b;
        if (b81Var != null) {
            b81Var.f();
        }
        getNotificationCenter().b(this, yt7.h0);
        getNotificationCenter().b(this, yt7.U0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            r0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void p0(kw7 kw7Var, View view, boolean z) {
        int i;
        String p = xv7.p(kw7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean j0 = j0(this.currentAccount, kw7Var.d);
        if (z) {
            i = Integer.MAX_VALUE;
        } else {
            i = 0;
        }
        kw7Var.c = i;
        if (kw7Var.f) {
            kw7Var.f = false;
            edit.putBoolean(f10.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(kw7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, kw7Var);
        } else if (j0) {
            edit.putBoolean(f10.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? !(bool == null || !bool.booleanValue()) : !(bool != null && bool.booleanValue())) {
                f0(kw7Var, view);
                return;
            }
            edit.putBoolean(f10.i("stories_", p), !z).commit();
        }
        if (view instanceof ric) {
            ric ricVar = (ric) view;
            ricVar.f(kw7Var, null, ricVar.T);
        }
        getNotificationsController().c0(kw7Var.d, 0L, false);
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
            String M0 = fg6.M0(2131747519, null);
            ?? maVar = new ma(0, true);
            maVar.e = M0;
            arrayList4.add(maVar);
            if (i5 == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(fw7.b(101, fg6.M0(2131747514, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    String M02 = fg6.M0(2131747516, null);
                    if (this.r && ((bool = this.n) == null || !bool.booleanValue())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList4.add(fw7.b(102, M02, z3));
                }
                arrayList4.add(fw7.d(-1, fg6.M0(2131744317, null)));
            } else if (i5 != 4 && i5 != 5) {
                if (i5 == 1) {
                    i3 = 2131747513;
                } else if (i5 == 0) {
                    i3 = 2131747517;
                } else {
                    i3 = 2131747518;
                }
                this.showRow = arrayList4.size();
                arrayList4.add(fw7.b(100, fg6.M0(i3, null), getNotificationsController().v(i5)));
                arrayList4.add(fw7.d(-1, null));
            } else {
                this.messagesRow = arrayList4.size();
                String M03 = fg6.M0(2131747515, null);
                if (!notificationsSettings.getBoolean("EnableReactionsMessages", true)) {
                    i = 2131747521;
                } else if (notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false)) {
                    i = 2131747523;
                } else {
                    i = 2131747522;
                }
                String M04 = fg6.M0(i, null);
                boolean z4 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                ?? maVar2 = new ma(6, true);
                maVar2.c = 103;
                maVar2.d = 2131232224;
                maVar2.e = M03;
                maVar2.f = M04;
                maVar2.i = z4;
                arrayList4.add(maVar2);
                this.storiesRow = arrayList4.size();
                String M05 = fg6.M0(2131747512, null);
                if (!notificationsSettings.getBoolean("EnableReactionsStories", true)) {
                    i2 = 2131747521;
                } else if (notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false)) {
                    i2 = 2131747523;
                } else {
                    i2 = 2131747522;
                }
                String M06 = fg6.M0(i2, null);
                boolean z5 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                ?? maVar3 = new ma(6, true);
                maVar3.c = 104;
                maVar3.d = 2131232399;
                maVar3.e = M05;
                maVar3.f = M06;
                maVar3.i = z5;
                arrayList4.add(maVar3);
                arrayList4.add(fw7.d(-1, null));
            }
            String M07 = fg6.M0(2131745656, null);
            ?? maVar4 = new ma(0, true);
            maVar4.e = M07;
            arrayList4.add(maVar4);
            arrayList4.size();
            if (i5 == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(fw7.b(0, fg6.M0(2131747608, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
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
                arrayList4.add(fw7.b(0, fg6.M0(2131748281, null), z2));
            } else {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(fw7.b(0, fg6.M0(2131747608, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            }
            this.soundRow = arrayList4.size();
            String M08 = fg6.M0(2131744956, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M09 = fg6.M0(2131744953, "SoundDefault");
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
                    string = fg6.M0(2131751637, "CustomSound");
                } else {
                    string = pw7.g0(c, df4.C(c));
                }
            } else if (string.equals("NoSound")) {
                string = fg6.M0(2131747830, "NoSound");
            } else if (string.equals("Default")) {
                string = fg6.M0(2131744953, "SoundDefault");
            }
            arrayList4.add(fw7.c(3, M08, string));
            if (this.H) {
                this.lightColorRow = arrayList4.size();
                String M010 = fg6.M0(2131748733, "LedColor");
                int g0 = g0();
                ?? maVar5 = new ma(3, true);
                maVar5.e = M010;
                maVar5.h = g0;
                arrayList4.add(maVar5);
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
                String M011 = fg6.M0(2131743211, "Vibrate");
                int[] iArr = this.E;
                arrayList4.add(fw7.c(1, M011, fg6.M0(iArr[Utilities.j(i4, iArr.length - 1, 0)], null)));
                if (i5 == 1 || i5 == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(fw7.c(2, fg6.M0(2131746773, "PopupNotification"), h0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(fw7.c(4, fg6.M0(2131747581, "NotificationsImportance"), i0()));
                String M012 = fg6.M0(2131747520, null);
                ?? maVar6 = new ma(8, true);
                maVar6.e = M012;
                maVar6.d = 0;
                arrayList4.add(maVar6);
            } else {
                String M013 = fg6.M0(2131747511, null);
                ?? maVar7 = new ma(8, true);
                maVar7.e = M013;
                maVar7.d = 1;
                arrayList4.add(maVar7);
            }
            arrayList4.size();
            arrayList4.add(fw7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i5 != 4 && i5 != 5) {
            if (i5 != -1) {
                this.addExceptionRow = arrayList4.size();
                String M014 = fg6.M0(2131747598, "NotificationsAddAnException");
                ?? maVar8 = new ma(7, true);
                maVar8.c = 6;
                maVar8.d = 2131232107;
                maVar8.e = M014;
                arrayList4.add(maVar8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i6 = 0; i6 < this.w.size(); i6++) {
                    ?? maVar9 = new ma(2, true);
                    maVar9.g = (kw7) this.w.get(i6);
                    arrayList4.add(maVar9);
                }
            }
            if (this.x != null) {
                for (int i7 = 0; i7 < this.x.size(); i7++) {
                    ?? maVar10 = new ma(2, true);
                    maVar10.g = (kw7) this.x.get(i7);
                    arrayList4.add(maVar10);
                }
            }
            arrayList4.size();
            if (i5 != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(fw7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M015 = fg6.M0(2131747590, "NotificationsDeleteAllException");
                ?? maVar11 = new ma(7, true);
                maVar11.c = 7;
                maVar11.d = 0;
                maVar11.e = M015;
                arrayList4.add(maVar11);
            }
        }
        b81 b81Var = this.b;
        if (b81Var != null) {
            if (z) {
                b81Var.E(arrayList, arrayList4);
            } else {
                b81Var.f();
            }
        }
    }

    public final void r0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.a != null) {
                int x0 = svb.x0(null, svb.y6, false);
                int x02 = svb.x0(null, svb.Xl, false);
                for (int i = 0; i < 4; i++) {
                    if (i == 0) {
                        attachedScrapChildCount = this.a.getChildCount();
                    } else {
                        ce9 ce9Var = this.a;
                        if (i == 1) {
                            attachedScrapChildCount = ce9Var.getHiddenChildCount();
                        } else if (i == 2) {
                            attachedScrapChildCount = ce9Var.getCachedChildCount();
                        } else {
                            attachedScrapChildCount = ce9Var.getAttachedScrapChildCount();
                        }
                    }
                    for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                        if (i == 0) {
                            P = this.a.getChildAt(i2);
                        } else {
                            ce9 ce9Var2 = this.a;
                            if (i == 1) {
                                P = ce9Var2.X(i2);
                            } else if (i == 2) {
                                P = ce9Var2.Q(i2);
                            } else {
                                P = ce9Var2.P(i2);
                            }
                        }
                        if (P instanceof ric) {
                            ric ricVar = (ric) P;
                            ricVar.b0 = true;
                            ricVar.R = x0;
                            ricVar.S = x02;
                            if (i != 0) {
                                ((ric) P).i(0);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
