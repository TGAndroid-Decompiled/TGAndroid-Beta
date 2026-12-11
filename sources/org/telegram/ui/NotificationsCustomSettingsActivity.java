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
public class NotificationsCustomSettingsActivity extends org.telegram.ui.ActionBar.e implements nu7 {
    public final int[] E;
    public final int[] F;
    public final int[] G;
    public boolean H;
    public final ArrayList I;
    public final ArrayList J;
    public ye9 a;
    public int addExceptionRow;
    public g81 b;
    public l54 c;
    public zw7 d;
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
        this.E = new int[]{2131743187, 2131745016, 2131743186, 2131748450, 2131747479};
        this.F = new int[]{2131747839, 2131747476, 2131747477, 2131754251};
        this.G = new int[]{2131747541, 2131747537, 2131747537, 2131747539, 2131747540, 2131747539};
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
                cx7 cx7Var = (cx7) this.x.get(i2);
                this.y.put(Long.valueOf(cx7Var.d), cx7Var);
            }
        }
        ArrayList arrayList3 = this.w;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                cx7 cx7Var2 = (cx7) this.w.get(i3);
                this.y.put(Long.valueOf(cx7Var2.d), cx7Var2);
            }
        }
        if (z) {
            p0();
        }
    }

    public static boolean e0(int i, long j) {
        SharedPreferences sharedPreferences = li7.s1(i).Z3;
        if (sharedPreferences.contains("stories_" + j)) {
            return xz6.v("stories_", j, sharedPreferences, true);
        }
        if (sharedPreferences.contains("EnableAllStories")) {
            return sharedPreferences.getBoolean("EnableAllStories", true);
        }
        return k0(i, j);
    }

    public static boolean k0(int i, long j) {
        ArrayList arrayList = new ArrayList(rx6.d0(i).j1);
        Collections.sort(arrayList, Comparator$CC.comparingDouble(new tw7((byte) 1)));
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (fi3.n(((TLRPC.TL_topPeer) arrayList.get(i3)).peer) == j) {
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
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.f7));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.f = false;
        this.simpleActionBar.setBackButtonImage(2131231246);
        qta qtaVar = this.simpleActionBar;
        if (this.s == -1) {
            qtaVar.setTitle(jh6.M0(2131747570, "NotificationsExceptions"));
        } else {
            qtaVar.setTitle(jh6.M0(2131747582, "Notifications"));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 12));
        ArrayList arrayList = this.x;
        if (arrayList != null && !arrayList.isEmpty()) {
            xta a = this.simpleActionBar.D().a(0, 2131232512);
            a.N();
            a.E0 = new y20(this, (byte) 18);
            a.setSearchFieldHint(jh6.M0(2131745492, "Search"));
        }
        this.d = new zw7(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l54 l54Var = new l54(context, null);
        this.c = l54Var;
        l54Var.setTextSize(18);
        this.c.setText(jh6.M0(2131747873, "NoExceptions"));
        this.c.c();
        ye9 ye9Var = new ye9(context, null);
        this.a = ye9Var;
        ye9Var.y1();
        this.a.setEmptyView(this.c);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutManager(new pa6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, b1f.c(-1.0f, -1));
        frameLayout.addView(this.c, b1f.c(-1.0f, -1));
        ye9 ye9Var2 = this.a;
        g81 g81Var = new g81(this, context, (byte) 1);
        this.b = g81Var;
        ye9Var2.setAdapter(g81Var);
        this.a.setOnItemClickListener(new ms6(this, context));
        vw7 vw7Var = new vw7(this);
        vw7Var.c = (short) 150;
        vw7Var.e = (short) 350;
        vw7Var.f = (short) 0;
        vw7Var.g = (short) 0;
        vw7Var.d = (short) 0;
        vw7Var.C = false;
        vw7Var.i = new OvershootInterpolator(1.1f);
        vw7Var.o = r63.h;
        vw7Var.m = false;
        this.a.setItemAnimator(vw7Var);
        this.a.setOnScrollListener(new ao7(this, (byte) 2));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.h0) {
            g81 g81Var = this.b;
            if (g81Var != null) {
                g81Var.f();
            }
        } else if (i == ru7.U0) {
            p0();
        }
    }

    public final void f0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.f0():void");
    }

    public final void g0(cx7 cx7Var, View view) {
        String p = pw7.p(cx7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        edit.remove("stories_" + p).commit();
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            arrayList.remove(cx7Var);
        }
        ArrayList arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList2.remove(cx7Var);
        }
        if (k0(this.currentAccount, cx7Var.d)) {
            cx7Var.f = true;
            cx7Var.c = 0;
            this.w.add(cx7Var);
        }
        if (view instanceof ajc) {
            ajc ajcVar = (ajc) view;
            ajcVar.f(cx7Var, null, ajcVar.T);
        }
        getNotificationsController().c0(cx7Var.d, 0L, false);
        r0(true);
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ac2 ac2Var = new ac2(this, (byte) 5);
        arrayList.add(new jxb(this.a, 16, new Class[]{yk5.class, ftb.class, htb.class, avb.class, ajc.class, cw7.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        int i = jwb.M6;
        arrayList.add(new jxb(this.a, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i));
        int i2 = jwb.N6;
        arrayList.add(new jxb(this.a, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.a, 0, new Class[]{ajc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ac2Var, jwb.n6));
        arrayList.add(new jxb(this.a, 0, new Class[]{cw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.a, 0, new Class[]{cw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.a, 262144, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.u6));
        arrayList.add(new jxb(this.a, 262144, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.p7));
        arrayList.add(new jxb(this.a, 262144, new Class[]{btb.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.v6));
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
            if (htb.f[i3] == i) {
                return htb.e[i3];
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
        return jh6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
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
        return jh6.M0(iArr[Utilities.j(i, iArr.length - 1, 0)], null);
    }

    public final void l0(android.content.Context r27, android.view.View r28, int r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.NotificationsCustomSettingsActivity.l0(android.content.Context, android.view.View, int, float, float):void");
    }

    public final void m0(cx7 cx7Var, View view) {
        this.simpleActionBar.x(true);
        q0(cx7Var, view, true);
    }

    public final void n0(cx7 cx7Var, View view) {
        this.simpleActionBar.x(true);
        q0(cx7Var, view, false);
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
                    str = jh6.M0(2131744930, "SoundDefault");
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
            zf9 L = this.a.L(i);
            if (L != null) {
                this.b.t(L, i);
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
        getNotificationCenter().n(this, ru7.h0);
        getNotificationCenter().n(this, ru7.U0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        g81 g81Var = this.b;
        if (g81Var != null) {
            g81Var.f();
        }
        getNotificationCenter().b(this, ru7.h0);
        getNotificationCenter().b(this, ru7.U0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            s0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void p0() {
        ArrayList arrayList;
        if (this.s == 3) {
            rx6.d0(this.currentAccount).P0(true);
            arrayList = new ArrayList(rx6.d0(this.currentAccount).j1);
        } else {
            arrayList = null;
        }
        getMessagesStorage().a.b(new fk7(this, arrayList, (byte) 26));
    }

    public final void q0(cx7 cx7Var, View view, boolean z) {
        int i;
        String p = pw7.p(cx7Var.d, 0L, false);
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        boolean k0 = k0(this.currentAccount, cx7Var.d);
        if (z) {
            i = Integer.MAX_VALUE;
        } else {
            i = 0;
        }
        cx7Var.c = i;
        if (cx7Var.f) {
            cx7Var.f = false;
            edit.putBoolean(j10.i("stories_", p), !z).commit();
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                arrayList.remove(cx7Var);
            }
            ArrayList arrayList2 = this.x;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.x = arrayList2;
            }
            arrayList2.add(0, cx7Var);
        } else if (k0) {
            edit.putBoolean(j10.i("stories_", p), !z).commit();
        } else {
            Boolean bool = this.n;
            if (!z ? !(bool == null || !bool.booleanValue()) : !(bool != null && bool.booleanValue())) {
                g0(cx7Var, view);
                return;
            }
            edit.putBoolean(j10.i("stories_", p), !z).commit();
        }
        if (view instanceof ajc) {
            ajc ajcVar = (ajc) view;
            ajcVar.f(cx7Var, null, ajcVar.T);
        }
        getNotificationsController().c0(cx7Var.d, 0L, false);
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
            String M0 = jh6.M0(2131747502, null);
            ?? maVar = new ma(0, true);
            maVar.e = M0;
            arrayList4.add(maVar);
            if (i5 == 3) {
                this.newRow = arrayList4.size();
                arrayList4.add(xw7.b(101, jh6.M0(2131747497, null), notificationsSettings.getBoolean("EnableAllStories", false)));
                if (!notificationsSettings.getBoolean("EnableAllStories", false)) {
                    this.importantRow = arrayList4.size();
                    String M02 = jh6.M0(2131747499, null);
                    if (this.r && ((bool = this.n) == null || !bool.booleanValue())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList4.add(xw7.b(102, M02, z3));
                }
                arrayList4.add(xw7.d(-1, jh6.M0(2131744294, null)));
            } else if (i5 != 4 && i5 != 5) {
                if (i5 == 1) {
                    i3 = 2131747496;
                } else if (i5 == 0) {
                    i3 = 2131747500;
                } else {
                    i3 = 2131747501;
                }
                this.showRow = arrayList4.size();
                arrayList4.add(xw7.b(100, jh6.M0(i3, null), getNotificationsController().v(i5)));
                arrayList4.add(xw7.d(-1, null));
            } else {
                this.messagesRow = arrayList4.size();
                String M03 = jh6.M0(2131747498, null);
                if (!notificationsSettings.getBoolean("EnableReactionsMessages", true)) {
                    i = 2131747504;
                } else if (notificationsSettings.getBoolean("EnableReactionsMessagesContacts", false)) {
                    i = 2131747506;
                } else {
                    i = 2131747505;
                }
                String M04 = jh6.M0(i, null);
                boolean z4 = notificationsSettings.getBoolean("EnableReactionsMessages", true);
                ?? maVar2 = new ma(6, true);
                maVar2.c = 103;
                maVar2.d = 2131232226;
                maVar2.e = M03;
                maVar2.f = M04;
                maVar2.i = z4;
                arrayList4.add(maVar2);
                this.storiesRow = arrayList4.size();
                String M05 = jh6.M0(2131747495, null);
                if (!notificationsSettings.getBoolean("EnableReactionsStories", true)) {
                    i2 = 2131747504;
                } else if (notificationsSettings.getBoolean("EnableReactionsStoriesContacts", false)) {
                    i2 = 2131747506;
                } else {
                    i2 = 2131747505;
                }
                String M06 = jh6.M0(i2, null);
                boolean z5 = notificationsSettings.getBoolean("EnableReactionsStories", true);
                ?? maVar3 = new ma(6, true);
                maVar3.c = 104;
                maVar3.d = 2131232401;
                maVar3.e = M05;
                maVar3.f = M06;
                maVar3.i = z5;
                arrayList4.add(maVar3);
                arrayList4.add(xw7.d(-1, null));
            }
            String M07 = jh6.M0(2131745639, null);
            ?? maVar4 = new ma(0, true);
            maVar4.e = M07;
            arrayList4.add(maVar4);
            arrayList4.size();
            if (i5 == 3) {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(xw7.b(0, jh6.M0(2131747591, null), !notificationsSettings.getBoolean("EnableHideStoriesSenders", false)));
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
                arrayList4.add(xw7.b(0, jh6.M0(2131748264, null), z2));
            } else {
                this.showSenderRow = arrayList4.size();
                arrayList4.add(xw7.b(0, jh6.M0(2131747591, null), notificationsSettings.getBoolean("EnableReactionsPreview", true)));
            }
            this.soundRow = arrayList4.size();
            String M08 = jh6.M0(2131744933, "Sound");
            SharedPreferences notificationsSettings2 = getNotificationsSettings();
            String M09 = jh6.M0(2131744930, "SoundDefault");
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
                    string = jh6.M0(2131751638, "CustomSound");
                } else {
                    string = hx7.h0(c, gf4.C(c));
                }
            } else if (string.equals("NoSound")) {
                string = jh6.M0(2131747813, "NoSound");
            } else if (string.equals("Default")) {
                string = jh6.M0(2131744930, "SoundDefault");
            }
            arrayList4.add(xw7.c(3, M08, string));
            if (this.H) {
                this.lightColorRow = arrayList4.size();
                String M010 = jh6.M0(2131748716, "LedColor");
                int h0 = h0();
                ?? maVar5 = new ma(3, true);
                maVar5.e = M010;
                maVar5.h = h0;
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
                String M011 = jh6.M0(2131743188, "Vibrate");
                int[] iArr = this.E;
                arrayList4.add(xw7.c(1, M011, jh6.M0(iArr[Utilities.j(i4, iArr.length - 1, 0)], null)));
                if (i5 == 1 || i5 == 0) {
                    this.popupRow = arrayList4.size();
                    arrayList4.add(xw7.c(2, jh6.M0(2131746756, "PopupNotification"), i0()));
                }
                this.priorityRow = arrayList4.size();
                arrayList4.add(xw7.c(4, jh6.M0(2131747564, "NotificationsImportance"), j0()));
                String M012 = jh6.M0(2131747503, null);
                ?? maVar6 = new ma(8, true);
                maVar6.e = M012;
                maVar6.d = 0;
                arrayList4.add(maVar6);
            } else {
                String M013 = jh6.M0(2131747494, null);
                ?? maVar7 = new ma(8, true);
                maVar7.e = M013;
                maVar7.d = 1;
                arrayList4.add(maVar7);
            }
            arrayList4.size();
            arrayList4.add(xw7.d(-2, null));
        } else {
            arrayList = arrayList3;
        }
        if (i5 != 4 && i5 != 5) {
            if (i5 != -1) {
                this.addExceptionRow = arrayList4.size();
                String M014 = jh6.M0(2131747581, "NotificationsAddAnException");
                ?? maVar8 = new ma(7, true);
                maVar8.c = 6;
                maVar8.d = 2131232109;
                maVar8.e = M014;
                arrayList4.add(maVar8);
            }
            arrayList4.size();
            if (this.w != null && this.h) {
                for (int i6 = 0; i6 < this.w.size(); i6++) {
                    ?? maVar9 = new ma(2, true);
                    maVar9.g = (cx7) this.w.get(i6);
                    arrayList4.add(maVar9);
                }
            }
            if (this.x != null) {
                for (int i7 = 0; i7 < this.x.size(); i7++) {
                    ?? maVar10 = new ma(2, true);
                    maVar10.g = (cx7) this.x.get(i7);
                    arrayList4.add(maVar10);
                }
            }
            arrayList4.size();
            if (i5 != -1 || ((arrayList2 = this.x) != null && !arrayList2.isEmpty())) {
                arrayList4.add(xw7.d(-3, null));
            }
            ArrayList arrayList5 = this.x;
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                this.deleteExceptionsRow = arrayList4.size();
                String M015 = jh6.M0(2131747573, "NotificationsDeleteAllException");
                ?? maVar11 = new ma(7, true);
                maVar11.c = 7;
                maVar11.d = 0;
                maVar11.e = M015;
                arrayList4.add(maVar11);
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

    public final void s0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.a != null) {
                int x0 = jwb.x0(null, jwb.y6, false);
                int x02 = jwb.x0(null, jwb.Xl, false);
                for (int i = 0; i < 4; i++) {
                    if (i == 0) {
                        attachedScrapChildCount = this.a.getChildCount();
                    } else {
                        ye9 ye9Var = this.a;
                        if (i == 1) {
                            attachedScrapChildCount = ye9Var.getHiddenChildCount();
                        } else if (i == 2) {
                            attachedScrapChildCount = ye9Var.getCachedChildCount();
                        } else {
                            attachedScrapChildCount = ye9Var.getAttachedScrapChildCount();
                        }
                    }
                    for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                        if (i == 0) {
                            P = this.a.getChildAt(i2);
                        } else {
                            ye9 ye9Var2 = this.a;
                            if (i == 1) {
                                P = ye9Var2.X(i2);
                            } else if (i == 2) {
                                P = ye9Var2.Q(i2);
                            } else {
                                P = ye9Var2.P(i2);
                            }
                        }
                        if (P instanceof ajc) {
                            ajc ajcVar = (ajc) P;
                            ajcVar.b0 = true;
                            ajcVar.R = x0;
                            ajcVar.S = x02;
                            if (i != 0) {
                                ((ajc) P).i(0);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
