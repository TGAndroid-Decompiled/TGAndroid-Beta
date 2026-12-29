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
public class StickersActivity extends org.telegram.ui.ActionBar.e implements ax7 {
    public l8f a;
    private int archivedRow;
    public jh2 b;
    public o4f c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public nva h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final sdb y;

    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new sdb(this, (byte) 0);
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
            Object obj2 = ((v6f) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(zz6.e0(this.currentAccount).u0(this.s), new b11(this, (byte) 10));
        sdb sdbVar = this.y;
        nm.r(sdbVar);
        nm.i3(sdbVar, 1000L);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.Di));
        hashSet.add(Integer.valueOf(yle.Ei));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.t8));
        hashSet.add(Integer.valueOf(yle.s8));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(fj6.M0(2131744277, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(fj6.M0(2131748285, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(fj6.M0(2131751119, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 21));
        mva B = this.simpleActionBar.B();
        B.b(2, 2131232378, null, null, nm.M(54.0f), null);
        B.b(0, 2131232066, null, null, nm.M(54.0f), null);
        this.h = B.b(1, 2131232123, null, null, nm.M(54.0f), null);
        if (b == 5 && (arrayList = this.w) != null) {
            this.d = arrayList;
        } else {
            this.d = new ArrayList(mk7.w1(this.currentAccount).x0(zz6.e0(this.currentAccount).u0(b)));
        }
        this.e = o0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l8f l8fVar = new l8f(this, new nbf(this) {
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
                        stickersActivity.n0((ArrayList) obj, (f8f) obj2);
                        return;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        return;
                }
            }
        }, new vdb(this), new vdb(this));
        this.a = l8fVar;
        l8fVar.z1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        this.a.N1(new nbf(this) {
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
                        stickersActivity.n0((ArrayList) obj, (f8f) obj2);
                        return;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        return;
                }
            }
        }, false);
        jh2 jh2Var = new jh2(this, (byte) 6, false);
        this.b = jh2Var;
        jh2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, euh.c(-1.0f, -1));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.j3.O(true);
        } else if (i != ex7.B0 && i != ex7.C0) {
            if (i == ex7.b1 && ((Integer) objArr[0]).intValue() == b) {
                this.a.j3.O(true);
            }
        } else {
            this.a.j3.O(true);
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = yle.X5;
        arrayList.add(new cne(this.a, 16, new Class[]{kdb.class, nke.class, tie.class}, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.a, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        arrayList.add(new cne(this.a, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.H6));
        arrayList.add(new cne(this.a, 8192, new Class[]{kdb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.a, 16384, new Class[]{kdb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.e7));
        o4f o4fVar = this.c;
        if (o4fVar != null) {
            arrayList.addAll(o4fVar.O());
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
                spannableStringBuilder.setSpan(new jj(this, (byte) 4), indexOf, indexOf + 9, 18);
                return spannableStringBuilder;
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        return str;
    }

    public final void l0() {
        HashSet hashSet = this.x;
        int size = hashSet.size();
        boolean N = this.simpleActionBar.N();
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
            this.simpleActionBar.a0(size, N);
            if (!N) {
                this.simpleActionBar.h0();
                this.a.I1(true);
                if (!apa.P && this.s != 5) {
                    apa.P = true;
                    SharedPreferences.Editor edit = mk7.g1().edit();
                    edit.putBoolean("stickersReorderingHintUsed", apa.P);
                    edit.apply();
                    o41.g(this, new sk9(getParentActivity(), fj6.M0(2131744270, null)), 3250).j();
                }
            }
        } else if (N) {
            this.simpleActionBar.M();
            this.a.I1(false);
            x0();
        }
    }

    public final void m0() {
        this.x.clear();
        this.a.j3.O(true);
        l0();
    }

    public final void n0(java.util.ArrayList r19, defpackage.f8f r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.StickersActivity.n0(java.util.ArrayList, f8f):void");
    }

    public final ArrayList o0() {
        zz6 e0 = zz6.e0(this.currentAccount);
        ArrayList[] arrayListArr = e0.w0;
        if (this.s == 5) {
            ArrayList arrayList = new ArrayList(arrayListArr[1]);
            int i = 0;
            while (i < arrayList.size()) {
                if (arrayList.get(i) == null || e0.E0(((juc) arrayList.get(i)).set.id, false)) {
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
        zz6 e0 = zz6.e0(this.currentAccount);
        byte b = this.s;
        e0.E(b);
        if (b == 0) {
            zz6.e0(this.currentAccount).A();
            zz6.e0(this.currentAccount).E(1);
            zz6.e0(this.currentAccount).E(5);
        } else if (b == 6) {
            zz6.e0(this.currentAccount).z();
            ex7.f(this.currentAccount).b(this, ex7.C0);
        }
        ex7.f(this.currentAccount).b(this, ex7.z0);
        ex7.f(this.currentAccount).b(this, ex7.b1);
        ex7.f(this.currentAccount).b(this, ex7.B0);
        ex7.f(this.currentAccount).b(this, ex7.o5);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            ex7.f(this.currentAccount).n(this, ex7.C0);
        }
        ex7.f(this.currentAccount).n(this, ex7.z0);
        ex7.f(this.currentAccount).n(this, ex7.b1);
        ex7.f(this.currentAccount).n(this, ex7.B0);
        ex7.f(this.currentAccount).n(this, ex7.o5);
    }

    @Override
    public final void onResume() {
        super.onResume();
        l8f l8fVar = this.a;
        if (l8fVar != null) {
            l8fVar.j3.O(true);
        }
    }

    public final String p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        String str;
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(mk7.w1(this.currentAccount).S2);
        sb.append("/");
        if (tL_messages_stickerSet.set.emojis) {
            str = "addemoji";
        } else {
            str = "addstickers";
        }
        return String.format(locale, h50.k(sb, str, "/%s"), tL_messages_stickerSet.set.short_name);
    }

    public final void q0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        zz6.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    public final void r0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i;
        zz6 e0 = zz6.e0(this.currentAccount);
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
        final zz6 e0 = zz6.e0(this.currentAccount);
        boolean z3 = true;
        if (i == 1) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        long[] jArr = e0.b0;
        ArrayList[] arrayListArr2 = e0.K;
        int size = arrayList.size();
        ArrayList<oac> arrayList2 = new ArrayList<>(size);
        int i4 = 0;
        while (true) {
            b = this.s;
            if (i4 >= size) {
                break;
            }
            TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) arrayList.get(i4);
            ?? tLObject = new TLObject();
            tLObject.access_hash = stickerSet.access_hash;
            tLObject.id = stickerSet.id;
            arrayList2.add(tLObject);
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
                    if (tL_messages_stickerSet.set.id == tLObject.id) {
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
        long t = zz6.t(arrayListArr3[b]);
        jArr[b] = t;
        e0.O1(b, e0.c0[b], t, arrayListArr3[b]);
        ex7 notificationCenter = e0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z4 ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(ex7.z0, objArr);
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
            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error) {
                final zz6 zz6Var = zz6.this;
                boolean z5 = i6;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i7 = z5 ? 1 : 0;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        zz6 zz6Var2 = zz6.this;
                        boolean z6 = i7;
                        byte b4 = b3;
                        if (z6) {
                            TLObject tLObject3 = tLObject2;
                            if (tLObject3 instanceof vgd) {
                                zz6Var2.E1(stickersActivity, true, b4, (vgd) tLObject3);
                            }
                            zz6Var2.e1(b4, false, false, true, null);
                            return;
                        }
                        zz6Var2.d1(b4, false, true);
                    }
                });
            }
        });
    }

    public final void t0(v6f v6fVar, View view) {
        boolean z;
        boolean z2;
        Object obj = v6fVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (this.x.isEmpty()) {
                ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
                if (arrayList != null && !arrayList.isEmpty()) {
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null && stickerSet.emojis) {
                        ArrayList arrayList2 = new ArrayList();
                        ?? tLObject = new TLObject();
                        TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
                        tLObject.id = stickerSet2.id;
                        tLObject.access_hash = stickerSet2.access_hash;
                        arrayList2.add(tLObject);
                        showDialog(new f24(this, getParentActivity(), getResourceProvider(), arrayList2));
                        return;
                    }
                    showDialog(new meb(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                    return;
                }
                return;
            }
            z0((kdb) view);
            return;
        }
        boolean z3 = obj instanceof juc;
        byte b = this.s;
        boolean z4 = true;
        if (z3) {
            ?? tLObject2 = new TLObject();
            TLRPC.StickerSet stickerSet3 = ((juc) obj).set;
            tLObject2.id = stickerSet3.id;
            tLObject2.access_hash = stickerSet3.access_hash;
            if (b == 5) {
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add(tLObject2);
                showDialog(new f24(this, getParentActivity(), getResourceProvider(), arrayList3));
                return;
            }
            showDialog(new meb(getParentActivity(), this, tLObject2, null, null, null));
            return;
        }
        switch (v6fVar.d) {
            case 1:
            case 8:
                if (b == 5) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList o0 = o0();
                    if (o0 != null) {
                        for (int i = 0; i < o0.size(); i++) {
                            juc jucVar = (juc) o0.get(i);
                            if (jucVar != null && jucVar.set != null) {
                                ?? tLObject3 = new TLObject();
                                TLRPC.StickerSet stickerSet4 = jucVar.set;
                                tLObject3.id = stickerSet4.id;
                                tLObject3.access_hash = stickerSet4.access_hash;
                                arrayList4.add(tLObject3);
                            }
                        }
                    }
                    zz6.e0(this.currentAccount).g1(true, true);
                    showDialog(new f24(this, getParentActivity(), getResourceProvider(), arrayList4));
                    return;
                }
                o4f o4fVar = new o4f(getParentActivity(), this, new y4f(getParentActivity(), new wdb(this), new juc[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                this.c = o4fVar;
                o4fVar.show();
                return;
            case 2:
                presentFragment(new st(b));
                return;
            case 3:
                presentFragment(new StickersActivity(5, null));
                return;
            case 4:
                presentFragment(new re9());
                return;
            case 5:
                h16 K = h16.K(this, view);
                if (apa.C == 0) {
                    z = true;
                } else {
                    z = false;
                }
                K.h(new de(view, (byte) 7), fj6.M0(2131743816, null), z);
                if (apa.C == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.h(new de(view, (byte) 8), fj6.M0(2131743815, null), z2);
                if (apa.C != 2) {
                    z4 = false;
                }
                K.h(new de(view, (byte) 9), fj6.M0(2131743814, null), z4);
                K.c0();
                return;
            case 6:
                apa.P0 = !apa.P0;
                SharedPreferences.Editor edit = mk7.g1().edit();
                edit.putBoolean("allowBigEmoji", apa.P0);
                edit.apply();
                ((tie) view).setChecked(apa.P0);
                return;
            case 7:
                apa.P();
                ((tie) view).setChecked(apa.V);
                return;
            case 9:
                apa.D = !apa.D;
                SharedPreferences.Editor edit2 = mk7.g1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", apa.D);
                edit2.apply();
                ((tie) view).setChecked(apa.D);
                return;
            default:
                return;
        }
    }

    public final void u0(View view) {
        vc4 vc4Var = (vc4) view.getParent();
        juc stickerSet = vc4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        vc4Var.f.a(true, true);
        boolean z = vc4Var.w;
        int i = this.currentAccount;
        if (z) {
            zz6.e0(i).j2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            zz6.e0(i).j2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(View view) {
        kdb kdbVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        juc jucVar;
        juc jucVar2;
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if ((viewGroup.getParent() instanceof kdb) && (stickersSet = (kdbVar = (kdb) viewGroup.getParent()).getStickersSet()) != null && stickersSet.set != null) {
                int i = 0;
                if (kdbVar.H == view) {
                    ArrayList arrayList = getMediaDataController().w0[1];
                    while (true) {
                        if (i < arrayList.size()) {
                            if (stickersSet.set.id == ((juc) arrayList.get(i)).set.id) {
                                jucVar = (juc) arrayList.get(i);
                                break;
                            }
                            i++;
                        } else {
                            jucVar = null;
                            break;
                        }
                    }
                    if (jucVar != null) {
                        Long valueOf = Long.valueOf(jucVar.set.id);
                        ArrayList arrayList2 = this.f;
                        if (!arrayList2.contains(valueOf)) {
                            arrayList2.add(Long.valueOf(jucVar.set.id));
                        } else {
                            return;
                        }
                    }
                    zz6 e0 = zz6.e0(this.currentAccount);
                    Activity parentActivity = getParentActivity();
                    if (jucVar == null) {
                        jucVar2 = stickersSet;
                    } else {
                        jucVar2 = jucVar;
                    }
                    e0.j2(parentActivity, jucVar2, 2, this, false, false);
                } else if (kdbVar.I == view) {
                    zz6.e0(this.currentAccount).j2(getParentActivity(), stickersSet, 0, this, false, true);
                } else if (kdbVar.J == view) {
                    showDialog(new dv8((org.telegram.ui.ActionBar.e) this, 11, false));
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
            noa C0 = noa.C0(this.fragmentView.getContext(), null, sb2, false, sb2);
            C0.m2 = new q8b(this, (byte) 1);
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
                        alertDialog$Builder.a.V = fj6.a0(null, null, 2131751417, fj6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = fj6.a0(null, null, 2131751416, Integer.valueOf(size3));
                        M0 = fj6.M0(2131751521, null);
                    } else {
                        alertDialog$Builder.a.V = fj6.a0(null, null, 2131754095, fj6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = fj6.a0(null, null, 2131754094, Integer.valueOf(size3));
                        M0 = fj6.M0(2131754125, null);
                    }
                    alertDialog$Builder.j(M0, new tg(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    ze zeVar = alertDialog$Builder.a;
                    showDialog(zeVar);
                    if (i == 1 && (textView = (TextView) zeVar.d(-1)) != null) {
                        ane.X(textView, yle.k7, null);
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
                                zz6 e0 = zz6.e0(this.currentAccount);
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
                                    zz6.e0(stickersActivity.currentAccount).j2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                                } else if (i == 2) {
                                    try {
                                        Intent intent = new Intent("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", stickersActivity.p0(tL_messages_stickerSet3));
                                        stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                } else if (i == 3) {
                                    try {
                                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.p0(tL_messages_stickerSet3)));
                                        v41.j(stickersActivity).j();
                                    } catch (Exception e2) {
                                        ug4.g(e2, true);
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
            zz6 e0 = zz6.e0(this.currentAccount);
            long[] jArr = e0.b0;
            ArrayList[] arrayListArr = e0.K;
            byte b = this.s;
            jArr[b] = zz6.t(arrayListArr[b]);
            this.n++;
            o4e o4eVar = new o4e();
            if (b == 1) {
                z = true;
            } else {
                z = false;
            }
            o4eVar.masks = z;
            if (b == 5) {
                z2 = true;
            } else {
                z2 = false;
            }
            o4eVar.emojis = z2;
            int i = 0;
            while (i < this.d.size()) {
                i = zkg.f(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, o4eVar.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(o4eVar, new dra(this, (byte) 4));
            ex7.f(this.currentAccount).k(ex7.z0, Integer.valueOf(b), Boolean.TRUE);
            if (apa.V) {
                apa.P();
                v41.b0(this).I(2131624018, fj6.M0(2131751260, null), fj6.M0(2131751259, null)).j();
                this.a.j3.O(true);
            }
        }
    }

    public final void y0(View view) {
        if (view instanceof nke) {
            nke nkeVar = (nke) view;
            String T = zz6.e0(this.currentAccount).T();
            if (T != null) {
                if (T.startsWith("animated_")) {
                    try {
                        cn m = cn.m(this.currentAccount, Long.parseLong(T.substring(9)), null, 2);
                        m.b(nkeVar.getValueBackupImageView());
                        nkeVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                lsb lsbVar = (lsb) zz6.e0(this.currentAccount).r.get(T);
                if (lsbVar != null) {
                    nkeVar.getValueBackupImageView().getImageReceiver().b0(au5.b(lsbVar.center_icon), "100_100_lastreactframe", bt3.d(lsbVar.static_icon.thumbs, yle.U6, 1.0f, false), "webp", lsbVar, 1);
                }
            }
        }
    }

    public final void z0(kdb kdbVar) {
        TLRPC.TL_messages_stickerSet stickersSet = kdbVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            kdbVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            kdbVar.b(true, true);
        }
        this.a.j3.O(true);
        l0();
    }
}
