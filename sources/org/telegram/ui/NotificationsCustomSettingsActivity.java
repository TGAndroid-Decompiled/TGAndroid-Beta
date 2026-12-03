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
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements as7 {
    public final int[] E;
    public final int[] F;
    public final int[] G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public mc9 a;
    public int addExceptionRow;
    public w71 b;
    public f54 c;
    public qu7 d;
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
        this.E = new int[]{2131743251, 2131745078, 2131743250, 2131748466, 2131747535};
        this.F = new int[]{2131747895, 2131747532, 2131747533, 2131754251};
        this.G = new int[]{2131747597, 2131747593, 2131747593, 2131747595, 2131747596, 2131747595};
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
                tu7 tu7Var = (tu7) this.x.get(i2);
                this.y.put(Long.valueOf(tu7Var.d), tu7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                tu7 tu7Var2 = (tu7) this.w.get(i3);
                this.y.put(Long.valueOf(tu7Var2.d), tu7Var2);
            }
        }
        if (z) {
            o0();
        }
    }

    public static boolean d0(int i, long j) {
        SharedPreferences sharedPreferences = ah7.s1(i).Z3;
        if (sharedPreferences.contains("stories_" + j)) {
            return x07.v("stories_", j, sharedPreferences, true);
        }
        if (sharedPreferences.contains("EnableAllStories")) {
            return sharedPreferences.getBoolean("EnableAllStories", true);
        }
        return j0(i, j);
    }

    public static boolean j0(int i, long j) {
        ArrayList arrayList = new ArrayList(iw6.d0(i).j1);
        Collections.sort(arrayList, Comparator$CC.comparingDouble(new ju7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (vh3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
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
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.f7));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(2131231246);
        bra braVar = this.simpleActionBar;
        if (this.s == -1) {
            braVar.setTitle(qf6.M0(2131747626, "NotificationsExceptions"));
        } else {
            braVar.setTitle(qf6.M0(2131747638, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new zv5(this, (byte) 12));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            ira a = this.simpleActionBar.C().a(0, 2131232506);
            a.N();
            a.E0 = new p20(this, (byte) 17);
            a.setSearchFieldHint(qf6.M0(2131745548, "Search"));
        }
        this.d = new qu7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        f54 f54Var = new f54(context, null);
        this.c = f54Var;
        f54Var.setTextSize(18);
        this.c.setText(qf6.M0(2131747929, "NoExceptions"));
        this.c.c();
        mc9 mc9Var = new mc9(context, null);
        this.a = mc9Var;
        mc9Var.y1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new w86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, sye.c(-1.0f, -1));
        frameLayout.addView(this.c, sye.c(-1.0f, -1));
        mc9 mc9Var2 = this.a;
        w71 w71Var = new w71(this, context, (byte) 1);
        this.b = w71Var;
        mc9Var2.setAdapter(w71Var);
        this.a.setOnItemClickListener(new rq6(this, context));
        lu7 lu7Var = new lu7(this);
        lu7Var.c = (short) 150;
        lu7Var.e = (short) 350;
        lu7Var.f = (short) 0;
        lu7Var.g = (short) 0;
        lu7Var.d = (short) 0;
        lu7Var.C = false;
        lu7Var.i = new OvershootInterpolator(1.1f);
        lu7Var.o = k63.h;
        lu7Var.m = false;
        this.a.setItemAnimator(lu7Var);
        this.a.setOnScrollListener(new mu7(this, (byte) 0));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.f0) {
            w71 w71Var = this.b;
            if (w71Var != null) {
                w71Var.f();
            }
        } else if (i == es7.S0) {
            o0();
        }
    }

    public final void e0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.e0():void");
    }

    public final void f0(tu7 tu7Var, View view) {
        String p = fu7.p(tu7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        edit.remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(tu7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(tu7Var);
        }
        if (j0(this.currentAccount, tu7Var.d)) {
            tu7Var.f = true;
            tu7Var.c = 0;
            this.w.add(tu7Var);
        }
        if (view instanceof vgc) {
            vgc vgcVar = (vgc) view;
            vgcVar.f(tu7Var, null, vgcVar.T);
        }
        getNotificationsController().c0(tu7Var.d, 0L, false);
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
            if (wqb.f[i3] == i) {
                return wqb.e[i3];
            }
        }
        return i;
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        tb2 tb2Var = new tb2(this, (byte) 5);
        arrayList.add(new wub(this.a, 16, new Class[]{hj5.class, uqb.class, wqb.class, osb.class, vgc.class, qt7.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        int i = wtb.M6;
        arrayList.add(new wub(this.a, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i));
        int i2 = wtb.N6;
        arrayList.add(new wub(this.a, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.a, 0, new Class[]{vgc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, tb2Var, wtb.n6));
        arrayList.add(new wub(this.a, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.a, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.a, 262144, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.u6));
        arrayList.add(new wub(this.a, 262144, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.p7));
        arrayList.add(new wub(this.a, 262144, new Class[]{qqb.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.v6));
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
        return qf6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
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
        return qf6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(android.content.Context r27, android.view.View r28, int r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.k0(android.content.Context, android.view.View, int, float, float):void");
    }

    public final void l0(tu7 tu7Var, View view) {
        this.simpleActionBar.w(true);
        p0(tu7Var, view, true);
    }

    public final void m0(tu7 tu7Var, View view) {
        this.simpleActionBar.w(true);
        p0(tu7Var, view, false);
    }

    public final void n0(java.util.ArrayList r29) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.n0(java.util.ArrayList):void");
    }

    public final void o0() {
        ArrayList arrayList;
        if (this.s == 3) {
            iw6.d0(this.currentAccount).P0(true);
            arrayList = new ArrayList(iw6.d0(this.currentAccount).j1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new sp7(this, arrayList, (byte) 14));
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        String str;
        Ringtone ringtone;
        if (i2 == -1) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            if (uri != null && (ringtone = RingtoneManager.getRingtone(getParentActivity(), uri)) != null) {
                if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = qf6.M0(2131744992, "SoundDefault");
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
            pd9 L = this.a.L(i);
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
        getNotificationCenter().n(this, es7.f0);
        getNotificationCenter().n(this, es7.S0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        w71 w71Var = this.b;
        if (w71Var != null) {
            w71Var.f();
        }
        getNotificationCenter().b(this, es7.f0);
        getNotificationCenter().b(this, es7.S0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            r0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void p0(tu7 tu7Var, View view, boolean z) {
        int i;
        String p = fu7.p(tu7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean j0 = j0(this.currentAccount, tu7Var.d);
        if (z) {
            i = Integer.MAX_VALUE;
        } else {
            i = 0;
        }
        tu7Var.c = i;
        if (tu7Var.f) {
            tu7Var.f = false;
            edit.putBoolean(a10.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(tu7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, tu7Var);
        } else if (j0) {
            edit.putBoolean(a10.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? !(bool == null || !bool.booleanValue()) : !(bool != null && bool.booleanValue())) {
                f0(tu7Var, view);
                return;
            }
            edit.putBoolean(a10.i("stories_", p), !z).commit();
        }
        if (view instanceof vgc) {
            vgc vgcVar = (vgc) view;
            vgcVar.f(tu7Var, null, vgcVar.T);
        }
        getNotificationsController().c0(tu7Var.d, 0L, false);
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
            String M0 = qf6.M0(2131747558, null);
            ?? kaVar = new ka(0, true);
            kaVar.e = M0;
            arrayList4.add(kaVar);
            if (i5 == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(ou7.b(101, qf6.M0(2131747553, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    String M02 = qf6.M0(2131747555, null);
                    if (this.r && ((bool = this.n) == null || !bool.booleanValue())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList4.add(ou7.b(102, M02, z3));
                }
                arrayList4.add(ou7.d(-1, qf6.M0(2131744358, null)));
            } else if (i5 != 4 && i5 != 5) {
                if (i5 == 1) {
                    i3 = 2131747552;
                } else if (i5 == 0) {
                    i3 = 2131747556;
                } else {
                    i3 = 2131747557;
                }
                this.showRow = arrayList4.size();
                arrayList4.add(ou7.b(100, qf6.M0(i3, null), getNotificationsController().v(i5)));
                arrayList4.add(ou7.d(-1, null));
            } else {
                this.messagesRow = arrayList4.size();
                String M03 = qf6.M0(2131747554, null);
                if (!notificationsSettings.getBoolean("EnableReactionsMessages", true)) {
                    i = 2131747560;
                } else if (notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false)) {
                    i = 2131747562;
                } else {
                    i = 2131747561;
                }
                String M04 = qf6.M0(i, null);
                boolean z4 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                ?? kaVar2 = new ka(6, true);
                kaVar2.c = 103;
                kaVar2.d = 2131232224;
                kaVar2.e = M03;
                kaVar2.f = M04;
                kaVar2.i = z4;
                arrayList4.add(kaVar2);
                this.storiesRow = arrayList4.size();
                String M05 = qf6.M0(2131747551, null);
                if (!notificationsSettings.getBoolean("EnableReactionsStories", true)) {
                    i2 = 2131747560;
                } else if (notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false)) {
                    i2 = 2131747562;
                } else {
                    i2 = 2131747561;
                }
                String M06 = qf6.M0(i2, null);
                boolean z5 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                ?? kaVar3 = new ka(6, true);
                kaVar3.c = 104;
                kaVar3.d = 2131232399;
                kaVar3.e = M05;
                kaVar3.f = M06;
                kaVar3.i = z5;
                arrayList4.add(kaVar3);
                arrayList4.add(ou7.d(-1, null));
            }
            String M07 = qf6.M0(2131745695, null);
            ?? kaVar4 = new ka(0, true);
            kaVar4.e = M07;
            arrayList4.add(kaVar4);
            arrayList4.size();
            if (i5 == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(ou7.b(0, qf6.M0(2131747647, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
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
                arrayList4.add(ou7.b(0, qf6.M0(2131748280, null), z2));
            } else {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(ou7.b(0, qf6.M0(2131747647, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            }
            this.soundRow = arrayList4.size();
            String M08 = qf6.M0(2131744995, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M09 = qf6.M0(2131744992, "SoundDefault");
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
                    string = qf6.M0(2131751636, "CustomSound");
                } else {
                    string = yu7.g0(c, qe4.C(c));
                }
            } else if (string.equals("NoSound")) {
                string = qf6.M0(2131747869, "NoSound");
            } else if (string.equals("Default")) {
                string = qf6.M0(2131744992, "SoundDefault");
            }
            arrayList4.add(ou7.c(3, M08, string));
            if (this.H) {
                this.lightColorRow = arrayList4.size();
                String M010 = qf6.M0(2131748732, "LedColor");
                int g0 = g0();
                ?? kaVar5 = new ka(3, true);
                kaVar5.e = M010;
                kaVar5.h = g0;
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
                String M011 = qf6.M0(2131743252, "Vibrate");
                int[] iArr = this.E;
                arrayList4.add(ou7.c(1, M011, qf6.M0(iArr[Utilities.j(i4, iArr.length - 1, 0)], null)));
                if (i5 == 1 || i5 == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(ou7.c(2, qf6.M0(2131746812, "PopupNotification"), h0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(ou7.c(4, qf6.M0(2131747620, "NotificationsImportance"), i0()));
                String M012 = qf6.M0(2131747559, null);
                ?? kaVar6 = new ka(8, true);
                kaVar6.e = M012;
                kaVar6.d = 0;
                arrayList4.add(kaVar6);
            } else {
                String M013 = qf6.M0(2131747550, null);
                ?? kaVar7 = new ka(8, true);
                kaVar7.e = M013;
                kaVar7.d = 1;
                arrayList4.add(kaVar7);
            }
            arrayList4.size();
            arrayList4.add(ou7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i5 != 4 && i5 != 5) {
            if (i5 != -1) {
                this.addExceptionRow = arrayList4.size();
                String M014 = qf6.M0(2131747637, "NotificationsAddAnException");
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
                    kaVar9.g = (tu7) this.w.get(i6);
                    arrayList4.add(kaVar9);
                }
            }
            if (this.x != null) {
                for (int i7 = 0; i7 < this.x.size(); i7++) {
                    ?? kaVar10 = new ka(2, true);
                    kaVar10.g = (tu7) this.x.get(i7);
                    arrayList4.add(kaVar10);
                }
            }
            arrayList4.size();
            if (i5 != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(ou7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M015 = qf6.M0(2131747629, "NotificationsDeleteAllException");
                ?? kaVar11 = new ka(7, true);
                kaVar11.c = 7;
                kaVar11.d = 0;
                kaVar11.e = M015;
                arrayList4.add(kaVar11);
            }
        }
        w71 w71Var = this.b;
        if (w71Var != null) {
            if (z) {
                w71Var.E(arrayList, arrayList4);
            } else {
                w71Var.f();
            }
        }
    }

    public final void r0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.a != null) {
                int w0 = wtb.w0(null, wtb.y6, false);
                int w02 = wtb.w0(null, wtb.Zl, false);
                for (int i = 0; i < 4; i++) {
                    if (i == 0) {
                        attachedScrapChildCount = this.a.getChildCount();
                    } else {
                        mc9 mc9Var = this.a;
                        if (i == 1) {
                            attachedScrapChildCount = mc9Var.getHiddenChildCount();
                        } else if (i == 2) {
                            attachedScrapChildCount = mc9Var.getCachedChildCount();
                        } else {
                            attachedScrapChildCount = mc9Var.getAttachedScrapChildCount();
                        }
                    }
                    for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                        if (i == 0) {
                            P = this.a.getChildAt(i2);
                        } else {
                            mc9 mc9Var2 = this.a;
                            if (i == 1) {
                                P = mc9Var2.X(i2);
                            } else if (i == 2) {
                                P = mc9Var2.Q(i2);
                            } else {
                                P = mc9Var2.P(i2);
                            }
                        }
                        if (P instanceof vgc) {
                            vgc vgcVar = (vgc) P;
                            vgcVar.b0 = true;
                            vgcVar.R = w0;
                            vgcVar.S = w02;
                            if (i != 0) {
                                ((vgc) P).i(0);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
