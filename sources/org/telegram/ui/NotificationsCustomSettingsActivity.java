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
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements nt7 {
    public final int[] E;
    public final int[] F;
    public final int[] G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public td9 a;
    public int addExceptionRow;
    public w71 b;
    public f54 c;
    public aw7 d;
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
        this.E = new int[]{2131743209, 2131745038, 2131743208, 2131748466, 2131747495};
        this.F = new int[]{2131747855, 2131747492, 2131747493, 2131754251};
        this.G = new int[]{2131747557, 2131747553, 2131747553, 2131747555, 2131747556, 2131747555};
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
                dw7 dw7Var = (dw7) this.x.get(i2);
                this.y.put(Long.valueOf(dw7Var.d), dw7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                dw7 dw7Var2 = (dw7) this.w.get(i3);
                this.y.put(Long.valueOf(dw7Var2.d), dw7Var2);
            }
        }
        if (z) {
            o0();
        }
    }

    public static boolean d0(int i, long j) {
        SharedPreferences sharedPreferences = kh7.s1(i).Z3;
        if (sharedPreferences.contains("stories_" + j)) {
            return wx6.w("stories_", j, sharedPreferences, true);
        }
        if (sharedPreferences.contains("EnableAllStories")) {
            return sharedPreferences.getBoolean("EnableAllStories", true);
        }
        return j0(i, j);
    }

    public static boolean j0(int i, long j) {
        ArrayList arrayList = new ArrayList(sw6.d0(i).j1);
        Collections.sort(arrayList, Comparator$CC.comparingDouble(new uv7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (uh3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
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
        hashSet.add(Integer.valueOf(lvb.I6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.f7));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.m6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(2131231246);
        nsa nsaVar = this.simpleActionBar;
        if (this.s == -1) {
            nsaVar.setTitle(ag6.M0(2131747586, "NotificationsExceptions"));
        } else {
            nsaVar.setTitle(ag6.M0(2131747598, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 12));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            usa a = this.simpleActionBar.D().a(0, 2131232510);
            a.N();
            a.E0 = new p20(this, (byte) 18);
            a.setSearchFieldHint(ag6.M0(2131745508, "Search"));
        }
        this.d = new aw7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        f54 f54Var = new f54(context, null);
        this.c = f54Var;
        f54Var.setTextSize(18);
        this.c.setText(ag6.M0(2131747889, "NoExceptions"));
        this.c.c();
        td9 td9Var = new td9(context, null);
        this.a = td9Var;
        td9Var.x1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new g96(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, j0f.c(-1.0f, -1));
        frameLayout.addView(this.c, j0f.c(-1.0f, -1));
        td9 td9Var2 = this.a;
        w71 w71Var = new w71(this, context, (byte) 1);
        this.b = w71Var;
        td9Var2.setAdapter(w71Var);
        this.a.setOnItemClickListener(new cr6(this, context));
        wv7 wv7Var = new wv7(this);
        wv7Var.c = (short) 150;
        wv7Var.e = (short) 350;
        wv7Var.f = (short) 0;
        wv7Var.g = (short) 0;
        wv7Var.d = (short) 0;
        wv7Var.C = false;
        wv7Var.i = new OvershootInterpolator(1.1f);
        wv7Var.o = j63.h;
        wv7Var.m = false;
        this.a.setItemAnimator(wv7Var);
        this.a.setOnScrollListener(new qr7(this, (byte) 1));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.h0) {
            w71 w71Var = this.b;
            if (w71Var != null) {
                w71Var.f();
            }
        } else if (i == rt7.U0) {
            o0();
        }
    }

    public final void e0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.e0():void");
    }

    public final void f0(dw7 dw7Var, View view) {
        String p = qv7.p(dw7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        edit.remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(dw7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(dw7Var);
        }
        if (j0(this.currentAccount, dw7Var.d)) {
            dw7Var.f = true;
            dw7Var.c = 0;
            this.w.add(dw7Var);
        }
        if (view instanceof kic) {
            kic kicVar = (kic) view;
            kicVar.f(dw7Var, null, kicVar.T);
        }
        getNotificationsController().c0(dw7Var.d, 0L, false);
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
            if (jsb.f[i3] == i) {
                return jsb.e[i3];
            }
        }
        return i;
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sb2 sb2Var = new sb2(this, (byte) 5);
        arrayList.add(new lwb(this.a, 16, new Class[]{pj5.class, hsb.class, jsb.class, bub.class, kic.class, cv7.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        int i = lvb.M6;
        arrayList.add(new lwb(this.a, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i));
        int i2 = lvb.N6;
        arrayList.add(new lwb(this.a, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.a, 0, new Class[]{kic.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, sb2Var, lvb.n6));
        arrayList.add(new lwb(this.a, 0, new Class[]{cv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.a, 0, new Class[]{cv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.a, 262144, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.u6));
        arrayList.add(new lwb(this.a, 262144, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.p7));
        arrayList.add(new lwb(this.a, 262144, new Class[]{dsb.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, lvb.v6));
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
        return ag6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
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
        return ag6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(android.content.Context r27, android.view.View r28, int r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.k0(android.content.Context, android.view.View, int, float, float):void");
    }

    public final void l0(dw7 dw7Var, View view) {
        this.simpleActionBar.w(true);
        p0(dw7Var, view, true);
    }

    public final void m0(dw7 dw7Var, View view) {
        this.simpleActionBar.w(true);
        p0(dw7Var, view, false);
    }

    public final void n0(java.util.ArrayList r29) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.n0(java.util.ArrayList):void");
    }

    public final void o0() {
        ArrayList arrayList;
        if (this.s == 3) {
            sw6.d0(this.currentAccount).P0(true);
            arrayList = new ArrayList(sw6.d0(this.currentAccount).j1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new mj7(this, arrayList, (byte) 24));
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        String str;
        Ringtone ringtone;
        if (i2 == -1) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            if (uri != null && (ringtone = RingtoneManager.getRingtone(getParentActivity(), uri)) != null) {
                if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = ag6.M0(2131744952, "SoundDefault");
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
            ue9 L = this.a.L(i);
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
        getNotificationCenter().n(this, rt7.h0);
        getNotificationCenter().n(this, rt7.U0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        w71 w71Var = this.b;
        if (w71Var != null) {
            w71Var.f();
        }
        getNotificationCenter().b(this, rt7.h0);
        getNotificationCenter().b(this, rt7.U0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            r0();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void p0(dw7 dw7Var, View view, boolean z) {
        int i;
        String p = qv7.p(dw7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean j0 = j0(this.currentAccount, dw7Var.d);
        if (z) {
            i = Integer.MAX_VALUE;
        } else {
            i = 0;
        }
        dw7Var.c = i;
        if (dw7Var.f) {
            dw7Var.f = false;
            edit.putBoolean(a10.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(dw7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, dw7Var);
        } else if (j0) {
            edit.putBoolean(a10.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? !(bool == null || !bool.booleanValue()) : !(bool != null && bool.booleanValue())) {
                f0(dw7Var, view);
                return;
            }
            edit.putBoolean(a10.i("stories_", p), !z).commit();
        }
        if (view instanceof kic) {
            kic kicVar = (kic) view;
            kicVar.f(dw7Var, null, kicVar.T);
        }
        getNotificationsController().c0(dw7Var.d, 0L, false);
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
            String M0 = ag6.M0(2131747518, null);
            ?? kaVar = new ka(0, true);
            kaVar.e = M0;
            arrayList4.add(kaVar);
            if (i5 == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(yv7.b(101, ag6.M0(2131747513, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    String M02 = ag6.M0(2131747515, null);
                    if (this.r && ((bool = this.n) == null || !bool.booleanValue())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList4.add(yv7.b(102, M02, z3));
                }
                arrayList4.add(yv7.d(-1, ag6.M0(2131744316, null)));
            } else if (i5 != 4 && i5 != 5) {
                if (i5 == 1) {
                    i3 = 2131747512;
                } else if (i5 == 0) {
                    i3 = 2131747516;
                } else {
                    i3 = 2131747517;
                }
                this.showRow = arrayList4.size();
                arrayList4.add(yv7.b(100, ag6.M0(i3, null), getNotificationsController().v(i5)));
                arrayList4.add(yv7.d(-1, null));
            } else {
                this.messagesRow = arrayList4.size();
                String M03 = ag6.M0(2131747514, null);
                if (!notificationsSettings.getBoolean("EnableReactionsMessages", true)) {
                    i = 2131747520;
                } else if (notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false)) {
                    i = 2131747522;
                } else {
                    i = 2131747521;
                }
                String M04 = ag6.M0(i, null);
                boolean z4 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                ?? kaVar2 = new ka(6, true);
                kaVar2.c = 103;
                kaVar2.d = 2131232224;
                kaVar2.e = M03;
                kaVar2.f = M04;
                kaVar2.i = z4;
                arrayList4.add(kaVar2);
                this.storiesRow = arrayList4.size();
                String M05 = ag6.M0(2131747511, null);
                if (!notificationsSettings.getBoolean("EnableReactionsStories", true)) {
                    i2 = 2131747520;
                } else if (notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false)) {
                    i2 = 2131747522;
                } else {
                    i2 = 2131747521;
                }
                String M06 = ag6.M0(i2, null);
                boolean z5 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                ?? kaVar3 = new ka(6, true);
                kaVar3.c = 104;
                kaVar3.d = 2131232399;
                kaVar3.e = M05;
                kaVar3.f = M06;
                kaVar3.i = z5;
                arrayList4.add(kaVar3);
                arrayList4.add(yv7.d(-1, null));
            }
            String M07 = ag6.M0(2131745655, null);
            ?? kaVar4 = new ka(0, true);
            kaVar4.e = M07;
            arrayList4.add(kaVar4);
            arrayList4.size();
            if (i5 == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(yv7.b(0, ag6.M0(2131747607, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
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
                arrayList4.add(yv7.b(0, ag6.M0(2131748280, null), z2));
            } else {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(yv7.b(0, ag6.M0(2131747607, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            }
            this.soundRow = arrayList4.size();
            String M08 = ag6.M0(2131744955, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M09 = ag6.M0(2131744952, "SoundDefault");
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
                    string = ag6.M0(2131751636, "CustomSound");
                } else {
                    string = iw7.g0(c, ze4.C(c));
                }
            } else if (string.equals("NoSound")) {
                string = ag6.M0(2131747829, "NoSound");
            } else if (string.equals("Default")) {
                string = ag6.M0(2131744952, "SoundDefault");
            }
            arrayList4.add(yv7.c(3, M08, string));
            if (this.H) {
                this.lightColorRow = arrayList4.size();
                String M010 = ag6.M0(2131748732, "LedColor");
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
                String M011 = ag6.M0(2131743210, "Vibrate");
                int[] iArr = this.E;
                arrayList4.add(yv7.c(1, M011, ag6.M0(iArr[Utilities.j(i4, iArr.length - 1, 0)], null)));
                if (i5 == 1 || i5 == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(yv7.c(2, ag6.M0(2131746772, "PopupNotification"), h0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(yv7.c(4, ag6.M0(2131747580, "NotificationsImportance"), i0()));
                String M012 = ag6.M0(2131747519, null);
                ?? kaVar6 = new ka(8, true);
                kaVar6.e = M012;
                kaVar6.d = 0;
                arrayList4.add(kaVar6);
            } else {
                String M013 = ag6.M0(2131747510, null);
                ?? kaVar7 = new ka(8, true);
                kaVar7.e = M013;
                kaVar7.d = 1;
                arrayList4.add(kaVar7);
            }
            arrayList4.size();
            arrayList4.add(yv7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i5 != 4 && i5 != 5) {
            if (i5 != -1) {
                this.addExceptionRow = arrayList4.size();
                String M014 = ag6.M0(2131747597, "NotificationsAddAnException");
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
                    kaVar9.g = (dw7) this.w.get(i6);
                    arrayList4.add(kaVar9);
                }
            }
            if (this.x != null) {
                for (int i7 = 0; i7 < this.x.size(); i7++) {
                    ?? kaVar10 = new ka(2, true);
                    kaVar10.g = (dw7) this.x.get(i7);
                    arrayList4.add(kaVar10);
                }
            }
            arrayList4.size();
            if (i5 != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(yv7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M015 = ag6.M0(2131747589, "NotificationsDeleteAllException");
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
                int w0 = lvb.w0(null, lvb.y6, false);
                int w02 = lvb.w0(null, lvb.Zl, false);
                for (int i = 0; i < 4; i++) {
                    if (i == 0) {
                        attachedScrapChildCount = this.a.getChildCount();
                    } else {
                        td9 td9Var = this.a;
                        if (i == 1) {
                            attachedScrapChildCount = td9Var.getHiddenChildCount();
                        } else if (i == 2) {
                            attachedScrapChildCount = td9Var.getCachedChildCount();
                        } else {
                            attachedScrapChildCount = td9Var.getAttachedScrapChildCount();
                        }
                    }
                    for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                        if (i == 0) {
                            P = this.a.getChildAt(i2);
                        } else {
                            td9 td9Var2 = this.a;
                            if (i == 1) {
                                P = td9Var2.X(i2);
                            } else if (i == 2) {
                                P = td9Var2.Q(i2);
                            } else {
                                P = td9Var2.P(i2);
                            }
                        }
                        if (P instanceof kic) {
                            kic kicVar = (kic) P;
                            kicVar.b0 = true;
                            kicVar.R = w0;
                            kicVar.S = w02;
                            if (i != 0) {
                                ((kic) P).i(0);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
