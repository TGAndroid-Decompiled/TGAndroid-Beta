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
import org.telegram.tlgen.TLMethod_messages_reorderStickerSets;
import org.telegram.tlgen.TLMethod_messages_toggleStickerSets;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.StickersActivity;
public class StickersActivity extends org.telegram.ui.ActionBar.e implements f38 {
    public yuc a;
    private int archivedRow;
    public dk2 b;
    public vqc c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public c5b h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final onb y;

    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new onb(this, (byte) 0);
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
            Object obj2 = ((htc) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(x57.e0(this.currentAccount).u0(this.s), new i21(this, (byte) 9));
        onb onbVar = this.y;
        cn.r(onbVar);
        cn.h3(onbVar, 1000L);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.Di));
        hashSet.add(Integer.valueOf(l8c.Ei));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.D6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.t8));
        hashSet.add(Integer.valueOf(l8c.s8));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(xo6.M0(2131744307, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(xo6.M0(2131748315, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(xo6.M0(2131751119, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 18));
        b5b B = this.simpleActionBar.B();
        B.b(2, 2131232378, null, null, cn.M(54.0f), null);
        B.b(0, 2131232066, null, null, cn.M(54.0f), null);
        this.h = B.b(1, 2131232123, null, null, cn.M(54.0f), null);
        if (b == 5 && (arrayList = this.w) != null) {
            this.d = arrayList;
        } else {
            this.d = new ArrayList(pq7.v1(this.currentAccount).w0(x57.e0(this.currentAccount).u0(b)));
        }
        this.e = n0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        yuc yucVar = new yuc(this, new dyc(this) {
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
                        stickersActivity.m0((ArrayList) obj, (suc) obj2);
                        return;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        return;
                }
            }
        }, new rnb(this), new rnb(this));
        this.a = yucVar;
        yucVar.z1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        this.a.M1(new dyc(this) {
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
                        stickersActivity.m0((ArrayList) obj, (suc) obj2);
                        return;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        return;
                }
            }
        }, false);
        dk2 dk2Var = new dk2((byte) 6, this, false);
        this.b = dk2Var;
        dk2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, mgf.c(-1.0f, -1));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.j3.O(true);
        } else if (i != j38.B0 && i != j38.C0) {
            if (i == j38.b1 && ((Integer) objArr[0]).intValue() == b) {
                this.a.j3.O(true);
            }
        } else {
            this.a.j3.O(true);
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = l8c.X5;
        arrayList.add(new p9c(this.a, 16, new Class[]{gnb.class, b7c.class, g5c.class}, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.a, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.G6));
        arrayList.add(new p9c(this.a, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.H6));
        arrayList.add(new p9c(this.a, 8192, new Class[]{gnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.a, 16384, new Class[]{gnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.e7));
        vqc vqcVar = this.c;
        if (vqcVar != null) {
            arrayList.addAll(vqcVar.O());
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
                spannableStringBuilder.setSpan(new qk(this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        return str;
    }

    public final void k0() {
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
                this.a.H1(true);
                if (!yxa.P && this.s != 5) {
                    yxa.P = true;
                    SharedPreferences.Editor edit = pq7.f1().edit();
                    edit.putBoolean("stickersReorderingHintUsed", yxa.P);
                    edit.apply();
                    w51.g(this, new ls9(getParentActivity(), xo6.M0(2131744300, null)), 3250).j();
                }
            }
        } else if (M) {
            this.simpleActionBar.L();
            this.a.H1(false);
            x0();
        }
    }

    public final void l0() {
        this.x.clear();
        this.a.j3.O(true);
        k0();
    }

    public final void m0(java.util.ArrayList r19, defpackage.suc r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.StickersActivity.m0(java.util.ArrayList, suc):void");
    }

    public final ArrayList n0() {
        x57 e0 = x57.e0(this.currentAccount);
        ArrayList[] arrayListArr = e0.w0;
        if (this.s == 5) {
            ArrayList arrayList = new ArrayList(arrayListArr[1]);
            int i = 0;
            while (i < arrayList.size()) {
                if (arrayList.get(i) == null || e0.E0(((TLRPC.StickerSetCovered) arrayList.get(i)).set.id, false)) {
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
        sb.append(pq7.v1(this.currentAccount).S2);
        sb.append("/");
        if (tL_messages_stickerSet.set.emojis) {
            str = "addemoji";
        } else {
            str = "addstickers";
        }
        return String.format(locale, y50.k(sb, str, "/%s"), tL_messages_stickerSet.set.short_name);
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
        x57 e0 = x57.e0(this.currentAccount);
        byte b = this.s;
        e0.E(b);
        if (b == 0) {
            x57.e0(this.currentAccount).A();
            x57.e0(this.currentAccount).E(1);
            x57.e0(this.currentAccount).E(5);
        } else if (b == 6) {
            x57.e0(this.currentAccount).z();
            j38.f(this.currentAccount).b(this, j38.C0);
        }
        j38.f(this.currentAccount).b(this, j38.z0);
        j38.f(this.currentAccount).b(this, j38.b1);
        j38.f(this.currentAccount).b(this, j38.B0);
        j38.f(this.currentAccount).b(this, j38.o5);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            j38.f(this.currentAccount).n(this, j38.C0);
        }
        j38.f(this.currentAccount).n(this, j38.z0);
        j38.f(this.currentAccount).n(this, j38.b1);
        j38.f(this.currentAccount).n(this, j38.B0);
        j38.f(this.currentAccount).n(this, j38.o5);
    }

    @Override
    public final void onResume() {
        super.onResume();
        yuc yucVar = this.a;
        if (yucVar != null) {
            yucVar.j3.O(true);
        }
    }

    public final void p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        x57.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    public final void q0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i;
        x57 e0 = x57.e0(this.currentAccount);
        Activity parentActivity = getParentActivity();
        if (!tL_messages_stickerSet.set.archived) {
            i = 1;
        } else {
            i = 2;
        }
        e0.j2(parentActivity, tL_messages_stickerSet, i, this, true, true);
    }

    public final void r0(int i, ArrayList arrayList) {
        int i2;
        final byte b;
        ArrayList[] arrayListArr;
        boolean z;
        int i3;
        boolean z2;
        l0();
        final x57 e0 = x57.e0(this.currentAccount);
        boolean z3 = true;
        if (i == 1) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        long[] jArr = e0.b0;
        ArrayList[] arrayListArr2 = e0.K;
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
                        e0.M.l(tL_messages_stickerSet.set.id);
                        e0.N.l(tL_messages_stickerSet.set.id);
                        e0.R.remove(tL_messages_stickerSet.set.short_name);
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
        long t = x57.t(arrayListArr3[b]);
        jArr[b] = t;
        e0.O1(b, e0.c0[b], t, arrayListArr3[b]);
        j38 notificationCenter = e0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z4 ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(j38.z0, objArr);
        TLMethod_messages_toggleStickerSets tLMethod_messages_toggleStickerSets = new TLMethod_messages_toggleStickerSets();
        tLMethod_messages_toggleStickerSets.stickersets = arrayList2;
        if (i6 != 0) {
            if (i6 == z4) {
                tLMethod_messages_toggleStickerSets.archive = z4;
            }
        } else {
            tLMethod_messages_toggleStickerSets.uninstall = z4;
        }
        e0.getConnectionsManager().sendRequest(tLMethod_messages_toggleStickerSets, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final x57 x57Var = x57.this;
                boolean z5 = i6;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i7 = z5 ? 1 : 0;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        x57 x57Var2 = x57.this;
                        boolean z6 = i7;
                        byte b4 = b3;
                        if (z6) {
                            TLObject tLObject2 = tLObject;
                            if (tLObject2 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                x57Var2.E1(stickersActivity, true, b4, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject2);
                            }
                            x57Var2.e1(b4, false, false, true, null);
                            return;
                        }
                        x57Var2.d1(b4, false, true);
                    }
                });
            }
        });
    }

    public final void s0(htc htcVar, View view) {
        boolean z;
        boolean z2;
        Object obj = htcVar.H;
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
                        showDialog(new o54(this, getParentActivity(), getResourceProvider(), arrayList2));
                        return;
                    }
                    showDialog(new iob(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                    return;
                }
                return;
            }
            z0((gnb) view);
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
                showDialog(new o54(this, getParentActivity(), getResourceProvider(), arrayList3));
                return;
            }
            showDialog(new iob(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
            return;
        }
        switch (htcVar.d) {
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
                    x57.e0(this.currentAccount).g1(true, true);
                    showDialog(new o54(this, getParentActivity(), getResourceProvider(), arrayList4));
                    return;
                }
                vqc vqcVar = new vqc(getParentActivity(), this, new jrc(getParentActivity(), new snb(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                this.c = vqcVar;
                vqcVar.show();
                return;
            case 2:
                presentFragment(new iu(b));
                return;
            case 3:
                presentFragment(new StickersActivity(5, null));
                return;
            case 4:
                presentFragment(new gm9());
                return;
            case 5:
                g76 K = g76.K(this, view);
                if (yxa.C == 0) {
                    z = true;
                } else {
                    z = false;
                }
                K.h(new he(view, (byte) 7), xo6.M0(2131743847, null), z);
                if (yxa.C == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.h(new he(view, (byte) 8), xo6.M0(2131743846, null), z2);
                if (yxa.C != 2) {
                    z4 = false;
                }
                K.h(new he(view, (byte) 9), xo6.M0(2131743845, null), z4);
                K.c0();
                return;
            case 6:
                yxa.P0 = !yxa.P0;
                SharedPreferences.Editor edit = pq7.f1().edit();
                edit.putBoolean("allowBigEmoji", yxa.P0);
                edit.apply();
                ((g5c) view).setChecked(yxa.P0);
                return;
            case 7:
                yxa.P();
                ((g5c) view).setChecked(yxa.V);
                return;
            case 9:
                yxa.D = !yxa.D;
                SharedPreferences.Editor edit2 = pq7.f1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", yxa.D);
                edit2.apply();
                ((g5c) view).setChecked(yxa.D);
                return;
            default:
                return;
        }
    }

    public final void t0(View view) {
        sg4 sg4Var = (sg4) view.getParent();
        TLRPC.StickerSetCovered stickerSet = sg4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        sg4Var.f.a(true, true);
        boolean z = sg4Var.w;
        int i = this.currentAccount;
        if (z) {
            x57.e0(i).j2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            x57.e0(i).j2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    public final void u0(View view) {
        gnb gnbVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        TLRPC.StickerSetCovered stickerSetCovered;
        TLRPC.StickerSetCovered stickerSetCovered2;
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if ((viewGroup.getParent() instanceof gnb) && (stickersSet = (gnbVar = (gnb) viewGroup.getParent()).getStickersSet()) != null && stickersSet.set != null) {
                int i = 0;
                if (gnbVar.H == view) {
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
                    x57 e0 = x57.e0(this.currentAccount);
                    Activity parentActivity = getParentActivity();
                    if (stickerSetCovered == null) {
                        stickerSetCovered2 = stickersSet;
                    } else {
                        stickerSetCovered2 = stickerSetCovered;
                    }
                    e0.j2(parentActivity, stickerSetCovered2, 2, this, false, false);
                } else if (gnbVar.I == view) {
                    x57.e0(this.currentAccount).j2(getParentActivity(), stickersSet, 0, this, false, true);
                } else if (gnbVar.J == view) {
                    showDialog(new z19((org.telegram.ui.ActionBar.e) this, 11, false));
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(int i) {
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
            jxa C0 = jxa.C0(this.fragmentView.getContext(), null, sb2, false, sb2);
            C0.m2 = new eg9(this, (byte) 18);
            C0.show();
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
                        alertDialog$Builder.a.V = xo6.a0(null, null, 2131751417, xo6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = xo6.a0(null, null, 2131751416, Integer.valueOf(size3));
                        M0 = xo6.M0(2131751521, null);
                    } else {
                        alertDialog$Builder.a.V = xo6.a0(null, null, 2131754095, xo6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = xo6.a0(null, null, 2131754094, Integer.valueOf(size3));
                        M0 = xo6.M0(2131754125, null);
                    }
                    alertDialog$Builder.j(M0, new xg(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    ef efVar = alertDialog$Builder.a;
                    showDialog(efVar);
                    if (i == 1 && (textView = (TextView) efVar.d(-1)) != null) {
                        n9c.X(textView, l8c.k7, null);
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
                                x57 e0 = x57.e0(this.currentAccount);
                                Activity parentActivity = getParentActivity();
                                if (!tL_messages_stickerSet3.set.archived) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                                stickersActivity = this;
                                e0.j2(parentActivity, tL_messages_stickerSet3, i2, stickersActivity, true, true);
                            } else {
                                stickersActivity = this;
                                if (i == 1) {
                                    x57.e0(stickersActivity.currentAccount).j2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                                } else if (i == 2) {
                                    try {
                                        Intent intent = new Intent("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", stickersActivity.o0(tL_messages_stickerSet3));
                                        stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                    }
                                } else if (i == 3) {
                                    try {
                                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.o0(tL_messages_stickerSet3)));
                                        d61.j(stickersActivity).j();
                                    } catch (Exception e2) {
                                        tk4.g(e2, true);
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
                                    stickersActivity.a.j3.O(true);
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

    public final void x0() {
        boolean z;
        boolean z2;
        if (this.r) {
            this.r = false;
            x57 e0 = x57.e0(this.currentAccount);
            long[] jArr = e0.b0;
            ArrayList[] arrayListArr = e0.K;
            byte b = this.s;
            jArr[b] = x57.t(arrayListArr[b]);
            this.n++;
            TLMethod_messages_reorderStickerSets tLMethod_messages_reorderStickerSets = new TLMethod_messages_reorderStickerSets();
            if (b == 1) {
                z = true;
            } else {
                z = false;
            }
            tLMethod_messages_reorderStickerSets.masks = z;
            if (b == 5) {
                z2 = true;
            } else {
                z2 = false;
            }
            tLMethod_messages_reorderStickerSets.emojis = z2;
            int i = 0;
            while (i < this.d.size()) {
                i = ide.f(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, tLMethod_messages_reorderStickerSets.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_reorderStickerSets, new aka(this, (byte) 5));
            j38.f(this.currentAccount).k(j38.z0, Integer.valueOf(b), Boolean.TRUE);
            if (yxa.V) {
                yxa.P();
                d61.b0(this).I(2131624018, xo6.M0(2131751260, null), xo6.M0(2131751259, null)).j();
                this.a.j3.O(true);
            }
        }
    }

    public final void y0(View view) {
        if (view instanceof b7c) {
            b7c b7cVar = (b7c) view;
            String T = x57.e0(this.currentAccount).T();
            if (T != null) {
                if (T.startsWith("animated_")) {
                    try {
                        rn m = rn.m(this.currentAccount, Long.parseLong(T.substring(9)), null, 2);
                        m.b(b7cVar.getValueBackupImageView());
                        b7cVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(this.currentAccount).r.get(T);
                if (tL_availableReaction != null) {
                    b7cVar.getValueBackupImageView().getImageReceiver().c0(xz5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", hw3.d(tL_availableReaction.static_icon.thumbs, l8c.U6, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void z0(gnb gnbVar) {
        TLRPC.TL_messages_stickerSet stickersSet = gnbVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            gnbVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            gnbVar.b(true, true);
        }
        this.a.j3.O(true);
        k0();
    }
}
