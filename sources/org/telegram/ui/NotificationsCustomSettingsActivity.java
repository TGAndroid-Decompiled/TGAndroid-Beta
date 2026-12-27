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
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements a38 {
    public final int[] H;
    public final int[] I;
    public final int[] J;
    public boolean K;
    public final ArrayList L;
    public final ArrayList M;
    public oo9 a;
    public int addExceptionRow;
    public v91 b;
    public w94 c;
    public n58 d;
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
                q58 q58Var = (q58) this.x.get(i2);
                this.y.put(Long.valueOf(q58Var.d), q58Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                q58 q58Var2 = (q58) this.w.get(i3);
                this.y.put(Long.valueOf(q58Var2.d), q58Var2);
            }
        }
        if (z) {
            w0();
        }
    }

    public static boolean l0(int i, long j) {
        SharedPreferences sharedPreferences = kq7.w1(i).c4;
        if (sharedPreferences.contains("stories_" + j)) {
            return qz6.x("stories_", j, sharedPreferences, true);
        }
        if (sharedPreferences.contains("EnableAllStories")) {
            return sharedPreferences.getBoolean("EnableAllStories", true);
        }
        return r0(i, j);
    }

    public static boolean r0(int i, long j) {
        ArrayList arrayList = new ArrayList(q57.e0(i).m1);
        Collections.sort(arrayList, Comparator$CC.comparingDouble(new g58((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (dm3.n(((t9c) arrayList.get(i3)).peer) == j) {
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
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.Z6));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(2131231249);
        n4b n4bVar = this.simpleActionBar;
        if (this.s == -1) {
            n4bVar.setTitle(qo6.M0(2131747477, "NotificationsExceptions"));
        } else {
            n4bVar.setTitle(qo6.M0(2131747489, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 12));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            u4b a = this.simpleActionBar.E().a(0, 2131232517);
            a.N();
            a.H0 = new h40(this, (byte) 18);
            a.setSearchFieldHint(qo6.M0(2131745398, "Search"));
        }
        this.d = new n58(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        w94 w94Var = new w94(context, null);
        this.c = w94Var;
        w94Var.setTextSize(18);
        this.c.setText(qo6.M0(2131747780, "NoExceptions"));
        this.c.c();
        oo9 oo9Var = new oo9(context, null);
        this.a = oo9Var;
        oo9Var.z1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new xh6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, tzg.c(-1.0f, -1));
        frameLayout.addView(this.c, tzg.c(-1.0f, -1));
        oo9 oo9Var2 = this.a;
        v91 v91Var = new v91(this, context, (byte) 1);
        this.b = v91Var;
        oo9Var2.setAdapter(v91Var);
        this.a.setOnItemClickListener(new tt6(this, context, (byte) 14));
        i58 i58Var = new i58(this);
        i58Var.c = (short) 150;
        i58Var.e = (short) 350;
        i58Var.f = (short) 0;
        i58Var.g = (short) 0;
        i58Var.d = (short) 0;
        i58Var.C = false;
        i58Var.i = new OvershootInterpolator(1.1f);
        i58Var.o = d93.h;
        i58Var.m = false;
        this.a.setItemAnimator(i58Var);
        this.a.setOnScrollListener(new bk7(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.h0) {
            v91 v91Var = this.b;
            if (v91Var != null) {
                v91Var.f();
            }
        } else if (i == e38.U0) {
            w0();
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        be2 be2Var = new be2(this, (byte) 5);
        arrayList.add(new ssd(this.a, 16, new Class[]{or5.class, lod.class, nod.class, fqd.class, jfe.class, p48.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        int i = ord.G6;
        arrayList.add(new ssd(this.a, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i));
        int i2 = ord.H6;
        arrayList.add(new ssd(this.a, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.a, 0, new Class[]{jfe.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, be2Var, ord.h6));
        arrayList.add(new ssd(this.a, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.a, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.a, 262144, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.o6));
        arrayList.add(new ssd(this.a, 262144, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.j7));
        arrayList.add(new ssd(this.a, 262144, new Class[]{hod.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.p6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.m0():void");
    }

    public final void n0(q58 q58Var, View view) {
        String p = c58.p(q58Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        edit.remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(q58Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(q58Var);
        }
        if (r0(this.currentAccount, q58Var.d)) {
            q58Var.f = true;
            q58Var.c = 0;
            this.w.add(q58Var);
        }
        if (view instanceof jfe) {
            jfe jfeVar = (jfe) view;
            jfeVar.f(q58Var, null, jfeVar.W);
        }
        getNotificationsController().c0(q58Var.d, 0L, false);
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
            if (nod.f[i3] == i) {
                return nod.e[i3];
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
                    str = qo6.M0(2131744807, "SoundDefault");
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
            pp9 N = this.a.N(i);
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
        getNotificationCenter().n(this, e38.h0);
        getNotificationCenter().n(this, e38.U0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        v91 v91Var = this.b;
        if (v91Var != null) {
            v91Var.f();
        }
        getNotificationCenter().b(this, e38.h0);
        getNotificationCenter().b(this, e38.U0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            z0();
        } catch (Exception e) {
            mk4.g(e, true);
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
        return qo6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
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
        return qo6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    public final void s0(android.content.Context r27, android.view.View r28, int r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.s0(android.content.Context, android.view.View, int, float, float):void");
    }

    public final void t0(q58 q58Var, View view) {
        this.simpleActionBar.y(true);
        x0(q58Var, view, true);
    }

    public final void u0(q58 q58Var, View view) {
        this.simpleActionBar.y(true);
        x0(q58Var, view, false);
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
            q57.e0(this.currentAccount).Q0(true);
            arrayList = new ArrayList(q57.e0(this.currentAccount).m1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new y18(this, arrayList, (byte) 9));
    }

    public final void x0(q58 q58Var, View view, boolean z) {
        int i;
        String p = c58.p(q58Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean r0 = r0(this.currentAccount, q58Var.d);
        if (z) {
            i = Integer.MAX_VALUE;
        } else {
            i = 0;
        }
        q58Var.c = i;
        if (q58Var.f) {
            q58Var.f = false;
            edit.putBoolean(w50.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(q58Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, q58Var);
        } else if (r0) {
            edit.putBoolean(w50.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? !(bool == null || !bool.booleanValue()) : !(bool != null && bool.booleanValue())) {
                n0(q58Var, view);
                return;
            }
            edit.putBoolean(w50.i("stories_", p), !z).commit();
        }
        if (view instanceof jfe) {
            jfe jfeVar = (jfe) view;
            jfeVar.f(q58Var, null, jfeVar.W);
        }
        getNotificationsController().c0(q58Var.d, 0L, false);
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
            String M0 = qo6.M0(2131747409, null);
            ?? naVar = new na(0, true);
            naVar.e = M0;
            arrayList4.add(naVar);
            if (i5 == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(l58.b(101, qo6.M0(2131747404, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    String M02 = qo6.M0(2131747406, null);
                    if (this.r && ((bool = this.n) == null || !bool.booleanValue())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList4.add(l58.b(102, M02, z3));
                }
                arrayList4.add(l58.d(-1, qo6.M0(2131744171, null)));
            } else if (i5 != 4 && i5 != 5) {
                if (i5 == 1) {
                    i3 = 2131747403;
                } else if (i5 == 0) {
                    i3 = 2131747407;
                } else {
                    i3 = 2131747408;
                }
                this.showRow = arrayList4.size();
                arrayList4.add(l58.b(100, qo6.M0(i3, null), getNotificationsController().v(i5)));
                arrayList4.add(l58.d(-1, null));
            } else {
                this.messagesRow = arrayList4.size();
                String M03 = qo6.M0(2131747405, null);
                if (!notificationsSettings.getBoolean("EnableReactionsMessages", true)) {
                    i = 2131747411;
                } else if (notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false)) {
                    i = 2131747413;
                } else {
                    i = 2131747412;
                }
                String M04 = qo6.M0(i, null);
                boolean z4 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                ?? naVar2 = new na(6, true);
                naVar2.c = 103;
                naVar2.d = 2131232231;
                naVar2.e = M03;
                naVar2.f = M04;
                naVar2.i = z4;
                arrayList4.add(naVar2);
                this.storiesRow = arrayList4.size();
                String M05 = qo6.M0(2131747402, null);
                if (!notificationsSettings.getBoolean("EnableReactionsStories", true)) {
                    i2 = 2131747411;
                } else if (notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false)) {
                    i2 = 2131747413;
                } else {
                    i2 = 2131747412;
                }
                String M06 = qo6.M0(i2, null);
                boolean z5 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                ?? naVar3 = new na(6, true);
                naVar3.c = 104;
                naVar3.d = 2131232406;
                naVar3.e = M05;
                naVar3.f = M06;
                naVar3.i = z5;
                arrayList4.add(naVar3);
                arrayList4.add(l58.d(-1, null));
            }
            String M07 = qo6.M0(2131745545, null);
            ?? naVar4 = new na(0, true);
            naVar4.e = M07;
            arrayList4.add(naVar4);
            arrayList4.size();
            if (i5 == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(l58.b(0, qo6.M0(2131747498, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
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
                arrayList4.add(l58.b(0, qo6.M0(2131748176, null), z2));
            } else {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(l58.b(0, qo6.M0(2131747498, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            }
            this.soundRow = arrayList4.size();
            String M08 = qo6.M0(2131744810, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M09 = qo6.M0(2131744807, "SoundDefault");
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
                    string = qo6.M0(2131751602, "CustomSound");
                } else {
                    string = v58.o0(c, hk4.D(c));
                }
            } else if (string.equals("NoSound")) {
                string = qo6.M0(2131747720, "NoSound");
            } else if (string.equals("Default")) {
                string = qo6.M0(2131744807, "SoundDefault");
            }
            arrayList4.add(l58.c(3, M08, string));
            if (this.K) {
                this.lightColorRow = arrayList4.size();
                String M010 = qo6.M0(2131748628, "LedColor");
                int o0 = o0();
                ?? naVar5 = new na(3, true);
                naVar5.e = M010;
                naVar5.h = o0;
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
                String M011 = qo6.M0(2131743063, "Vibrate");
                int[] iArr = this.H;
                arrayList4.add(l58.c(1, M011, qo6.M0(iArr[Utilities.j(i4, iArr.length - 1, 0)], null)));
                if (i5 == 1 || i5 == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(l58.c(2, qo6.M0(2131746662, "PopupNotification"), p0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(l58.c(4, qo6.M0(2131747471, "NotificationsImportance"), q0()));
                String M012 = qo6.M0(2131747410, null);
                ?? naVar6 = new na(8, true);
                naVar6.e = M012;
                naVar6.d = 0;
                arrayList4.add(naVar6);
            } else {
                String M013 = qo6.M0(2131747401, null);
                ?? naVar7 = new na(8, true);
                naVar7.e = M013;
                naVar7.d = 1;
                arrayList4.add(naVar7);
            }
            arrayList4.size();
            arrayList4.add(l58.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i5 != 4 && i5 != 5) {
            if (i5 != -1) {
                this.addExceptionRow = arrayList4.size();
                String M014 = qo6.M0(2131747488, "NotificationsAddAnException");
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
                    naVar9.g = (q58) this.w.get(i6);
                    arrayList4.add(naVar9);
                }
            }
            if (this.x != null) {
                for (int i7 = 0; i7 < this.x.size(); i7++) {
                    ?? naVar10 = new na(2, true);
                    naVar10.g = (q58) this.x.get(i7);
                    arrayList4.add(naVar10);
                }
            }
            arrayList4.size();
            if (i5 != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(l58.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M015 = qo6.M0(2131747480, "NotificationsDeleteAllException");
                ?? naVar11 = new na(7, true);
                naVar11.c = 7;
                naVar11.d = 0;
                naVar11.e = M015;
                arrayList4.add(naVar11);
            }
        }
        v91 v91Var = this.b;
        if (v91Var != null) {
            if (z) {
                v91Var.E(arrayList, arrayList4);
            } else {
                v91Var.f();
            }
        }
    }

    public final void z0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.a != null) {
                int v0 = ord.v0(null, ord.s6, false);
                int v02 = ord.v0(null, ord.Rl, false);
                for (int i = 0; i < 4; i++) {
                    if (i == 0) {
                        attachedScrapChildCount = this.a.getChildCount();
                    } else {
                        oo9 oo9Var = this.a;
                        if (i == 1) {
                            attachedScrapChildCount = oo9Var.getHiddenChildCount();
                        } else if (i == 2) {
                            attachedScrapChildCount = oo9Var.getCachedChildCount();
                        } else {
                            attachedScrapChildCount = oo9Var.getAttachedScrapChildCount();
                        }
                    }
                    for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                        if (i == 0) {
                            R = this.a.getChildAt(i2);
                        } else {
                            oo9 oo9Var2 = this.a;
                            if (i == 1) {
                                R = oo9Var2.Z(i2);
                            } else if (i == 2) {
                                R = oo9Var2.S(i2);
                            } else {
                                R = oo9Var2.R(i2);
                            }
                        }
                        if (R instanceof jfe) {
                            jfe jfeVar = (jfe) R;
                            jfeVar.e0 = true;
                            jfeVar.U = v0;
                            jfeVar.V = v02;
                            if (i != 0) {
                                ((jfe) R).i(0);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
