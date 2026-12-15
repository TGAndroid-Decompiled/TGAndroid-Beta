package org.telegram.ui;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.StickersActivity;
public class StickersActivity extends org.telegram.ui.ActionBar.e implements qv7 {
    public akc a;
    private int archivedRow;
    public wh2 b;
    public agc c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public lva h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final ydb y;

    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new ydb(this, (byte) 0);
        this.s = i;
        this.w = arrayList;
    }

    public static int c0(StickersActivity stickersActivity) {
        return stickersActivity.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.Di));
        hashSet.add(Integer.valueOf(gyb.Ei));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.C6));
        hashSet.add(Integer.valueOf(gyb.D6));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.t8));
        hashSet.add(Integer.valueOf(gyb.s8));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(ki6.M0(2131744417, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(ki6.M0(2131748397, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(ki6.M0(2131751155, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 17));
        kva A = this.simpleActionBar.A();
        A.b(2, 2131232373, null, null, bm.M(54.0f), null);
        A.b(0, 2131232061, null, null, bm.M(54.0f), null);
        this.h = A.b(1, 2131232118, null, null, bm.M(54.0f), null);
        if (b == 5 && (arrayList = this.w) != null) {
            this.d = arrayList;
        } else {
            this.d = new ArrayList(oj7.s1(this.currentAccount).w0(sy6.d0(this.currentAccount).t0(b)));
        }
        this.e = h0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        akc akcVar = new akc(this, new vmc(this) {
            public final StickersActivity b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b2 = r2;
                StickersActivity stickersActivity = this.b;
                switch (b2) {
                    case 0:
                        stickersActivity.g0((ArrayList) obj, (vjc) obj2);
                        return;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.t0((ArrayList) obj2);
                        return;
                }
            }
        }, new beb(this), new beb(this));
        this.a = akcVar;
        akcVar.y1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        this.a.L1(new vmc(this) {
            public final StickersActivity b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b2 = r2;
                StickersActivity stickersActivity = this.b;
                switch (b2) {
                    case 0:
                        stickersActivity.g0((ArrayList) obj, (vjc) obj2);
                        return;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.t0((ArrayList) obj2);
                        return;
                }
            }
        }, false);
        wh2 wh2Var = new wh2((byte) 6, this, false);
        this.b = wh2Var;
        wh2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, l3f.c(-1.0f, -1));
        return this.fragmentView;
    }

    public final CharSequence d0(String str) {
        int indexOf = str.indexOf("@stickers");
        if (indexOf != -1) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new pj(this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        return str;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.h3.O(true);
        } else if (i != uv7.B0 && i != uv7.C0) {
            if (i == uv7.b1 && ((Integer) objArr[0]).intValue() == b) {
                this.a.h3.O(true);
            }
        } else {
            this.a.h3.O(true);
        }
    }

    public final void e0() {
        HashSet hashSet = this.x;
        int size = hashSet.size();
        boolean M = this.simpleActionBar.M();
        int i = 0;
        if (size > 0) {
            if (hashSet.size() > 0) {
                ArrayList arrayList = this.d;
                int size2 = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        break;
                    }
                    Object obj = arrayList.get(i2);
                    i2++;
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    if (hashSet.contains(Long.valueOf(tL_messages_stickerSet.set.id))) {
                        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                        if (stickerSet.official && !stickerSet.emojis) {
                            i = 8;
                            break;
                        }
                    }
                }
                if (this.h.getVisibility() != i) {
                    this.h.setVisibility(i);
                }
            }
            this.simpleActionBar.Y(size, M);
            if (!M) {
                this.simpleActionBar.f0();
                this.a.G1(true);
                if (!joa.Q && this.s != 5) {
                    joa.Q = true;
                    SharedPreferences.Editor edit = oj7.e1().edit();
                    edit.putBoolean("stickersReorderingHintUsed", joa.Q);
                    edit.apply();
                    e41.g(this, new wj9(getParentActivity(), ki6.M0(2131744410, null)), 3250).j();
                }
            }
        } else if (M) {
            this.simpleActionBar.L();
            this.a.G1(false);
            q0();
        }
    }

    public final void f0() {
        this.x.clear();
        this.a.h3.O(true);
        e0();
    }

    public final void g0(java.util.ArrayList r19, defpackage.vjc r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.StickersActivity.g0(java.util.ArrayList, vjc):void");
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = gyb.X5;
        arrayList.add(new kzb(this.a, 16, new Class[]{qdb.class, ywb.class, evb.class}, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.a, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.G6));
        arrayList.add(new kzb(this.a, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.H6));
        arrayList.add(new kzb(this.a, 8192, new Class[]{qdb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.a, 16384, new Class[]{qdb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.e7));
        agc agcVar = this.c;
        if (agcVar != null) {
            arrayList.addAll(agcVar.P());
        }
        return arrayList;
    }

    public final ArrayList h0() {
        sy6 d0 = sy6.d0(this.currentAccount);
        ArrayList[] arrayListArr = d0.t0;
        if (this.s == 5) {
            ArrayList arrayList = new ArrayList(arrayListArr[1]);
            int i = 0;
            while (i < arrayList.size()) {
                if (arrayList.get(i) == null || d0.D0(((TLRPC.StickerSetCovered) arrayList.get(i)).set.id, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
            return arrayList;
        }
        return arrayListArr[0];
    }

    public final String i0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        String str;
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(oj7.s1(this.currentAccount).P2);
        sb.append("/");
        if (tL_messages_stickerSet.set.emojis) {
            str = "addemoji";
        } else {
            str = "addstickers";
        }
        return String.format(locale, o40.l(sb, str, "/%s"), tL_messages_stickerSet.set.short_name);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        sy6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    public final void k0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i;
        sy6 d0 = sy6.d0(this.currentAccount);
        Activity parentActivity = getParentActivity();
        if (!tL_messages_stickerSet.set.archived) {
            i = 1;
        } else {
            i = 2;
        }
        d0.i2(parentActivity, tL_messages_stickerSet, i, this, true, true);
    }

    public final void l0(int i, ArrayList arrayList) {
        int i2;
        final byte b;
        ArrayList[] arrayListArr;
        boolean z;
        int i3;
        boolean z2;
        f0();
        final sy6 d0 = sy6.d0(this.currentAccount);
        boolean z3 = true;
        if (i == 1) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        long[] jArr = d0.Y;
        ArrayList[] arrayListArr2 = d0.H;
        int size = arrayList.size();
        ArrayList<TLRPC.InputStickerSet> arrayList2 = new ArrayList<>(size);
        int i4 = 0;
        while (true) {
            b = this.s;
            if (i4 >= size) {
                break;
            }
            TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) arrayList.get(i4);
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
            tL_inputStickerSetID.id = stickerSet.id;
            arrayList2.add(tL_inputStickerSetID);
            if (i2 != 0) {
                if (i2 == z3) {
                    z2 = z3;
                } else {
                    z2 = false;
                }
                stickerSet.archived = z2;
            }
            int size2 = arrayListArr2[b].size();
            int i5 = 0;
            while (true) {
                if (i5 < size2) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayListArr2[b].get(i5);
                    z = z3;
                    i3 = i2;
                    byte b2 = b;
                    arrayListArr = arrayListArr2;
                    if (tL_messages_stickerSet.set.id == tL_inputStickerSetID.id) {
                        arrayListArr[b2].remove(i5);
                        d0.J.l(tL_messages_stickerSet.set.id);
                        d0.K.l(tL_messages_stickerSet.set.id);
                        d0.O.remove(tL_messages_stickerSet.set.short_name);
                        break;
                    }
                    i5++;
                    i2 = i3;
                    arrayListArr2 = arrayListArr;
                    z3 = z;
                    b = b2;
                } else {
                    arrayListArr = arrayListArr2;
                    z = z3;
                    i3 = i2;
                    break;
                }
            }
            i4++;
            i2 = i3;
            arrayListArr2 = arrayListArr;
            z3 = z;
        }
        ArrayList[] arrayListArr3 = arrayListArr2;
        boolean z4 = z3;
        final int i6 = i2;
        long s = sy6.s(arrayListArr3[b]);
        jArr[b] = s;
        d0.N1(b, d0.Z[b], s, arrayListArr3[b]);
        uv7 notificationCenter = d0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z4 ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(uv7.z0, objArr);
        TLRPC.TL_messages_toggleStickerSets tL_messages_toggleStickerSets = new TLRPC.TL_messages_toggleStickerSets();
        tL_messages_toggleStickerSets.stickersets = arrayList2;
        if (i6 != 0) {
            if (i6 == z4) {
                tL_messages_toggleStickerSets.archive = z4;
            }
        } else {
            tL_messages_toggleStickerSets.uninstall = z4;
        }
        d0.getConnectionsManager().sendRequest(tL_messages_toggleStickerSets, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final sy6 sy6Var = sy6.this;
                boolean z5 = i6;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i7 = z5 ? 1 : 0;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        sy6 sy6Var2 = sy6.this;
                        boolean z6 = i7;
                        byte b4 = b3;
                        if (z6) {
                            TLObject tLObject2 = tLObject;
                            if (tLObject2 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                sy6Var2.D1(stickersActivity, true, b4, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject2);
                            }
                            sy6Var2.d1(b4, false, false, true, null);
                            return;
                        }
                        sy6Var2.c1(b4, false, true);
                    }
                });
            }
        });
    }

    public final void m0(kic kicVar, View view) {
        boolean z;
        boolean z2;
        Object obj = kicVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (this.x.isEmpty()) {
                ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
                if (arrayList != null && !arrayList.isEmpty()) {
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null && stickerSet.emojis) {
                        ArrayList arrayList2 = new ArrayList();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        arrayList2.add(tL_inputStickerSetID);
                        showDialog(new m14(this, getParentActivity(), getResourceProvider(), arrayList2));
                        return;
                    }
                    showDialog(new seb(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                    return;
                }
                return;
            }
            s0((qdb) view);
            return;
        }
        boolean z3 = obj instanceof TLRPC.StickerSetCovered;
        byte b = this.s;
        boolean z4 = true;
        if (z3) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
            TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj).set;
            tL_inputStickerSetID2.id = stickerSet3.id;
            tL_inputStickerSetID2.access_hash = stickerSet3.access_hash;
            if (b == 5) {
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add(tL_inputStickerSetID2);
                showDialog(new m14(this, getParentActivity(), getResourceProvider(), arrayList3));
                return;
            }
            showDialog(new seb(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
            return;
        }
        switch (kicVar.d) {
            case 1:
            case 8:
                if (b == 5) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList h0 = h0();
                    if (h0 != null) {
                        for (int i = 0; i < h0.size(); i++) {
                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) h0.get(i);
                            if (stickerSetCovered != null && stickerSetCovered.set != null) {
                                TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                                tL_inputStickerSetID3.id = stickerSet4.id;
                                tL_inputStickerSetID3.access_hash = stickerSet4.access_hash;
                                arrayList4.add(tL_inputStickerSetID3);
                            }
                        }
                    }
                    sy6.d0(this.currentAccount).f1(true, true);
                    showDialog(new m14(this, getParentActivity(), getResourceProvider(), arrayList4));
                    return;
                }
                agc agcVar = new agc(getParentActivity(), this, new ogc(getParentActivity(), new ceb(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                this.c = agcVar;
                agcVar.show();
                return;
            case 2:
                presentFragment(new gt(b));
                return;
            case 3:
                presentFragment(new StickersActivity(5, null));
                return;
            case 4:
                presentFragment(new rd9());
                return;
            case 5:
                v06 K = v06.K(this, view);
                if (joa.D == 0) {
                    z = true;
                } else {
                    z = false;
                }
                K.h(new gd(view, (byte) 7), ki6.M0(2131743957, null), z);
                if (joa.D == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.h(new gd(view, (byte) 8), ki6.M0(2131743956, null), z2);
                if (joa.D != 2) {
                    z4 = false;
                }
                K.h(new gd(view, (byte) 9), ki6.M0(2131743955, null), z4);
                K.c0();
                return;
            case 6:
                joa.P0 = !joa.P0;
                SharedPreferences.Editor edit = oj7.e1().edit();
                edit.putBoolean("allowBigEmoji", joa.P0);
                edit.apply();
                ((evb) view).setChecked(joa.P0);
                return;
            case 7:
                joa.N();
                ((evb) view).setChecked(joa.W);
                return;
            case 9:
                joa.E = !joa.E;
                SharedPreferences.Editor edit2 = oj7.e1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", joa.E);
                edit2.apply();
                ((evb) view).setChecked(joa.E);
                return;
            default:
                return;
        }
    }

    public final void n0(View view) {
        bc4 bc4Var = (bc4) view.getParent();
        TLRPC.StickerSetCovered stickerSet = bc4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        bc4Var.f.a(true, true);
        boolean z = bc4Var.w;
        int i = this.currentAccount;
        if (z) {
            sy6.d0(i).i2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            sy6.d0(i).i2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    public final void o0(View view) {
        qdb qdbVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        TLRPC.StickerSetCovered stickerSetCovered;
        TLRPC.StickerSetCovered stickerSetCovered2;
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if ((viewGroup.getParent() instanceof qdb) && (stickersSet = (qdbVar = (qdb) viewGroup.getParent()).getStickersSet()) != null && stickersSet.set != null) {
                int i = 0;
                if (qdbVar.E == view) {
                    ArrayList arrayList = getMediaDataController().t0[1];
                    while (true) {
                        if (i < arrayList.size()) {
                            if (stickersSet.set.id == ((TLRPC.StickerSetCovered) arrayList.get(i)).set.id) {
                                stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
                                break;
                            }
                            i++;
                        } else {
                            stickerSetCovered = null;
                            break;
                        }
                    }
                    if (stickerSetCovered != null) {
                        Long valueOf = Long.valueOf(stickerSetCovered.set.id);
                        ArrayList arrayList2 = this.f;
                        if (!arrayList2.contains(valueOf)) {
                            arrayList2.add(Long.valueOf(stickerSetCovered.set.id));
                        } else {
                            return;
                        }
                    }
                    sy6 d0 = sy6.d0(this.currentAccount);
                    Activity parentActivity = getParentActivity();
                    if (stickerSetCovered == null) {
                        stickerSetCovered2 = stickersSet;
                    } else {
                        stickerSetCovered2 = stickerSetCovered;
                    }
                    d0.i2(parentActivity, stickerSetCovered2, 2, this, false, false);
                } else if (qdbVar.F == view) {
                    sy6.d0(this.currentAccount).i2(getParentActivity(), stickersSet, 0, this, false, true);
                } else if (qdbVar.G == view) {
                    showDialog(new ut8((org.telegram.ui.ActionBar.e) this, 11, false));
                }
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.x.isEmpty()) {
            if (z) {
                f0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        sy6 d0 = sy6.d0(this.currentAccount);
        byte b = this.s;
        d0.D(b);
        if (b == 0) {
            sy6.d0(this.currentAccount).z();
            sy6.d0(this.currentAccount).D(1);
            sy6.d0(this.currentAccount).D(5);
        } else if (b == 6) {
            sy6.d0(this.currentAccount).y();
            uv7.f(this.currentAccount).b(this, uv7.C0);
        }
        uv7.f(this.currentAccount).b(this, uv7.z0);
        uv7.f(this.currentAccount).b(this, uv7.b1);
        uv7.f(this.currentAccount).b(this, uv7.B0);
        uv7.f(this.currentAccount).b(this, uv7.k5);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            uv7.f(this.currentAccount).n(this, uv7.C0);
        }
        uv7.f(this.currentAccount).n(this, uv7.z0);
        uv7.f(this.currentAccount).n(this, uv7.b1);
        uv7.f(this.currentAccount).n(this, uv7.B0);
        uv7.f(this.currentAccount).n(this, uv7.k5);
    }

    @Override
    public final void onResume() {
        super.onResume();
        akc akcVar = this.a;
        if (akcVar != null) {
            akcVar.h3.O(true);
        }
    }

    public final void p0(int i) {
        StickersActivity stickersActivity;
        int i2;
        String M0;
        TextView textView;
        int i3 = 0;
        if (i == 2) {
            StringBuilder sb = new StringBuilder();
            int size = this.d.size();
            for (int i4 = 0; i4 < size; i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d.get(i4);
                if (this.x.contains(Long.valueOf(tL_messages_stickerSet.set.id))) {
                    if (sb.length() != 0) {
                        sb.append("\n");
                    }
                    sb.append(i0(tL_messages_stickerSet));
                }
            }
            String sb2 = sb.toString();
            wna B0 = wna.B0(this.fragmentView.getContext(), null, sb2, false, sb2);
            B0.j2 = new nx8(this, (byte) 20);
            B0.show();
        } else if (i == 0 || i == 1) {
            ArrayList arrayList = new ArrayList(this.x.size());
            int size2 = this.d.size();
            for (int i5 = 0; i5 < size2; i5++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.d.get(i5);
                if (this.x.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(tL_messages_stickerSet2.set);
                }
            }
            int size3 = arrayList.size();
            if (size3 != 0) {
                if (size3 != 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    if (i == 1) {
                        alertDialog$Builder.a.S = ki6.a0(null, null, 2131751453, ki6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = ki6.a0(null, null, 2131751452, Integer.valueOf(size3));
                        M0 = ki6.M0(2131751557, null);
                    } else {
                        alertDialog$Builder.a.S = ki6.a0(null, null, 2131754127, ki6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = ki6.a0(null, null, 2131754126, Integer.valueOf(size3));
                        M0 = ki6.M0(2131754157, null);
                    }
                    alertDialog$Builder.j(M0, new wf(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                    de deVar = alertDialog$Builder.a;
                    showDialog(deVar);
                    if (i == 1 && (textView = (TextView) deVar.d(-1)) != null) {
                        izb.X(textView, gyb.k7, null);
                        return;
                    }
                    return;
                }
                int size4 = this.d.size();
                while (true) {
                    if (i3 < size4) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) this.d.get(i3);
                        if (this.x.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                            if (i == 0) {
                                sy6 d0 = sy6.d0(this.currentAccount);
                                Activity parentActivity = getParentActivity();
                                if (!tL_messages_stickerSet3.set.archived) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                                stickersActivity = this;
                                d0.i2(parentActivity, tL_messages_stickerSet3, i2, stickersActivity, true, true);
                            } else {
                                stickersActivity = this;
                                if (i == 1) {
                                    sy6.d0(stickersActivity.currentAccount).i2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                                } else if (i == 2) {
                                    try {
                                        Intent intent = new Intent("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", stickersActivity.i0(tL_messages_stickerSet3));
                                        stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744406, null)), 500);
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                    }
                                } else if (i == 3) {
                                    try {
                                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.i0(tL_messages_stickerSet3)));
                                        m41.j(stickersActivity).j();
                                    } catch (Exception e2) {
                                        cg4.g(e2, true);
                                    }
                                } else if (i == 4) {
                                    HashSet hashSet = stickersActivity.x;
                                    boolean contains = hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id));
                                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet3.set;
                                    if (contains) {
                                        hashSet.remove(Long.valueOf(stickerSet.id));
                                    } else {
                                        hashSet.add(Long.valueOf(stickerSet.id));
                                    }
                                    stickersActivity.a.h3.O(true);
                                    stickersActivity.e0();
                                }
                            }
                        } else {
                            i3++;
                        }
                    } else {
                        stickersActivity = this;
                        break;
                    }
                }
                stickersActivity.f0();
            }
        }
    }

    public final void q0() {
        boolean z;
        boolean z2;
        if (this.r) {
            this.r = false;
            sy6 d0 = sy6.d0(this.currentAccount);
            long[] jArr = d0.Y;
            ArrayList[] arrayListArr = d0.H;
            byte b = this.s;
            jArr[b] = sy6.s(arrayListArr[b]);
            this.n++;
            TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
            if (b == 1) {
                z = true;
            } else {
                z = false;
            }
            tL_messages_reorderStickerSets.masks = z;
            if (b == 5) {
                z2 = true;
            } else {
                z2 = false;
            }
            tL_messages_reorderStickerSets.emojis = z2;
            int i = 0;
            while (i < this.d.size()) {
                i = gaf.c(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, tL_messages_reorderStickerSets.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reorderStickerSets, new xv9(this, (byte) 7));
            uv7.f(this.currentAccount).k(uv7.z0, Integer.valueOf(b), Boolean.TRUE);
            if (joa.W) {
                joa.N();
                m41.b0(this).I(2131624018, ki6.M0(2131751296, null), ki6.M0(2131751295, null)).j();
                this.a.h3.O(true);
            }
        }
    }

    public final void r0(View view) {
        if (view instanceof ywb) {
            ywb ywbVar = (ywb) view;
            String S = sy6.d0(this.currentAccount).S();
            if (S != null) {
                if (S.startsWith("animated_")) {
                    try {
                        qm m = qm.m(this.currentAccount, Long.parseLong(S.substring(9)), null, 2);
                        m.b(ywbVar.getValueBackupImageView());
                        ywbVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(this.currentAccount).r.get(S);
                if (tL_availableReaction != null) {
                    ywbVar.getValueBackupImageView().getImageReceiver().d0(vt5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", ls3.d(tL_availableReaction.static_icon.thumbs, gyb.U6, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void s0(qdb qdbVar) {
        TLRPC.TL_messages_stickerSet stickersSet = qdbVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            qdbVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            qdbVar.b(true, true);
        }
        this.a.h3.O(true);
        e0();
    }

    public final void t0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Object obj2 = ((kic) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(sy6.d0(this.currentAccount).t0(this.s), new s01(this, (byte) 9));
        ydb ydbVar = this.y;
        bm.r(ydbVar);
        bm.g3(ydbVar, 1000L);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
