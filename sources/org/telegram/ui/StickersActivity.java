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
public class StickersActivity extends org.telegram.ui.ActionBar.e implements r18 {
    public qsc a;
    private int archivedRow;
    public zi2 b;
    public qoc c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public g3b h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final qlb y;

    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new qlb(this, (byte) 0);
        this.s = i;
        this.w = arrayList;
    }

    public static int i0(StickersActivity stickersActivity) {
        return stickersActivity.currentAccount;
    }

    public final void A0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Object obj2 = ((zqc) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(l47.d0(this.currentAccount).t0(this.s), new i11(this, (byte) 9));
        qlb qlbVar = this.y;
        cm.r(qlbVar);
        cm.g3(qlbVar, 1000L);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.Di));
        hashSet.add(Integer.valueOf(j6c.Ei));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.t8));
        hashSet.add(Integer.valueOf(j6c.s8));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new af0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(on6.M0(2131744381, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(on6.M0(2131748361, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(on6.M0(2131751155, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 18));
        f3b z = this.simpleActionBar.z();
        z.b(2, 2131232377, null, null, cm.M(54.0f), null);
        z.b(0, 2131232065, null, null, cm.M(54.0f), null);
        this.h = z.b(1, 2131232122, null, null, cm.M(54.0f), null);
        if (b == 5 && (arrayList = this.w) != null) {
            this.d = arrayList;
        } else {
            this.d = new ArrayList(ep7.s1(this.currentAccount).w0(l47.d0(this.currentAccount).t0(b)));
        }
        this.e = n0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        qsc qscVar = new qsc(this, new rvc(this) {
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
                        stickersActivity.m0((ArrayList) obj, (ksc) obj2);
                        return;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        return;
                }
            }
        }, new tlb(this), new tlb(this));
        this.a = qscVar;
        qscVar.y1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        this.a.L1(new rvc(this) {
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
                        stickersActivity.m0((ArrayList) obj, (ksc) obj2);
                        return;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        return;
                }
            }
        }, false);
        zi2 zi2Var = new zi2((byte) 6, this, false);
        this.b = zi2Var;
        zi2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, zdf.c(-1.0f, -1));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.k3.O(true);
        } else if (i != v18.B0 && i != v18.C0) {
            if (i == v18.b1 && ((Integer) objArr[0]).intValue() == b) {
                this.a.k3.O(true);
            }
        } else {
            this.a.k3.O(true);
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = j6c.X5;
        arrayList.add(new o7c(this.a, 16, new Class[]{ilb.class, z4c.class, f3c.class}, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.a, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.G6));
        arrayList.add(new o7c(this.a, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.H6));
        arrayList.add(new o7c(this.a, 8192, new Class[]{ilb.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.a, 16384, new Class[]{ilb.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.e7));
        qoc qocVar = this.c;
        if (qocVar != null) {
            arrayList.addAll(qocVar.N());
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final CharSequence j0(String str) {
        int indexOf = str.indexOf("@stickers");
        if (indexOf != -1) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new qj(this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        return str;
    }

    public final void k0() {
        HashSet hashSet = this.x;
        int size = hashSet.size();
        boolean K = this.simpleActionBar.K();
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
            this.simpleActionBar.X(size, K);
            if (!K) {
                this.simpleActionBar.e0();
                this.a.G1(true);
                if (!hwa.Q && this.s != 5) {
                    hwa.Q = true;
                    SharedPreferences.Editor edit = ep7.e1().edit();
                    edit.putBoolean("stickersReorderingHintUsed", hwa.Q);
                    edit.apply();
                    w41.g(this, new tq9(getParentActivity(), on6.M0(2131744374, null)), 3250).j();
                }
            }
        } else if (K) {
            this.simpleActionBar.J();
            this.a.G1(false);
            w0();
        }
    }

    public final void l0() {
        this.x.clear();
        this.a.k3.O(true);
        k0();
    }

    public final void m0(java.util.ArrayList r19, defpackage.ksc r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.StickersActivity.m0(java.util.ArrayList, ksc):void");
    }

    public final ArrayList n0() {
        l47 d0 = l47.d0(this.currentAccount);
        ArrayList[] arrayListArr = d0.w0;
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

    public final String o0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        String str;
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(ep7.s1(this.currentAccount).S2);
        sb.append("/");
        if (tL_messages_stickerSet.set.emojis) {
            str = "addemoji";
        } else {
            str = "addstickers";
        }
        return String.format(locale, y40.k(sb, str, "/%s"), tL_messages_stickerSet.set.short_name);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.x.isEmpty()) {
            if (z) {
                l0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        l47 d0 = l47.d0(this.currentAccount);
        byte b = this.s;
        d0.D(b);
        if (b == 0) {
            l47.d0(this.currentAccount).z();
            l47.d0(this.currentAccount).D(1);
            l47.d0(this.currentAccount).D(5);
        } else if (b == 6) {
            l47.d0(this.currentAccount).y();
            v18.f(this.currentAccount).b(this, v18.C0);
        }
        v18.f(this.currentAccount).b(this, v18.z0);
        v18.f(this.currentAccount).b(this, v18.b1);
        v18.f(this.currentAccount).b(this, v18.B0);
        v18.f(this.currentAccount).b(this, v18.k5);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            v18.f(this.currentAccount).n(this, v18.C0);
        }
        v18.f(this.currentAccount).n(this, v18.z0);
        v18.f(this.currentAccount).n(this, v18.b1);
        v18.f(this.currentAccount).n(this, v18.B0);
        v18.f(this.currentAccount).n(this, v18.k5);
    }

    @Override
    public final void onResume() {
        super.onResume();
        qsc qscVar = this.a;
        if (qscVar != null) {
            qscVar.k3.O(true);
        }
    }

    public final void p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        l47.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    public final void q0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i;
        l47 d0 = l47.d0(this.currentAccount);
        Activity parentActivity = getParentActivity();
        if (!tL_messages_stickerSet.set.archived) {
            i = 1;
        } else {
            i = 2;
        }
        d0.i2(parentActivity, tL_messages_stickerSet, i, this, true, true);
    }

    public final void r0(int i, ArrayList arrayList) {
        int i2;
        final byte b;
        ArrayList[] arrayListArr;
        boolean z;
        int i3;
        boolean z2;
        l0();
        final l47 d0 = l47.d0(this.currentAccount);
        boolean z3 = true;
        if (i == 1) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        long[] jArr = d0.b0;
        ArrayList[] arrayListArr2 = d0.K;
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
                        d0.M.l(tL_messages_stickerSet.set.id);
                        d0.N.l(tL_messages_stickerSet.set.id);
                        d0.R.remove(tL_messages_stickerSet.set.short_name);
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
        long s = l47.s(arrayListArr3[b]);
        jArr[b] = s;
        d0.N1(b, d0.c0[b], s, arrayListArr3[b]);
        v18 notificationCenter = d0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z4 ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(v18.z0, objArr);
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
                final l47 l47Var = l47.this;
                boolean z5 = i6;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i7 = z5 ? 1 : 0;
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        l47 l47Var2 = l47.this;
                        boolean z6 = i7;
                        byte b4 = b3;
                        if (z6) {
                            TLObject tLObject2 = tLObject;
                            if (tLObject2 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                l47Var2.D1(stickersActivity, true, b4, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject2);
                            }
                            l47Var2.d1(b4, false, false, true, null);
                            return;
                        }
                        l47Var2.c1(b4, false, true);
                    }
                });
            }
        });
    }

    public final void s0(zqc zqcVar, View view) {
        boolean z;
        boolean z2;
        Object obj = zqcVar.H;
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
                        showDialog(new h44(this, getParentActivity(), getResourceProvider(), arrayList2));
                        return;
                    }
                    showDialog(new lmb(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                    return;
                }
                return;
            }
            y0((ilb) view);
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
                showDialog(new h44(this, getParentActivity(), getResourceProvider(), arrayList3));
                return;
            }
            showDialog(new lmb(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
            return;
        }
        switch (zqcVar.d) {
            case 1:
            case 8:
                if (b == 5) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList n0 = n0();
                    if (n0 != null) {
                        for (int i = 0; i < n0.size(); i++) {
                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) n0.get(i);
                            if (stickerSetCovered != null && stickerSetCovered.set != null) {
                                TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                                tL_inputStickerSetID3.id = stickerSet4.id;
                                tL_inputStickerSetID3.access_hash = stickerSet4.access_hash;
                                arrayList4.add(tL_inputStickerSetID3);
                            }
                        }
                    }
                    l47.d0(this.currentAccount).f1(true, true);
                    showDialog(new h44(this, getParentActivity(), getResourceProvider(), arrayList4));
                    return;
                }
                qoc qocVar = new qoc(getParentActivity(), this, new epc(getParentActivity(), new ulb(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                this.c = qocVar;
                qocVar.show();
                return;
            case 2:
                presentFragment(new ht(b));
                return;
            case 3:
                presentFragment(new StickersActivity(5, null));
                return;
            case 4:
                presentFragment(new mk9());
                return;
            case 5:
                y56 K = y56.K(this, view);
                if (hwa.D == 0) {
                    z = true;
                } else {
                    z = false;
                }
                K.h(new gd(view, (byte) 7), on6.M0(2131743921, null), z);
                if (hwa.D == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.h(new gd(view, (byte) 8), on6.M0(2131743920, null), z2);
                if (hwa.D != 2) {
                    z4 = false;
                }
                K.h(new gd(view, (byte) 9), on6.M0(2131743919, null), z4);
                K.c0();
                return;
            case 6:
                hwa.P0 = !hwa.P0;
                SharedPreferences.Editor edit = ep7.e1().edit();
                edit.putBoolean("allowBigEmoji", hwa.P0);
                edit.apply();
                ((f3c) view).setChecked(hwa.P0);
                return;
            case 7:
                hwa.N();
                ((f3c) view).setChecked(hwa.W);
                return;
            case 9:
                hwa.E = !hwa.E;
                SharedPreferences.Editor edit2 = ep7.e1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", hwa.E);
                edit2.apply();
                ((f3c) view).setChecked(hwa.E);
                return;
            default:
                return;
        }
    }

    public final void t0(View view) {
        of4 of4Var = (of4) view.getParent();
        TLRPC.StickerSetCovered stickerSet = of4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        of4Var.f.a(true, true);
        boolean z = of4Var.w;
        int i = this.currentAccount;
        if (z) {
            l47.d0(i).i2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            l47.d0(i).i2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    public final void u0(View view) {
        ilb ilbVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        TLRPC.StickerSetCovered stickerSetCovered;
        TLRPC.StickerSetCovered stickerSetCovered2;
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if ((viewGroup.getParent() instanceof ilb) && (stickersSet = (ilbVar = (ilb) viewGroup.getParent()).getStickersSet()) != null && stickersSet.set != null) {
                int i = 0;
                if (ilbVar.H == view) {
                    ArrayList arrayList = getMediaDataController().w0[1];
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
                    l47 d0 = l47.d0(this.currentAccount);
                    Activity parentActivity = getParentActivity();
                    if (stickerSetCovered == null) {
                        stickerSetCovered2 = stickersSet;
                    } else {
                        stickerSetCovered2 = stickerSetCovered;
                    }
                    d0.i2(parentActivity, stickerSetCovered2, 2, this, false, false);
                } else if (ilbVar.I == view) {
                    l47.d0(this.currentAccount).i2(getParentActivity(), stickersSet, 0, this, false, true);
                } else if (ilbVar.J == view) {
                    showDialog(new m09((org.telegram.ui.ActionBar.e) this, 11, false));
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i) {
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
                    sb.append(o0(tL_messages_stickerSet));
                }
            }
            String sb2 = sb.toString();
            tva B0 = tva.B0(this.fragmentView.getContext(), null, sb2, false, sb2);
            B0.m2 = new kf8(this, (byte) 28);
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
                        alertDialog$Builder.a.V = on6.a0(null, null, 2131751453, on6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = on6.a0(null, null, 2131751452, Integer.valueOf(size3));
                        M0 = on6.M0(2131751557, null);
                    } else {
                        alertDialog$Builder.a.V = on6.a0(null, null, 2131754127, on6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = on6.a0(null, null, 2131754126, Integer.valueOf(size3));
                        M0 = on6.M0(2131754157, null);
                    }
                    alertDialog$Builder.j(M0, new xf(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    ee eeVar = alertDialog$Builder.a;
                    showDialog(eeVar);
                    if (i == 1 && (textView = (TextView) eeVar.d(-1)) != null) {
                        m7c.X(textView, j6c.k7, null);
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
                                l47 d0 = l47.d0(this.currentAccount);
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
                                    l47.d0(stickersActivity.currentAccount).i2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                                } else if (i == 2) {
                                    try {
                                        Intent intent = new Intent("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", stickersActivity.o0(tL_messages_stickerSet3));
                                        stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131744370, null)), 500);
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                    }
                                } else if (i == 3) {
                                    try {
                                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.o0(tL_messages_stickerSet3)));
                                        d51.j(stickersActivity).j();
                                    } catch (Exception e2) {
                                        pj4.g(e2, true);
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
                                    stickersActivity.a.k3.O(true);
                                    stickersActivity.k0();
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
                stickersActivity.l0();
            }
        }
    }

    public final void w0() {
        boolean z;
        boolean z2;
        if (this.r) {
            this.r = false;
            l47 d0 = l47.d0(this.currentAccount);
            long[] jArr = d0.b0;
            ArrayList[] arrayListArr = d0.K;
            byte b = this.s;
            jArr[b] = l47.s(arrayListArr[b]);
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
                i = mke.f(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, tL_messages_reorderStickerSets.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reorderStickerSets, new u2a(this, (byte) 7));
            v18.f(this.currentAccount).k(v18.z0, Integer.valueOf(b), Boolean.TRUE);
            if (hwa.W) {
                hwa.N();
                d51.b0(this).I(2131624018, on6.M0(2131751296, null), on6.M0(2131751295, null)).j();
                this.a.k3.O(true);
            }
        }
    }

    public final void x0(View view) {
        if (view instanceof z4c) {
            z4c z4cVar = (z4c) view;
            String S = l47.d0(this.currentAccount).S();
            if (S != null) {
                if (S.startsWith("animated_")) {
                    try {
                        rm m = rm.m(this.currentAccount, Long.parseLong(S.substring(9)), null, 2);
                        m.b(z4cVar.getValueBackupImageView());
                        z4cVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(this.currentAccount).r.get(S);
                if (tL_availableReaction != null) {
                    z4cVar.getValueBackupImageView().getImageReceiver().c0(qy5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", av3.d(tL_availableReaction.static_icon.thumbs, j6c.U6, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void y0(ilb ilbVar) {
        TLRPC.TL_messages_stickerSet stickersSet = ilbVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            ilbVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            ilbVar.b(true, true);
        }
        this.a.k3.O(true);
        k0();
    }
}
