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
public class StickersActivity extends org.telegram.ui.ActionBar.e implements tw7 {
    public pmc a;
    private int archivedRow;
    public wh2 b;
    public pic c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public kxa h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final tfb y;

    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new tfb(this, (byte) 0);
        this.s = i;
        this.w = arrayList;
    }

    public static int b0(StickersActivity stickersActivity) {
        return stickersActivity.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.Di));
        hashSet.add(Integer.valueOf(p0c.Ei));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.D6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.t8));
        hashSet.add(Integer.valueOf(p0c.s8));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    public final CharSequence c0(String str) {
        int indexOf = str.indexOf("@stickers");
        if (indexOf != -1) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new pj(this, (byte) 3), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        return str;
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(wi6.M0(2131744338, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(wi6.M0(2131748348, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(wi6.M0(2131751152, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 18));
        jxa A = this.simpleActionBar.A();
        A.b(2, 2131232377, null, null, bm.M(54.0f), null);
        A.b(0, 2131232065, null, null, bm.M(54.0f), null);
        this.h = A.b(1, 2131232122, null, null, bm.M(54.0f), null);
        if (b == 5 && (arrayList = this.w) != null) {
            this.d = arrayList;
        } else {
            this.d = new ArrayList(pk7.u1(this.currentAccount).w0(uz6.e0(this.currentAccount).u0(b)));
        }
        this.e = g0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        pmc pmcVar = new pmc(this, new vpc(this) {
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
                        stickersActivity.f0((ArrayList) obj, (jmc) obj2);
                        return;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.t0((ArrayList) obj2);
                        return;
                }
            }
        }, new wfb(this), new wfb(this));
        this.a = pmcVar;
        pmcVar.z1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        this.a.M1(new vpc(this) {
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
                        stickersActivity.f0((ArrayList) obj, (jmc) obj2);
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
        frameLayout.addView(this.a, o6f.c(-1.0f, -1));
        return this.fragmentView;
    }

    public final void d0() {
        HashSet hashSet = this.x;
        int size = hashSet.size();
        boolean L = this.simpleActionBar.L();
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
            this.simpleActionBar.X(size, L);
            if (!L) {
                this.simpleActionBar.e0();
                this.a.H1(true);
                if (!hqa.P && this.s != 5) {
                    hqa.P = true;
                    SharedPreferences.Editor edit = pk7.e1().edit();
                    edit.putBoolean("stickersReorderingHintUsed", hqa.P);
                    edit.apply();
                    b41.g(this, new rl9(getParentActivity(), wi6.M0(2131744331, null)), 3250).j();
                }
            }
        } else if (L) {
            this.simpleActionBar.K();
            this.a.H1(false);
            q0();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.g3.O(true);
        } else if (i != xw7.B0 && i != xw7.C0) {
            if (i == xw7.b1 && ((Integer) objArr[0]).intValue() == b) {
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

    public final void f0(java.util.ArrayList r19, defpackage.jmc r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.StickersActivity.f0(java.util.ArrayList, jmc):void");
    }

    public final ArrayList g0() {
        uz6 e0 = uz6.e0(this.currentAccount);
        ArrayList[] arrayListArr = e0.t0;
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
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = p0c.X5;
        arrayList.add(new t1c(this.a, 16, new Class[]{lfb.class, fzb.class, kxb.class}, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.a, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.G6));
        arrayList.add(new t1c(this.a, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.H6));
        arrayList.add(new t1c(this.a, 8192, new Class[]{lfb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.a, 16384, new Class[]{lfb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.e7));
        pic picVar = this.c;
        if (picVar != null) {
            arrayList.addAll(picVar.P());
        }
        return arrayList;
    }

    public final String h0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        String str;
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(pk7.u1(this.currentAccount).P2);
        sb.append("/");
        if (tL_messages_stickerSet.set.emojis) {
            str = "addemoji";
        } else {
            str = "addstickers";
        }
        return String.format(locale, o40.l(sb, str, "/%s"), tL_messages_stickerSet.set.short_name);
    }

    public final void i0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        uz6.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i;
        uz6 e0 = uz6.e0(this.currentAccount);
        Activity parentActivity = getParentActivity();
        if (!tL_messages_stickerSet.set.archived) {
            i = 1;
        } else {
            i = 2;
        }
        e0.j2(parentActivity, tL_messages_stickerSet, i, this, true, true);
    }

    public final void k0(int i, ArrayList arrayList) {
        int i2;
        final byte b;
        ArrayList[] arrayListArr;
        boolean z;
        int i3;
        boolean z2;
        e0();
        final uz6 e0 = uz6.e0(this.currentAccount);
        boolean z3 = true;
        if (i == 1) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        long[] jArr = e0.Y;
        ArrayList[] arrayListArr2 = e0.H;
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
                        e0.J.l(tL_messages_stickerSet.set.id);
                        e0.K.l(tL_messages_stickerSet.set.id);
                        e0.O.remove(tL_messages_stickerSet.set.short_name);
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
        long t = uz6.t(arrayListArr3[b]);
        jArr[b] = t;
        e0.O1(b, e0.Z[b], t, arrayListArr3[b]);
        xw7 notificationCenter = e0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z4 ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(xw7.z0, objArr);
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
                final uz6 uz6Var = uz6.this;
                boolean z5 = i6;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i7 = z5 ? 1 : 0;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        uz6 uz6Var2 = uz6.this;
                        boolean z6 = i7;
                        byte b4 = b3;
                        if (z6) {
                            TLObject tLObject2 = tLObject;
                            if (tLObject2 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                uz6Var2.E1(stickersActivity, true, b4, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject2);
                            }
                            uz6Var2.e1(b4, false, false, true, null);
                            return;
                        }
                        uz6Var2.d1(b4, false, true);
                    }
                });
            }
        });
    }

    public final void l0(ykc ykcVar, View view) {
        boolean z;
        boolean z2;
        Object obj = ykcVar.H;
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
                        showDialog(new l14(this, getParentActivity(), getResourceProvider(), arrayList2));
                        return;
                    }
                    showDialog(new ngb(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                    return;
                }
                return;
            }
            s0((lfb) view);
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
                showDialog(new l14(this, getParentActivity(), getResourceProvider(), arrayList3));
                return;
            }
            showDialog(new ngb(getParentActivity(), this, tL_inputStickerSetID2, null, null, null));
            return;
        }
        switch (ykcVar.d) {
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
                    uz6.e0(this.currentAccount).g1(true, true);
                    showDialog(new l14(this, getParentActivity(), getResourceProvider(), arrayList4));
                    return;
                }
                pic picVar = new pic(getParentActivity(), this, new djc(getParentActivity(), new xfb(this), new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                this.c = picVar;
                picVar.show();
                return;
            case 2:
                presentFragment(new gt(b));
                return;
            case 3:
                presentFragment(new StickersActivity(5, null));
                return;
            case 4:
                presentFragment(new mf9());
                return;
            case 5:
                g16 K = g16.K(this, view);
                if (hqa.C == 0) {
                    z = true;
                } else {
                    z = false;
                }
                K.h(new gd(view, (byte) 7), wi6.M0(2131743878, null), z);
                if (hqa.C == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.h(new gd(view, (byte) 8), wi6.M0(2131743877, null), z2);
                if (hqa.C != 2) {
                    z4 = false;
                }
                K.h(new gd(view, (byte) 9), wi6.M0(2131743876, null), z4);
                K.c0();
                return;
            case 6:
                hqa.Q0 = !hqa.Q0;
                SharedPreferences.Editor edit = pk7.e1().edit();
                edit.putBoolean("allowBigEmoji", hqa.Q0);
                edit.apply();
                ((kxb) view).setChecked(hqa.Q0);
                return;
            case 7:
                hqa.P();
                ((kxb) view).setChecked(hqa.V);
                return;
            case 9:
                hqa.D = !hqa.D;
                SharedPreferences.Editor edit2 = pk7.e1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", hqa.D);
                edit2.apply();
                ((kxb) view).setChecked(hqa.D);
                return;
            default:
                return;
        }
    }

    public final void m0(View view) {
        yb4 yb4Var = (yb4) view.getParent();
        TLRPC.StickerSetCovered stickerSet = yb4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        yb4Var.f.a(true, true);
        boolean z = yb4Var.w;
        int i = this.currentAccount;
        if (z) {
            uz6.e0(i).j2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            uz6.e0(i).j2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    public final void n0(View view) {
        lfb lfbVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        TLRPC.StickerSetCovered stickerSetCovered;
        TLRPC.StickerSetCovered stickerSetCovered2;
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if ((viewGroup.getParent() instanceof lfb) && (stickersSet = (lfbVar = (lfb) viewGroup.getParent()).getStickersSet()) != null && stickersSet.set != null) {
                int i = 0;
                if (lfbVar.E == view) {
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
                    uz6 e0 = uz6.e0(this.currentAccount);
                    Activity parentActivity = getParentActivity();
                    if (stickerSetCovered == null) {
                        stickerSetCovered2 = stickersSet;
                    } else {
                        stickerSetCovered2 = stickerSetCovered;
                    }
                    e0.j2(parentActivity, stickerSetCovered2, 2, this, false, false);
                } else if (lfbVar.F == view) {
                    uz6.e0(this.currentAccount).j2(getParentActivity(), stickersSet, 0, this, false, true);
                } else if (lfbVar.G == view) {
                    showDialog(new lv8((org.telegram.ui.ActionBar.e) this, 11, false));
                }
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
        uz6 e0 = uz6.e0(this.currentAccount);
        byte b = this.s;
        e0.E(b);
        if (b == 0) {
            uz6.e0(this.currentAccount).A();
            uz6.e0(this.currentAccount).E(1);
            uz6.e0(this.currentAccount).E(5);
        } else if (b == 6) {
            uz6.e0(this.currentAccount).z();
            xw7.f(this.currentAccount).b(this, xw7.C0);
        }
        xw7.f(this.currentAccount).b(this, xw7.z0);
        xw7.f(this.currentAccount).b(this, xw7.b1);
        xw7.f(this.currentAccount).b(this, xw7.B0);
        xw7.f(this.currentAccount).b(this, xw7.n5);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            xw7.f(this.currentAccount).n(this, xw7.C0);
        }
        xw7.f(this.currentAccount).n(this, xw7.z0);
        xw7.f(this.currentAccount).n(this, xw7.b1);
        xw7.f(this.currentAccount).n(this, xw7.B0);
        xw7.f(this.currentAccount).n(this, xw7.n5);
    }

    @Override
    public final void onResume() {
        super.onResume();
        pmc pmcVar = this.a;
        if (pmcVar != null) {
            pmcVar.g3.O(true);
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
                    sb.append(h0(tL_messages_stickerSet));
                }
            }
            String sb2 = sb.toString();
            tpa C0 = tpa.C0(this.fragmentView.getContext(), null, sb2, false, sb2);
            C0.j2 = new wh8(this, (byte) 22);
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
                        alertDialog$Builder.a.S = wi6.a0(null, null, 2131751450, wi6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = wi6.a0(null, null, 2131751449, Integer.valueOf(size3));
                        M0 = wi6.M0(2131751554, null);
                    } else {
                        alertDialog$Builder.a.S = wi6.a0(null, null, 2131754127, wi6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.U = wi6.a0(null, null, 2131754126, Integer.valueOf(size3));
                        M0 = wi6.M0(2131754157, null);
                    }
                    alertDialog$Builder.j(M0, new wf(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                    de deVar = alertDialog$Builder.a;
                    showDialog(deVar);
                    if (i == 1 && (textView = (TextView) deVar.d(-1)) != null) {
                        r1c.X(textView, p0c.k7, null);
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
                                uz6 e0 = uz6.e0(this.currentAccount);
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
                                    uz6.e0(stickersActivity.currentAccount).j2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                                } else if (i == 2) {
                                    try {
                                        Intent intent = new Intent("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", stickersActivity.h0(tL_messages_stickerSet3));
                                        stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131744327, null)), 500);
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                } else if (i == 3) {
                                    try {
                                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.h0(tL_messages_stickerSet3)));
                                        j41.j(stickersActivity).j();
                                    } catch (Exception e2) {
                                        zf4.g(e2, true);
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

    public final void q0() {
        boolean z;
        boolean z2;
        if (this.r) {
            this.r = false;
            uz6 e0 = uz6.e0(this.currentAccount);
            long[] jArr = e0.Y;
            ArrayList[] arrayListArr = e0.H;
            byte b = this.s;
            jArr[b] = uz6.t(arrayListArr[b]);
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
                i = pdf.c(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, tLMethod_messages_reorderStickerSets.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_reorderStickerSets, new mca(this, (byte) 5));
            xw7.f(this.currentAccount).k(xw7.z0, Integer.valueOf(b), Boolean.TRUE);
            if (hqa.V) {
                hqa.P();
                j41.b0(this).I(2131624018, wi6.M0(2131751293, null), wi6.M0(2131751292, null)).j();
                this.a.g3.O(true);
            }
        }
    }

    public final void r0(View view) {
        if (view instanceof fzb) {
            fzb fzbVar = (fzb) view;
            String T = uz6.e0(this.currentAccount).T();
            if (T != null) {
                if (T.startsWith("animated_")) {
                    try {
                        qm m = qm.m(this.currentAccount, Long.parseLong(T.substring(9)), null, 2);
                        m.b(fzbVar.getValueBackupImageView());
                        fzbVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(this.currentAccount).r.get(T);
                if (tL_availableReaction != null) {
                    fzbVar.getValueBackupImageView().getImageReceiver().b0(gu5.b(tL_availableReaction.center_icon), "100_100_lastreactframe", os3.d(tL_availableReaction.static_icon.thumbs, p0c.U6, 1.0f, false), "webp", tL_availableReaction, 1);
                }
            }
        }
    }

    public final void s0(lfb lfbVar) {
        TLRPC.TL_messages_stickerSet stickersSet = lfbVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            lfbVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            lfbVar.b(true, true);
        }
        this.a.g3.O(true);
        d0();
    }

    public final void t0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Object obj2 = ((ykc) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(uz6.e0(this.currentAccount).u0(this.s), new p01(this, (byte) 9));
        tfb tfbVar = this.y;
        bm.r(tfbVar);
        bm.h3(tfbVar, 1000L);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
