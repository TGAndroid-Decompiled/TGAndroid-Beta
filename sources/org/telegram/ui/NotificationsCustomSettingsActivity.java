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
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements kr7 {
    public final int[] E;
    public final int[] F;
    public final int[] G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public ub9 a;
    public int addExceptionRow;
    public j71 b;
    public j44 c;
    public au7 d;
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
        this.E = new int[]{2131743255, 2131745081, 2131743254, 2131748466, 2131747535};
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
                du7 du7Var = (du7) this.x.get(i2);
                this.y.put(Long.valueOf(du7Var.d), du7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                du7 du7Var2 = (du7) this.w.get(i3);
                this.y.put(Long.valueOf(du7Var2.d), du7Var2);
            }
        }
        if (z) {
            o0();
        }
    }

    public static boolean d0(int i, long j) {
        SharedPreferences sharedPreferences = fg7.s1(i).X3;
        if (sharedPreferences.contains("stories_" + j)) {
            return rw6.w("stories_", j, sharedPreferences, true);
        }
        if (sharedPreferences.contains("EnableAllStories")) {
            return sharedPreferences.getBoolean("EnableAllStories", true);
        }
        return j0(i, j);
    }

    public static boolean j0(int i, long j) {
        ArrayList arrayList = new ArrayList(nv6.d0(i).j1);
        Collections.sort(arrayList, Comparator$CC.comparingDouble(new tt7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (bh3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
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
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.f7));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.m6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(2131231246);
        lqa lqaVar = this.simpleActionBar;
        if (this.s == -1) {
            lqaVar.setTitle(ue6.M0(2131747626, "NotificationsExceptions"));
        } else {
            lqaVar.setTitle(ue6.M0(2131747638, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 12));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            sqa a = this.simpleActionBar.F().a(0, 2131232506);
            a.N();
            a.E0 = new b20(this, (byte) 17);
            a.setSearchFieldHint(ue6.M0(2131745551, "Search"));
        }
        this.d = new au7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.c = j44Var;
        j44Var.setTextSize(18);
        this.c.setText(ue6.M0(2131747929, "NoExceptions"));
        this.c.c();
        ub9 ub9Var = new ub9(context, null);
        this.a = ub9Var;
        ub9Var.x1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new a86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, vxe.c(-1.0f, -1));
        frameLayout.addView(this.c, vxe.c(-1.0f, -1));
        ub9 ub9Var2 = this.a;
        j71 j71Var = new j71(this, context, (byte) 1);
        this.b = j71Var;
        ub9Var2.setAdapter(j71Var);
        this.a.setOnItemClickListener(new wp6(this, context));
        vt7 vt7Var = new vt7(this);
        vt7Var.c = (short) 150;
        vt7Var.e = (short) 350;
        vt7Var.f = (short) 0;
        vt7Var.g = (short) 0;
        vt7Var.d = (short) 0;
        vt7Var.C = false;
        vt7Var.i = new OvershootInterpolator(1.1f);
        vt7Var.o = q53.h;
        vt7Var.m = false;
        this.a.setItemAnimator(vt7Var);
        this.a.setOnScrollListener(new wt7(this, (byte) 0));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.f0) {
            j71 j71Var = this.b;
            if (j71Var != null) {
                j71Var.f();
            }
        } else if (i == or7.S0) {
            o0();
        }
    }

    public final void e0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.e0():void");
    }

    public final void f0(du7 du7Var, View view) {
        String p = pt7.p(du7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        edit.remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(du7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(du7Var);
        }
        if (j0(this.currentAccount, du7Var.d)) {
            du7Var.f = true;
            du7Var.c = 0;
            this.w.add(du7Var);
        }
        if (view instanceof agc) {
            agc agcVar = (agc) view;
            agcVar.f(du7Var, null, agcVar.T);
        }
        getNotificationsController().c0(du7Var.d, 0L, false);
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
            if (dqb.f[i3] == i) {
                return dqb.e[i3];
            }
        }
        return i;
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fb2 fb2Var = new fb2(this, (byte) 5);
        arrayList.add(new eub(this.a, 16, new Class[]{li5.class, bqb.class, dqb.class, vrb.class, agc.class, at7.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        int i = etb.M6;
        arrayList.add(new eub(this.a, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i));
        int i2 = etb.N6;
        arrayList.add(new eub(this.a, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.a, 0, new Class[]{agc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fb2Var, etb.n6));
        arrayList.add(new eub(this.a, 0, new Class[]{at7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.a, 0, new Class[]{at7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.a, 262144, new Class[]{xpb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.u6));
        arrayList.add(new eub(this.a, 262144, new Class[]{xpb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.p7));
        arrayList.add(new eub(this.a, 262144, new Class[]{xpb.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, etb.v6));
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
        return ue6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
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
        return ue6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(android.content.Context r27, android.view.View r28, int r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.k0(android.content.Context, android.view.View, int, float, float):void");
    }

    public final void l0(du7 du7Var, View view) {
        this.simpleActionBar.x(true);
        p0(du7Var, view, true);
    }

    public final void m0(du7 du7Var, View view) {
        this.simpleActionBar.x(true);
        p0(du7Var, view, false);
    }

    public final void n0(java.util.ArrayList r29) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.n0(java.util.ArrayList):void");
    }

    public final void o0() {
        ArrayList arrayList;
        if (this.s == 3) {
            nv6.d0(this.currentAccount).P0(true);
            arrayList = new ArrayList(nv6.d0(this.currentAccount).j1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.c(new cp7(this, arrayList, (byte) 14));
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        String str;
        Ringtone ringtone;
        if (i2 == -1) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            if (uri != null && (ringtone = RingtoneManager.getRingtone(getParentActivity(), uri)) != null) {
                if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = ue6.M0(2131744995, "SoundDefault");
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
            zc9 L = this.a.L(i);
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
        getNotificationCenter().n(this, or7.f0);
        getNotificationCenter().n(this, or7.S0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        j71 j71Var = this.b;
        if (j71Var != null) {
            j71Var.f();
        }
        getNotificationCenter().b(this, or7.f0);
        getNotificationCenter().b(this, or7.S0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            r0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void p0(du7 du7Var, View view, boolean z) {
        int i;
        String p = pt7.p(du7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean j0 = j0(this.currentAccount, du7Var.d);
        if (z) {
            i = Integer.MAX_VALUE;
        } else {
            i = 0;
        }
        du7Var.c = i;
        if (du7Var.f) {
            du7Var.f = false;
            edit.putBoolean(m00.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(du7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, du7Var);
        } else if (j0) {
            edit.putBoolean(m00.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? !(bool == null || !bool.booleanValue()) : !(bool != null && bool.booleanValue())) {
                f0(du7Var, view);
                return;
            }
            edit.putBoolean(m00.i("stories_", p), !z).commit();
        }
        if (view instanceof agc) {
            agc agcVar = (agc) view;
            agcVar.f(du7Var, null, agcVar.T);
        }
        getNotificationsController().c0(du7Var.d, 0L, false);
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
            String M0 = ue6.M0(2131747558, null);
            ?? jaVar = new ja(0, true);
            jaVar.e = M0;
            arrayList4.add(jaVar);
            if (i5 == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(yt7.b(101, ue6.M0(2131747553, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    String M02 = ue6.M0(2131747555, null);
                    if (this.r && ((bool = this.n) == null || !bool.booleanValue())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList4.add(yt7.b(102, M02, z3));
                }
                arrayList4.add(yt7.d(-1, ue6.M0(2131744362, null)));
            } else if (i5 != 4 && i5 != 5) {
                if (i5 == 1) {
                    i3 = 2131747552;
                } else if (i5 == 0) {
                    i3 = 2131747556;
                } else {
                    i3 = 2131747557;
                }
                this.showRow = arrayList4.size();
                arrayList4.add(yt7.b(100, ue6.M0(i3, null), getNotificationsController().v(i5)));
                arrayList4.add(yt7.d(-1, null));
            } else {
                this.messagesRow = arrayList4.size();
                String M03 = ue6.M0(2131747554, null);
                if (!notificationsSettings.getBoolean("EnableReactionsMessages", true)) {
                    i = 2131747560;
                } else if (notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false)) {
                    i = 2131747562;
                } else {
                    i = 2131747561;
                }
                String M04 = ue6.M0(i, null);
                boolean z4 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                ?? jaVar2 = new ja(6, true);
                jaVar2.c = 103;
                jaVar2.d = 2131232224;
                jaVar2.e = M03;
                jaVar2.f = M04;
                jaVar2.i = z4;
                arrayList4.add(jaVar2);
                this.storiesRow = arrayList4.size();
                String M05 = ue6.M0(2131747551, null);
                if (!notificationsSettings.getBoolean("EnableReactionsStories", true)) {
                    i2 = 2131747560;
                } else if (notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false)) {
                    i2 = 2131747562;
                } else {
                    i2 = 2131747561;
                }
                String M06 = ue6.M0(i2, null);
                boolean z5 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                ?? jaVar3 = new ja(6, true);
                jaVar3.c = 104;
                jaVar3.d = 2131232399;
                jaVar3.e = M05;
                jaVar3.f = M06;
                jaVar3.i = z5;
                arrayList4.add(jaVar3);
                arrayList4.add(yt7.d(-1, null));
            }
            String M07 = ue6.M0(2131745698, null);
            ?? jaVar4 = new ja(0, true);
            jaVar4.e = M07;
            arrayList4.add(jaVar4);
            arrayList4.size();
            if (i5 == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(yt7.b(0, ue6.M0(2131747647, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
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
                arrayList4.add(yt7.b(0, ue6.M0(2131748280, null), z2));
            } else {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(yt7.b(0, ue6.M0(2131747647, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            }
            this.soundRow = arrayList4.size();
            String M08 = ue6.M0(2131744998, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M09 = ue6.M0(2131744995, "SoundDefault");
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
                    string = ue6.M0(2131751636, "CustomSound");
                } else {
                    string = iu7.g0(c, ud4.C(c));
                }
            } else if (string.equals("NoSound")) {
                string = ue6.M0(2131747869, "NoSound");
            } else if (string.equals("Default")) {
                string = ue6.M0(2131744995, "SoundDefault");
            }
            arrayList4.add(yt7.c(3, M08, string));
            if (this.H) {
                this.lightColorRow = arrayList4.size();
                String M010 = ue6.M0(2131748732, "LedColor");
                int g0 = g0();
                ?? jaVar5 = new ja(3, true);
                jaVar5.e = M010;
                jaVar5.h = g0;
                arrayList4.add(jaVar5);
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
                String M011 = ue6.M0(2131743256, "Vibrate");
                int[] iArr = this.E;
                arrayList4.add(yt7.c(1, M011, ue6.M0(iArr[Utilities.j(i4, iArr.length - 1, 0)], null)));
                if (i5 == 1 || i5 == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(yt7.c(2, ue6.M0(2131746812, "PopupNotification"), h0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(yt7.c(4, ue6.M0(2131747620, "NotificationsImportance"), i0()));
                String M012 = ue6.M0(2131747559, null);
                ?? jaVar6 = new ja(8, true);
                jaVar6.e = M012;
                jaVar6.d = 0;
                arrayList4.add(jaVar6);
            } else {
                String M013 = ue6.M0(2131747550, null);
                ?? jaVar7 = new ja(8, true);
                jaVar7.e = M013;
                jaVar7.d = 1;
                arrayList4.add(jaVar7);
            }
            arrayList4.size();
            arrayList4.add(yt7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i5 != 4 && i5 != 5) {
            if (i5 != -1) {
                this.addExceptionRow = arrayList4.size();
                String M014 = ue6.M0(2131747637, "NotificationsAddAnException");
                ?? jaVar8 = new ja(7, true);
                jaVar8.c = 6;
                jaVar8.d = 2131232107;
                jaVar8.e = M014;
                arrayList4.add(jaVar8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i6 = 0; i6 < this.w.size(); i6++) {
                    ?? jaVar9 = new ja(2, true);
                    jaVar9.g = (du7) this.w.get(i6);
                    arrayList4.add(jaVar9);
                }
            }
            if (this.x != null) {
                for (int i7 = 0; i7 < this.x.size(); i7++) {
                    ?? jaVar10 = new ja(2, true);
                    jaVar10.g = (du7) this.x.get(i7);
                    arrayList4.add(jaVar10);
                }
            }
            arrayList4.size();
            if (i5 != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(yt7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M015 = ue6.M0(2131747629, "NotificationsDeleteAllException");
                ?? jaVar11 = new ja(7, true);
                jaVar11.c = 7;
                jaVar11.d = 0;
                jaVar11.e = M015;
                arrayList4.add(jaVar11);
            }
        }
        j71 j71Var = this.b;
        if (j71Var != null) {
            if (z) {
                j71Var.E(arrayList, arrayList4);
            } else {
                j71Var.f();
            }
        }
    }

    public final void r0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.a != null) {
                int w0 = etb.w0(null, etb.y6, false);
                int w02 = etb.w0(null, etb.Zl, false);
                for (int i = 0; i < 4; i++) {
                    if (i == 0) {
                        attachedScrapChildCount = this.a.getChildCount();
                    } else {
                        ub9 ub9Var = this.a;
                        if (i == 1) {
                            attachedScrapChildCount = ub9Var.getHiddenChildCount();
                        } else if (i == 2) {
                            attachedScrapChildCount = ub9Var.getCachedChildCount();
                        } else {
                            attachedScrapChildCount = ub9Var.getAttachedScrapChildCount();
                        }
                    }
                    for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                        if (i == 0) {
                            P = this.a.getChildAt(i2);
                        } else {
                            ub9 ub9Var2 = this.a;
                            if (i == 1) {
                                P = ub9Var2.X(i2);
                            } else if (i == 2) {
                                P = ub9Var2.Q(i2);
                            } else {
                                P = ub9Var2.P(i2);
                            }
                        }
                        if (P instanceof agc) {
                            agc agcVar = (agc) P;
                            agcVar.b0 = true;
                            agcVar.R = w0;
                            agcVar.S = w02;
                            if (i != 0) {
                                ((agc) P).i(0);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
