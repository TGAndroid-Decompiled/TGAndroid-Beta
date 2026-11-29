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
public class StickersActivity extends org.telegram.ui.ActionBar.e implements kp7 {
    public scc a;
    private int archivedRow;
    public ug2 b;
    public p8c c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public moa h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final u6b y;

    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new u6b(this, (byte) 0);
        this.s = i;
        this.w = arrayList;
    }

    public static int b0(StickersActivity stickersActivity) {
        return stickersActivity.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.Li));
        hashSet.add(Integer.valueOf(brb.Mi));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.I6));
        hashSet.add(Integer.valueOf(brb.J6));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.z8));
        hashSet.add(Integer.valueOf(brb.y8));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    public final CharSequence c0(String str) {
        int indexOf = str.indexOf("@stickers");
        if (indexOf != -1) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new vj(this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        return str;
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ge0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(nd6.M0(2131744482, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(nd6.M0(2131748401, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(nd6.M0(2131751129, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 18));
        loa s = this.simpleActionBar.s();
        s.b(2, 2131232369, null, null, hm.L(54.0f), null);
        s.b(0, 2131232057, null, null, hm.L(54.0f), null);
        this.h = s.b(1, 2131232114, null, null, hm.L(54.0f), null);
        if (b == 5 && (arrayList = this.w) != null) {
            this.d = arrayList;
        } else {
            this.d = new ArrayList(ye7.t1(this.currentAccount).w0(iu6.d0(this.currentAccount).t0(b)));
        }
        this.e = g0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        scc sccVar = new scc(this, new kfc(this) {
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
                        stickersActivity.f0((ArrayList) obj, (ncc) obj2);
                        return;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.s0((ArrayList) obj2);
                        return;
                }
            }
        }, new x6b(this), new x6b(this));
        this.a = sccVar;
        sccVar.t1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        this.a.G1(new kfc(this) {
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
                        stickersActivity.f0((ArrayList) obj, (ncc) obj2);
                        return;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.s0((ArrayList) obj2);
                        return;
                }
            }
        }, false);
        ug2 ug2Var = new ug2((byte) 6, this, false);
        this.b = ug2Var;
        ug2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, dve.c(-1.0f, -1));
        return this.fragmentView;
    }

    public final void d0() {
        HashSet hashSet = this.x;
        int size = hashSet.size();
        boolean z = this.simpleActionBar.z();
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
            this.simpleActionBar.I(size, z);
            if (!z) {
                this.simpleActionBar.M();
                this.a.B1(true);
                if (!rha.Q && this.s != 5) {
                    rha.Q = true;
                    SharedPreferences.Editor edit = ye7.f1().edit();
                    edit.putBoolean("stickersReorderingHintUsed", rha.Q);
                    edit.apply();
                    v31.g(this, new md9(getParentActivity(), nd6.M0(2131744475, null)), 3250).j();
                }
            }
        } else if (z) {
            this.simpleActionBar.y();
            this.a.B1(false);
            p0();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.x0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.g3.O(true);
        } else if (i != op7.z0 && i != op7.A0) {
            if (i == op7.Z0 && ((Integer) objArr[0]).intValue() == b) {
                this.a.g3.O(true);
            }
        } else {
            this.a.g3.O(true);
        }
    }

    public final void e0() {
        this.x.clear();
        this.a.g3.O(true);
        d0();
    }

    public final void f0(java.util.ArrayList r19, defpackage.ncc r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.StickersActivity.f0(java.util.ArrayList, ncc):void");
    }

    public final ArrayList g0() {
        iu6 d0 = iu6.d0(this.currentAccount);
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

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = brb.d6;
        arrayList.add(new csb(this.a, 16, new Class[]{m6b.class, rpb.class, xnb.class}, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.a, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.M6));
        arrayList.add(new csb(this.a, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.N6));
        arrayList.add(new csb(this.a, 8192, new Class[]{m6b.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.a, 16384, new Class[]{m6b.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.k7));
        p8c p8cVar = this.c;
        if (p8cVar != null) {
            arrayList.addAll(p8cVar.S());
        }
        return arrayList;
    }

    public final String h0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        String str;
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(ye7.t1(this.currentAccount).N2);
        sb.append("/");
        if (tL_messages_stickerSet.set.emojis) {
            str = "addemoji";
        } else {
            str = "addstickers";
        }
        return String.format(locale, b10.k(sb, str, "/%s"), tL_messages_stickerSet.set.short_name);
    }

    public final void i0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        iu6.d0(this.currentAccount).i2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i;
        iu6 d0 = iu6.d0(this.currentAccount);
        Activity parentActivity = getParentActivity();
        if (!tL_messages_stickerSet.set.archived) {
            i = 1;
        } else {
            i = 2;
        }
        d0.i2(parentActivity, tL_messages_stickerSet, i, this, true, true);
    }

    public final void k0(int i, ArrayList arrayList) {
        int i2;
        final byte b;
        ArrayList[] arrayListArr;
        boolean z;
        int i3;
        boolean z2;
        e0();
        final iu6 d0 = iu6.d0(this.currentAccount);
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
        long s = iu6.s(arrayListArr3[b]);
        jArr[b] = s;
        d0.N1(b, d0.Z[b], s, arrayListArr3[b]);
        op7 notificationCenter = d0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z4 ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(op7.x0, objArr);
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
                final iu6 iu6Var = iu6.this;
                boolean z5 = i6;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i7 = z5 ? 1 : 0;
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        iu6 iu6Var2 = iu6.this;
                        boolean z6 = i7;
                        byte b4 = b3;
                        if (z6) {
                            TLObject tLObject2 = tLObject;
                            if (tLObject2 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                iu6Var2.D1(stickersActivity, true, b4, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject2);
                            }
                            iu6Var2.d1(b4, false, false, true, null);
                            return;
                        }
                        iu6Var2.c1(b4, false, true);
                    }
                });
            }
        });
    }

    public final void l0(ebc ebcVar, View view) {
        boolean z;
        boolean z2;
        Object obj = ebcVar.H;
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
                        showDialog(new qz3(this, getParentActivity(), getResourceProvider(), arrayList2));
                        return;
                    }
                    showDialog(new p7b(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                    return;
                }
                return;
            }
            r0((m6b) view);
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
                showDialog(new qz3(this, getParentActivity(), getResourceProvider(), arrayList3));
                return;
            }
            showDialog(new p7b(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
            return;
        }
        switch (ebcVar.d) {
            case 1:
            case 8:
                if (b == 5) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList g0 = g0();
                    if (g0 != null) {
                        for (int i = 0; i < g0.size(); i++) {
                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) g0.get(i);
                            if (stickerSetCovered != null && stickerSetCovered.set != null) {
                                TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                                tL_inputStickerSetID3.id = stickerSet4.id;
                                tL_inputStickerSetID3.access_hash = stickerSet4.access_hash;
                                arrayList4.add(tL_inputStickerSetID3);
                            }
                        }
                    }
                    iu6.d0(this.currentAccount).f1(true, true);
                    showDialog(new qz3(this, getParentActivity(), getResourceProvider(), arrayList4));
                    return;
                }
                p8c p8cVar = new p8c(getParentActivity(), this, new e9c(getParentActivity(), new y6b(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                this.c = p8cVar;
                p8cVar.show();
                return;
            case 2:
                presentFragment(new ht(b));
                return;
            case 3:
                presentFragment(new StickersActivity(5, null));
                return;
            case 4:
                presentFragment(new c79());
                return;
            case 5:
                bw5 I = bw5.I(this, view);
                if (rha.D == 0) {
                    z = true;
                } else {
                    z = false;
                }
                I.h(new vd(view, (byte) 8), nd6.M0(2131744022, null), z);
                if (rha.D == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                I.h(new vd(view, (byte) 9), nd6.M0(2131744021, null), z2);
                if (rha.D != 2) {
                    z4 = false;
                }
                I.h(new vd(view, (byte) 10), nd6.M0(2131744020, null), z4);
                I.a0();
                return;
            case 6:
                rha.P0 = !rha.P0;
                SharedPreferences.Editor edit = ye7.f1().edit();
                edit.putBoolean("allowBigEmoji", rha.P0);
                edit.apply();
                ((xnb) view).setChecked(rha.P0);
                return;
            case 7:
                rha.N();
                ((xnb) view).setChecked(rha.W);
                return;
            case 9:
                rha.E = !rha.E;
                SharedPreferences.Editor edit2 = ye7.f1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", rha.E);
                edit2.apply();
                ((xnb) view).setChecked(rha.E);
                return;
            default:
                return;
        }
    }

    public final void m0(View view) {
        ga4 ga4Var = (ga4) view.getParent();
        TLRPC.StickerSetCovered stickerSet = ga4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        ga4Var.f.a(true, true);
        boolean z = ga4Var.w;
        int i = this.currentAccount;
        if (z) {
            iu6.d0(i).i2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            iu6.d0(i).i2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    public final void n0(View view) {
        m6b m6bVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        TLRPC.StickerSetCovered stickerSetCovered;
        TLRPC.StickerSetCovered stickerSetCovered2;
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if ((viewGroup.getParent() instanceof m6b) && (stickersSet = (m6bVar = (m6b) viewGroup.getParent()).getStickersSet()) != null && stickersSet.set != null) {
                int i = 0;
                if (m6bVar.E == view) {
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
                    iu6 d0 = iu6.d0(this.currentAccount);
                    Activity parentActivity = getParentActivity();
                    if (stickerSetCovered == null) {
                        stickerSetCovered2 = stickersSet;
                    } else {
                        stickerSetCovered2 = stickerSetCovered;
                    }
                    d0.i2(parentActivity, stickerSetCovered2, 2, this, false, false);
                } else if (m6bVar.F == view) {
                    iu6.d0(this.currentAccount).i2(getParentActivity(), stickersSet, 0, this, false, true);
                } else if (m6bVar.G == view) {
                    showDialog(new jn8((org.telegram.ui.ActionBar.e) this, 11, false));
                }
            }
        }
    }

    public final void o0(int i) {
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
                    sb.append(h0(tL_messages_stickerSet));
                }
            }
            String sb2 = sb.toString();
            dha H0 = dha.H0(this.fragmentView.getContext(), null, sb2, false, sb2);
            H0.n2 = new dr8(this, (byte) 20);
            H0.show();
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
                        alertDialog$Builder.a.S = nd6.a0(null, null, 2131751427, nd6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = nd6.a0(null, null, 2131751426, Integer.valueOf(size3));
                        M0 = nd6.M0(2131751531, null);
                    } else {
                        alertDialog$Builder.a.S = nd6.a0(null, null, 2131754103, nd6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = nd6.a0(null, null, 2131754102, Integer.valueOf(size3));
                        M0 = nd6.M0(2131754133, null);
                    }
                    alertDialog$Builder.j(M0, new cg(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    ie ieVar = alertDialog$Builder.a;
                    showDialog(ieVar);
                    if (i == 1 && (textView = (TextView) ieVar.c(-1)) != null) {
                        asb.X(textView, brb.q7, null);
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
                                iu6 d0 = iu6.d0(this.currentAccount);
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
                                    iu6.d0(stickersActivity.currentAccount).i2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                                } else if (i == 2) {
                                    try {
                                        Intent intent = new Intent("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", stickersActivity.h0(tL_messages_stickerSet3));
                                        stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, nd6.M0(2131744471, null)), 500);
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                    }
                                } else if (i == 3) {
                                    try {
                                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.h0(tL_messages_stickerSet3)));
                                        d41.j(stickersActivity).j();
                                    } catch (Exception e2) {
                                        fd4.g(e2, true);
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
                                    stickersActivity.a.g3.O(true);
                                    stickersActivity.d0();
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
                stickersActivity.e0();
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.x.isEmpty()) {
            if (z) {
                e0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        iu6 d0 = iu6.d0(this.currentAccount);
        byte b = this.s;
        d0.D(b);
        if (b == 0) {
            iu6.d0(this.currentAccount).z();
            iu6.d0(this.currentAccount).D(1);
            iu6.d0(this.currentAccount).D(5);
        } else if (b == 6) {
            iu6.d0(this.currentAccount).y();
            op7.f(this.currentAccount).b(this, op7.A0);
        }
        op7.f(this.currentAccount).b(this, op7.x0);
        op7.f(this.currentAccount).b(this, op7.Z0);
        op7.f(this.currentAccount).b(this, op7.z0);
        op7.f(this.currentAccount).b(this, op7.i5);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            op7.f(this.currentAccount).n(this, op7.A0);
        }
        op7.f(this.currentAccount).n(this, op7.x0);
        op7.f(this.currentAccount).n(this, op7.Z0);
        op7.f(this.currentAccount).n(this, op7.z0);
        op7.f(this.currentAccount).n(this, op7.i5);
    }

    @Override
    public final void onResume() {
        super.onResume();
        scc sccVar = this.a;
        if (sccVar != null) {
            sccVar.g3.O(true);
        }
    }

    public final void p0() {
        boolean z;
        boolean z2;
        if (this.r) {
            this.r = false;
            iu6 d0 = iu6.d0(this.currentAccount);
            long[] jArr = d0.Y;
            ArrayList[] arrayListArr = d0.H;
            byte b = this.s;
            jArr[b] = iu6.s(arrayListArr[b]);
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
                i = m2f.c(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, tL_messages_reorderStickerSets.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reorderStickerSets, new qs9(this, (byte) 6));
            op7.f(this.currentAccount).k(op7.x0, Integer.valueOf(b), Boolean.TRUE);
            if (rha.W) {
                rha.N();
                d41.b0(this).I(2131624018, nd6.M0(2131751270, null), nd6.M0(2131751269, null)).j();
                this.a.g3.O(true);
            }
        }
    }

    public final void q0(View view) {
        if (view instanceof rpb) {
            rpb rpbVar = (rpb) view;
            String S = iu6.d0(this.currentAccount).S();
            if (S != null) {
                if (S.startsWith("animated_")) {
                    try {
                        wm m = wm.m(this.currentAccount, Long.parseLong(S.substring(9)), null, 2);
                        m.b(rpbVar.getValueBackupImageView());
                        rpbVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(this.currentAccount).r.get(S);
                if (tL_availableReaction != null) {
                    rpbVar.getValueBackupImageView().getImageReceiver().d0(ep5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", sq3.d(tL_availableReaction.static_icon.thumbs, brb.a7, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void r0(m6b m6bVar) {
        TLRPC.TL_messages_stickerSet stickersSet = m6bVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            m6bVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            m6bVar.b(true, true);
        }
        this.a.g3.O(true);
        d0();
    }

    public final void s0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Object obj2 = ((ebc) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(iu6.d0(this.currentAccount).t0(this.s), new j01(this, (byte) 8));
        u6b u6bVar = this.y;
        hm.r(u6bVar);
        hm.d3(u6bVar, 1000L);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
