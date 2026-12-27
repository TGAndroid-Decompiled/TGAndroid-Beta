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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.StickersActivity;
public class StickersActivity extends org.telegram.ui.ActionBar.e implements a38 {
    public cee a;
    private int archivedRow;
    public uj2 b;
    public z9e c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public u4b h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final hnb y;

    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new hnb(this, (byte) 0);
        this.s = i;
        this.w = arrayList;
    }

    public static int j0(StickersActivity stickersActivity) {
        return stickersActivity.currentAccount;
    }

    public final void A0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Object obj2 = ((lce) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(q57.e0(this.currentAccount).u0(this.s), new c21(this, (byte) 10));
        hnb hnbVar = this.y;
        an.r(hnbVar);
        an.i3(hnbVar, 1000L);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.Di));
        hashSet.add(Integer.valueOf(ord.Ei));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.D6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.t8));
        hashSet.add(Integer.valueOf(ord.s8));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(qo6.M0(2131744310, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(qo6.M0(2131748318, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(qo6.M0(2131751119, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 18));
        t4b B = this.simpleActionBar.B();
        B.b(2, 2131232378, null, null, an.M(54.0f), null);
        B.b(0, 2131232066, null, null, an.M(54.0f), null);
        this.h = B.b(1, 2131232123, null, null, an.M(54.0f), null);
        if (b == 5 && (arrayList = this.w) != null) {
            this.d = arrayList;
        } else {
            this.d = new ArrayList(kq7.w1(this.currentAccount).x0(q57.e0(this.currentAccount).u0(b)));
        }
        this.e = o0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cee ceeVar = new cee(this, new jhe(this) {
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
                        stickersActivity.n0((ArrayList) obj, (wde) obj2);
                        return;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        return;
                }
            }
        }, new knb(this), new knb(this));
        this.a = ceeVar;
        ceeVar.z1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        this.a.N1(new jhe(this) {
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
                        stickersActivity.n0((ArrayList) obj, (wde) obj2);
                        return;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        return;
                }
            }
        }, false);
        uj2 uj2Var = new uj2((byte) 6, this, false);
        this.b = uj2Var;
        uj2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, tzg.c(-1.0f, -1));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.j3.O(true);
        } else if (i != e38.B0 && i != e38.C0) {
            if (i == e38.b1 && ((Integer) objArr[0]).intValue() == b) {
                this.a.j3.O(true);
            }
        } else {
            this.a.j3.O(true);
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = ord.X5;
        arrayList.add(new ssd(this.a, 16, new Class[]{zmb.class, fqd.class, lod.class}, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.a, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.G6));
        arrayList.add(new ssd(this.a, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.H6));
        arrayList.add(new ssd(this.a, 8192, new Class[]{zmb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.a, 16384, new Class[]{zmb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.e7));
        z9e z9eVar = this.c;
        if (z9eVar != null) {
            arrayList.addAll(z9eVar.N());
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final CharSequence k0(String str) {
        int indexOf = str.indexOf("@stickers");
        if (indexOf != -1) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new pk(this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        return str;
    }

    public final void l0() {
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
            this.simpleActionBar.Z(size, M);
            if (!M) {
                this.simpleActionBar.h0();
                this.a.I1(true);
                if (!pxa.P && this.s != 5) {
                    pxa.P = true;
                    SharedPreferences.Editor edit = kq7.g1().edit();
                    edit.putBoolean("stickersReorderingHintUsed", pxa.P);
                    edit.apply();
                    q51.g(this, new fs9(getParentActivity(), qo6.M0(2131744303, null)), 3250).j();
                }
            }
        } else if (M) {
            this.simpleActionBar.L();
            this.a.I1(false);
            x0();
        }
    }

    public final void m0() {
        this.x.clear();
        this.a.j3.O(true);
        l0();
    }

    public final void n0(java.util.ArrayList r19, defpackage.wde r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.StickersActivity.n0(java.util.ArrayList, wde):void");
    }

    public final ArrayList o0() {
        q57 e0 = q57.e0(this.currentAccount);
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

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.x.isEmpty()) {
            if (z) {
                m0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        q57 e0 = q57.e0(this.currentAccount);
        byte b = this.s;
        e0.E(b);
        if (b == 0) {
            q57.e0(this.currentAccount).A();
            q57.e0(this.currentAccount).E(1);
            q57.e0(this.currentAccount).E(5);
        } else if (b == 6) {
            q57.e0(this.currentAccount).z();
            e38.f(this.currentAccount).b(this, e38.C0);
        }
        e38.f(this.currentAccount).b(this, e38.z0);
        e38.f(this.currentAccount).b(this, e38.b1);
        e38.f(this.currentAccount).b(this, e38.B0);
        e38.f(this.currentAccount).b(this, e38.o5);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            e38.f(this.currentAccount).n(this, e38.C0);
        }
        e38.f(this.currentAccount).n(this, e38.z0);
        e38.f(this.currentAccount).n(this, e38.b1);
        e38.f(this.currentAccount).n(this, e38.B0);
        e38.f(this.currentAccount).n(this, e38.o5);
    }

    @Override
    public final void onResume() {
        super.onResume();
        cee ceeVar = this.a;
        if (ceeVar != null) {
            ceeVar.j3.O(true);
        }
    }

    public final String p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        String str;
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(kq7.w1(this.currentAccount).S2);
        sb.append("/");
        if (tL_messages_stickerSet.set.emojis) {
            str = "addemoji";
        } else {
            str = "addstickers";
        }
        return String.format(locale, w50.k(sb, str, "/%s"), tL_messages_stickerSet.set.short_name);
    }

    public final void q0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        q57.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    public final void r0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i;
        q57 e0 = q57.e0(this.currentAccount);
        Activity parentActivity = getParentActivity();
        if (!tL_messages_stickerSet.set.archived) {
            i = 1;
        } else {
            i = 2;
        }
        e0.j2(parentActivity, tL_messages_stickerSet, i, this, true, true);
    }

    public final void s0(int i, ArrayList arrayList) {
        int i2;
        final byte b;
        ArrayList[] arrayListArr;
        boolean z;
        int i3;
        boolean z2;
        m0();
        final q57 e0 = q57.e0(this.currentAccount);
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
        long t = q57.t(arrayListArr3[b]);
        jArr[b] = t;
        e0.O1(b, e0.c0[b], t, arrayListArr3[b]);
        e38 notificationCenter = e0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z4 ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(e38.z0, objArr);
        ?? tLMethod = new TLMethod();
        tLMethod.stickersets = new ArrayList<>();
        tLMethod.stickersets = arrayList2;
        if (i6 != 0) {
            if (i6 == z4) {
                tLMethod.archive = z4;
            }
        } else {
            tLMethod.uninstall = z4;
        }
        e0.getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final q57 q57Var = q57.this;
                boolean z5 = i6;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i7 = z5 ? 1 : 0;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        q57 q57Var2 = q57.this;
                        boolean z6 = i7;
                        byte b4 = b3;
                        if (z6) {
                            TLObject tLObject2 = tLObject;
                            if (tLObject2 instanceof nnc) {
                                q57Var2.E1(stickersActivity, true, b4, (nnc) tLObject2);
                            }
                            q57Var2.e1(b4, false, false, true, null);
                            return;
                        }
                        q57Var2.d1(b4, false, true);
                    }
                });
            }
        });
    }

    public final void t0(lce lceVar, View view) {
        boolean z;
        boolean z2;
        Object obj = lceVar.H;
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
                        showDialog(new i54(this, getParentActivity(), getResourceProvider(), arrayList2));
                        return;
                    }
                    showDialog(new bob(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                    return;
                }
                return;
            }
            z0((zmb) view);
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
                showDialog(new i54(this, getParentActivity(), getResourceProvider(), arrayList3));
                return;
            }
            showDialog(new bob(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
            return;
        }
        switch (lceVar.d) {
            case 1:
            case 8:
                if (b == 5) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList o0 = o0();
                    if (o0 != null) {
                        for (int i = 0; i < o0.size(); i++) {
                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) o0.get(i);
                            if (stickerSetCovered != null && stickerSetCovered.set != null) {
                                TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                                tL_inputStickerSetID3.id = stickerSet4.id;
                                tL_inputStickerSetID3.access_hash = stickerSet4.access_hash;
                                arrayList4.add(tL_inputStickerSetID3);
                            }
                        }
                    }
                    q57.e0(this.currentAccount).g1(true, true);
                    showDialog(new i54(this, getParentActivity(), getResourceProvider(), arrayList4));
                    return;
                }
                z9e z9eVar = new z9e(getParentActivity(), this, new nae(getParentActivity(), new lnb(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                this.c = z9eVar;
                z9eVar.show();
                return;
            case 2:
                presentFragment(new gu(b));
                return;
            case 3:
                presentFragment(new StickersActivity(5, null));
                return;
            case 4:
                presentFragment(new am9());
                return;
            case 5:
                y66 K = y66.K(this, view);
                if (pxa.C == 0) {
                    z = true;
                } else {
                    z = false;
                }
                K.h(new he(view, (byte) 7), qo6.M0(2131743850, null), z);
                if (pxa.C == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.h(new he(view, (byte) 8), qo6.M0(2131743849, null), z2);
                if (pxa.C != 2) {
                    z4 = false;
                }
                K.h(new he(view, (byte) 9), qo6.M0(2131743848, null), z4);
                K.c0();
                return;
            case 6:
                pxa.P0 = !pxa.P0;
                SharedPreferences.Editor edit = kq7.g1().edit();
                edit.putBoolean("allowBigEmoji", pxa.P0);
                edit.apply();
                ((lod) view).setChecked(pxa.P0);
                return;
            case 7:
                pxa.P();
                ((lod) view).setChecked(pxa.V);
                return;
            case 9:
                pxa.D = !pxa.D;
                SharedPreferences.Editor edit2 = kq7.g1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", pxa.D);
                edit2.apply();
                ((lod) view).setChecked(pxa.D);
                return;
            default:
                return;
        }
    }

    public final void u0(View view) {
        lg4 lg4Var = (lg4) view.getParent();
        TLRPC.StickerSetCovered stickerSet = lg4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        lg4Var.f.a(true, true);
        boolean z = lg4Var.w;
        int i = this.currentAccount;
        if (z) {
            q57.e0(i).j2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            q57.e0(i).j2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(View view) {
        zmb zmbVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        TLRPC.StickerSetCovered stickerSetCovered;
        TLRPC.StickerSetCovered stickerSetCovered2;
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if ((viewGroup.getParent() instanceof zmb) && (stickersSet = (zmbVar = (zmb) viewGroup.getParent()).getStickersSet()) != null && stickersSet.set != null) {
                int i = 0;
                if (zmbVar.H == view) {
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
                    q57 e0 = q57.e0(this.currentAccount);
                    Activity parentActivity = getParentActivity();
                    if (stickerSetCovered == null) {
                        stickerSetCovered2 = stickersSet;
                    } else {
                        stickerSetCovered2 = stickerSetCovered;
                    }
                    e0.j2(parentActivity, stickerSetCovered2, 2, this, false, false);
                } else if (zmbVar.I == view) {
                    q57.e0(this.currentAccount).j2(getParentActivity(), stickersSet, 0, this, false, true);
                } else if (zmbVar.J == view) {
                    showDialog(new w19((org.telegram.ui.ActionBar.e) this, 11, false));
                }
            }
        }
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
                    sb.append(p0(tL_messages_stickerSet));
                }
            }
            String sb2 = sb.toString();
            bxa C0 = bxa.C0(this.fragmentView.getContext(), null, sb2, false, sb2);
            C0.m2 = new g9a(this, (byte) 9);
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
                        alertDialog$Builder.a.V = qo6.a0(null, null, 2131751417, qo6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = qo6.a0(null, null, 2131751416, Integer.valueOf(size3));
                        M0 = qo6.M0(2131751521, null);
                    } else {
                        alertDialog$Builder.a.V = qo6.a0(null, null, 2131754095, qo6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = qo6.a0(null, null, 2131754094, Integer.valueOf(size3));
                        M0 = qo6.M0(2131754125, null);
                    }
                    alertDialog$Builder.j(M0, new wg(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    df dfVar = alertDialog$Builder.a;
                    showDialog(dfVar);
                    if (i == 1 && (textView = (TextView) dfVar.d(-1)) != null) {
                        qsd.X(textView, ord.k7, null);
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
                                q57 e0 = q57.e0(this.currentAccount);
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
                                    q57.e0(stickersActivity.currentAccount).j2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                                } else if (i == 2) {
                                    try {
                                        Intent intent = new Intent("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", stickersActivity.p0(tL_messages_stickerSet3));
                                        stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, qo6.M0(2131744299, null)), 500);
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                    }
                                } else if (i == 3) {
                                    try {
                                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.p0(tL_messages_stickerSet3)));
                                        x51.j(stickersActivity).j();
                                    } catch (Exception e2) {
                                        mk4.g(e2, true);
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
                                    stickersActivity.l0();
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
                stickersActivity.m0();
            }
        }
    }

    public final void x0() {
        boolean z;
        boolean z2;
        if (this.r) {
            this.r = false;
            q57 e0 = q57.e0(this.currentAccount);
            long[] jArr = e0.b0;
            ArrayList[] arrayListArr = e0.K;
            byte b = this.s;
            jArr[b] = q57.t(arrayListArr[b]);
            this.n++;
            t9d t9dVar = new t9d();
            if (b == 1) {
                z = true;
            } else {
                z = false;
            }
            t9dVar.masks = z;
            if (b == 5) {
                z2 = true;
            } else {
                z2 = false;
            }
            t9dVar.emojis = z2;
            int i = 0;
            while (i < this.d.size()) {
                i = kuf.f(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, t9dVar.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(t9dVar, new sja(this, (byte) 5));
            e38.f(this.currentAccount).k(e38.z0, Integer.valueOf(b), Boolean.TRUE);
            if (pxa.V) {
                pxa.P();
                x51.b0(this).I(2131624018, qo6.M0(2131751260, null), qo6.M0(2131751259, null)).j();
                this.a.j3.O(true);
            }
        }
    }

    public final void y0(View view) {
        if (view instanceof fqd) {
            fqd fqdVar = (fqd) view;
            String T = q57.e0(this.currentAccount).T();
            if (T != null) {
                if (T.startsWith("animated_")) {
                    try {
                        pn m = pn.m(this.currentAccount, Long.parseLong(T.substring(9)), null, 2);
                        m.b(fqdVar.getValueBackupImageView());
                        fqdVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(this.currentAccount).r.get(T);
                if (tL_availableReaction != null) {
                    fqdVar.getValueBackupImageView().getImageReceiver().c0(oz5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", bw3.d(tL_availableReaction.static_icon.thumbs, ord.U6, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void z0(zmb zmbVar) {
        TLRPC.TL_messages_stickerSet stickersSet = zmbVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            zmbVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            zmbVar.b(true, true);
        }
        this.a.j3.O(true);
        l0();
    }
}
