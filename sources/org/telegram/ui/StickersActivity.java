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
public class StickersActivity extends org.telegram.ui.ActionBar.e implements uv7 {
    public t4f a;
    private int archivedRow;
    public ih2 b;
    public w0f c;
    public ArrayList d;
    private int dynamicPackOrder;
    public ArrayList e;
    public final ArrayList f;
    private int featuredRow;
    public tta h;
    private int largeEmojiRow;
    public int n;
    public boolean r;
    public final byte s;
    private int suggestRow;
    public ArrayList w;
    public final HashSet x;
    public final zbb y;

    public StickersActivity(int i, ArrayList arrayList) {
        super(null);
        this.f = new ArrayList();
        this.x = new HashSet();
        this.y = new zbb(this, (byte) 0);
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
            Object obj2 = ((d3f) obj).H;
            if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                arrayList2.add((TLRPC.TL_messages_stickerSet) obj2);
            }
        }
        this.d = arrayList2;
        this.r = true;
        Collections.sort(sy6.e0(this.currentAccount).u0(this.s), new a11(this, (byte) 10));
        zbb zbbVar = this.y;
        nm.r(zbbVar);
        nm.i3(zbbVar, 1000L);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.Di));
        hashSet.add(Integer.valueOf(aje.Ei));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.D6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.t8));
        hashSet.add(Integer.valueOf(aje.s8));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        byte b = this.s;
        if (b == 0) {
            this.simpleActionBar.setTitle(ki6.M0(2131744310, null));
        } else if (b == 1) {
            this.simpleActionBar.setTitle(ki6.M0(2131748318, null));
        } else if (b == 5) {
            this.simpleActionBar.setTitle(ki6.M0(2131751119, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 20));
        sta B = this.simpleActionBar.B();
        B.b(2, 2131232378, null, null, nm.M(54.0f), null);
        B.b(0, 2131232066, null, null, nm.M(54.0f), null);
        this.h = B.b(1, 2131232123, null, null, nm.M(54.0f), null);
        if (b == 5 && (arrayList = this.w) != null) {
            this.d = arrayList;
        } else {
            this.d = new ArrayList(gj7.w1(this.currentAccount).x0(sy6.e0(this.currentAccount).u0(b)));
        }
        this.e = o0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t4f t4fVar = new t4f(this, new w7f(this) {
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
                        stickersActivity.n0((ArrayList) obj, (o4f) obj2);
                        return;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        return;
                }
            }
        }, new ccb(this), new ccb(this));
        this.a = t4fVar;
        t4fVar.z1();
        this.a.setFocusable(true);
        this.a.setSectionsDrawBackground(true);
        this.a.setTag(7);
        this.a.N1(new w7f(this) {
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
                        stickersActivity.n0((ArrayList) obj, (o4f) obj2);
                        return;
                    default:
                        ((Integer) obj).getClass();
                        stickersActivity.A0((ArrayList) obj2);
                        return;
                }
            }
        }, false);
        ih2 ih2Var = new ih2(this, (byte) 6, false);
        this.b = ih2Var;
        ih2Var.i1(1);
        this.a.setLayoutManager(this.b);
        frameLayout.addView(this.a, nqh.c(-1.0f, -1));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.z0;
        byte b = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == b) {
                this.f.clear();
            }
            this.a.j3.O(true);
        } else if (i != yv7.B0 && i != yv7.C0) {
            if (i == yv7.b1 && ((Integer) objArr[0]).intValue() == b) {
                this.a.j3.O(true);
            }
        } else {
            this.a.j3.O(true);
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = aje.X5;
        arrayList.add(new eke(this.a, 16, new Class[]{rbb.class, rhe.class, xfe.class}, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.a, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.G6));
        arrayList.add(new eke(this.a, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.H6));
        arrayList.add(new eke(this.a, 8192, new Class[]{rbb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.a, 16384, new Class[]{rbb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.e7));
        w0f w0fVar = this.c;
        if (w0fVar != null) {
            arrayList.addAll(w0fVar.O());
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
                tg4.g(e, true);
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
            this.simpleActionBar.Z(size, N);
            if (!N) {
                this.simpleActionBar.h0();
                this.a.I1(true);
                if (!fna.P && this.s != 5) {
                    fna.P = true;
                    SharedPreferences.Editor edit = gj7.g1().edit();
                    edit.putBoolean("stickersReorderingHintUsed", fna.P);
                    edit.apply();
                    n41.g(this, new aj9(getParentActivity(), ki6.M0(2131744303, null)), 3250).j();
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

    public final void n0(java.util.ArrayList r19, defpackage.o4f r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.StickersActivity.n0(java.util.ArrayList, o4f):void");
    }

    public final ArrayList o0() {
        sy6 e0 = sy6.e0(this.currentAccount);
        ArrayList[] arrayListArr = e0.w0;
        if (this.s == 5) {
            ArrayList arrayList = new ArrayList(arrayListArr[1]);
            int i = 0;
            while (i < arrayList.size()) {
                if (arrayList.get(i) == null || e0.E0(((rrc) arrayList.get(i)).set.id, false)) {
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
        sy6 e0 = sy6.e0(this.currentAccount);
        byte b = this.s;
        e0.E(b);
        if (b == 0) {
            sy6.e0(this.currentAccount).A();
            sy6.e0(this.currentAccount).E(1);
            sy6.e0(this.currentAccount).E(5);
        } else if (b == 6) {
            sy6.e0(this.currentAccount).z();
            yv7.f(this.currentAccount).b(this, yv7.C0);
        }
        yv7.f(this.currentAccount).b(this, yv7.z0);
        yv7.f(this.currentAccount).b(this, yv7.b1);
        yv7.f(this.currentAccount).b(this, yv7.B0);
        yv7.f(this.currentAccount).b(this, yv7.o5);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.s == 6) {
            yv7.f(this.currentAccount).n(this, yv7.C0);
        }
        yv7.f(this.currentAccount).n(this, yv7.z0);
        yv7.f(this.currentAccount).n(this, yv7.b1);
        yv7.f(this.currentAccount).n(this, yv7.B0);
        yv7.f(this.currentAccount).n(this, yv7.o5);
    }

    @Override
    public final void onResume() {
        super.onResume();
        t4f t4fVar = this.a;
        if (t4fVar != null) {
            t4fVar.j3.O(true);
        }
    }

    public final String p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        String str;
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(gj7.w1(this.currentAccount).S2);
        sb.append("/");
        if (tL_messages_stickerSet.set.emojis) {
            str = "addemoji";
        } else {
            str = "addstickers";
        }
        return String.format(locale, h50.k(sb, str, "/%s"), tL_messages_stickerSet.set.short_name);
    }

    public final void q0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        sy6.e0(this.currentAccount).j2(getParentActivity(), tL_messages_stickerSet, 0, this, true, true);
    }

    public final void r0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i;
        sy6 e0 = sy6.e0(this.currentAccount);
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
        final sy6 e0 = sy6.e0(this.currentAccount);
        boolean z3 = true;
        if (i == 1) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        long[] jArr = e0.b0;
        ArrayList[] arrayListArr2 = e0.K;
        int size = arrayList.size();
        ArrayList<x7c> arrayList2 = new ArrayList<>(size);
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
        long t = sy6.t(arrayListArr3[b]);
        jArr[b] = t;
        e0.O1(b, e0.c0[b], t, arrayListArr3[b]);
        yv7 notificationCenter = e0.getNotificationCenter();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(b);
        objArr[z4 ? 1 : 0] = Boolean.TRUE;
        notificationCenter.k(yv7.z0, objArr);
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
                final sy6 sy6Var = sy6.this;
                boolean z5 = i6;
                final StickersActivity stickersActivity = this;
                final byte b3 = b;
                final int i7 = z5 ? 1 : 0;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        sy6 sy6Var2 = sy6.this;
                        boolean z6 = i7;
                        byte b4 = b3;
                        if (z6) {
                            TLObject tLObject3 = tLObject2;
                            if (tLObject3 instanceof bed) {
                                sy6Var2.E1(stickersActivity, true, b4, (bed) tLObject3);
                            }
                            sy6Var2.e1(b4, false, false, true, null);
                            return;
                        }
                        sy6Var2.d1(b4, false, true);
                    }
                });
            }
        });
    }

    public final void t0(d3f d3fVar, View view) {
        boolean z;
        boolean z2;
        Object obj = d3fVar.H;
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
                        showDialog(new e24(this, getParentActivity(), getResourceProvider(), arrayList2));
                        return;
                    }
                    showDialog(new tcb(getParentActivity(), this, null, tL_messages_stickerSet, null, null));
                    return;
                }
                return;
            }
            z0((rbb) view);
            return;
        }
        boolean z3 = obj instanceof rrc;
        byte b = this.s;
        boolean z4 = true;
        if (z3) {
            ?? tLObject2 = new TLObject();
            TLRPC.StickerSet stickerSet3 = ((rrc) obj).set;
            tLObject2.id = stickerSet3.id;
            tLObject2.access_hash = stickerSet3.access_hash;
            if (b == 5) {
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add(tLObject2);
                showDialog(new e24(this, getParentActivity(), getResourceProvider(), arrayList3));
                return;
            }
            showDialog(new tcb(getParentActivity(), this, tLObject2, null, null, null));
            return;
        }
        switch (d3fVar.d) {
            case 1:
            case 8:
                if (b == 5) {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList o0 = o0();
                    if (o0 != null) {
                        for (int i = 0; i < o0.size(); i++) {
                            rrc rrcVar = (rrc) o0.get(i);
                            if (rrcVar != null && rrcVar.set != null) {
                                ?? tLObject3 = new TLObject();
                                TLRPC.StickerSet stickerSet4 = rrcVar.set;
                                tLObject3.id = stickerSet4.id;
                                tLObject3.access_hash = stickerSet4.access_hash;
                                arrayList4.add(tLObject3);
                            }
                        }
                    }
                    sy6.e0(this.currentAccount).g1(true, true);
                    showDialog(new e24(this, getParentActivity(), getResourceProvider(), arrayList4));
                    return;
                }
                w0f w0fVar = new w0f(getParentActivity(), this, new g1f(getParentActivity(), new dcb(this), new rrc[10], new LongSparseArray(), new LongSparseArray(), null, null), null);
                this.c = w0fVar;
                w0fVar.show();
                return;
            case 2:
                presentFragment(new st(b));
                return;
            case 3:
                presentFragment(new StickersActivity(5, null));
                return;
            case 4:
                presentFragment(new zc9());
                return;
            case 5:
                g16 K = g16.K(this, view);
                if (fna.C == 0) {
                    z = true;
                } else {
                    z = false;
                }
                K.h(new de(view, (byte) 7), ki6.M0(2131743850, null), z);
                if (fna.C == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.h(new de(view, (byte) 8), ki6.M0(2131743849, null), z2);
                if (fna.C != 2) {
                    z4 = false;
                }
                K.h(new de(view, (byte) 9), ki6.M0(2131743848, null), z4);
                K.c0();
                return;
            case 6:
                fna.P0 = !fna.P0;
                SharedPreferences.Editor edit = gj7.g1().edit();
                edit.putBoolean("allowBigEmoji", fna.P0);
                edit.apply();
                ((xfe) view).setChecked(fna.P0);
                return;
            case 7:
                fna.P();
                ((xfe) view).setChecked(fna.V);
                return;
            case 9:
                fna.D = !fna.D;
                SharedPreferences.Editor edit2 = gj7.g1().edit();
                edit2.putBoolean("suggestAnimatedEmoji", fna.D);
                edit2.apply();
                ((xfe) view).setChecked(fna.D);
                return;
            default:
                return;
        }
    }

    public final void u0(View view) {
        uc4 uc4Var = (uc4) view.getParent();
        rrc stickerSet = uc4Var.getStickerSet();
        Long valueOf = Long.valueOf(stickerSet.set.id);
        ArrayList arrayList = this.f;
        if (arrayList.contains(valueOf)) {
            return;
        }
        arrayList.add(Long.valueOf(stickerSet.set.id));
        uc4Var.f.a(true, true);
        boolean z = uc4Var.w;
        int i = this.currentAccount;
        if (z) {
            sy6.e0(i).j2(getParentActivity(), stickerSet, 0, this, false, false);
        } else {
            sy6.e0(i).j2(getParentActivity(), stickerSet, 2, this, false, false);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(View view) {
        rbb rbbVar;
        TLRPC.TL_messages_stickerSet stickersSet;
        rrc rrcVar;
        rrc rrcVar2;
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if ((viewGroup.getParent() instanceof rbb) && (stickersSet = (rbbVar = (rbb) viewGroup.getParent()).getStickersSet()) != null && stickersSet.set != null) {
                int i = 0;
                if (rbbVar.H == view) {
                    ArrayList arrayList = getMediaDataController().w0[1];
                    while (true) {
                        if (i < arrayList.size()) {
                            if (stickersSet.set.id == ((rrc) arrayList.get(i)).set.id) {
                                rrcVar = (rrc) arrayList.get(i);
                                break;
                            }
                            i++;
                        } else {
                            rrcVar = null;
                            break;
                        }
                    }
                    if (rrcVar != null) {
                        Long valueOf = Long.valueOf(rrcVar.set.id);
                        ArrayList arrayList2 = this.f;
                        if (!arrayList2.contains(valueOf)) {
                            arrayList2.add(Long.valueOf(rrcVar.set.id));
                        } else {
                            return;
                        }
                    }
                    sy6 e0 = sy6.e0(this.currentAccount);
                    Activity parentActivity = getParentActivity();
                    if (rrcVar == null) {
                        rrcVar2 = stickersSet;
                    } else {
                        rrcVar2 = rrcVar;
                    }
                    e0.j2(parentActivity, rrcVar2, 2, this, false, false);
                } else if (rbbVar.I == view) {
                    sy6.e0(this.currentAccount).j2(getParentActivity(), stickersSet, 0, this, false, true);
                } else if (rbbVar.J == view) {
                    showDialog(new lt8((org.telegram.ui.ActionBar.e) this, 11, false));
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
            rma C0 = rma.C0(this.fragmentView.getContext(), null, sb2, false, sb2);
            C0.m2 = new x6b(this, (byte) 1);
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
                        alertDialog$Builder.a.V = ki6.a0(null, null, 2131751417, ki6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = ki6.a0(null, null, 2131751416, Integer.valueOf(size3));
                        M0 = ki6.M0(2131751521, null);
                    } else {
                        alertDialog$Builder.a.V = ki6.a0(null, null, 2131754095, ki6.G(size3, "StickerSets", new Object[0]));
                        alertDialog$Builder.a.X = ki6.a0(null, null, 2131754094, Integer.valueOf(size3));
                        M0 = ki6.M0(2131754125, null);
                    }
                    alertDialog$Builder.j(M0, new tg(this, arrayList, i, (byte) 17));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    ze zeVar = alertDialog$Builder.a;
                    showDialog(zeVar);
                    if (i == 1 && (textView = (TextView) zeVar.d(-1)) != null) {
                        cke.X(textView, aje.k7, null);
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
                                sy6 e0 = sy6.e0(this.currentAccount);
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
                                    sy6.e0(stickersActivity.currentAccount).j2(stickersActivity.getParentActivity(), tL_messages_stickerSet3, 0, stickersActivity, true, true);
                                } else if (i == 2) {
                                    try {
                                        Intent intent = new Intent("android.intent.action.SEND");
                                        intent.setType("text/plain");
                                        intent.putExtra("android.intent.extra.TEXT", stickersActivity.p0(tL_messages_stickerSet3));
                                        stickersActivity.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744299, null)), 500);
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                } else if (i == 3) {
                                    try {
                                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stickersActivity.p0(tL_messages_stickerSet3)));
                                        u41.j(stickersActivity).j();
                                    } catch (Exception e2) {
                                        tg4.g(e2, true);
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
            sy6 e0 = sy6.e0(this.currentAccount);
            long[] jArr = e0.b0;
            ArrayList[] arrayListArr = e0.K;
            byte b = this.s;
            jArr[b] = sy6.t(arrayListArr[b]);
            this.n++;
            r1e r1eVar = new r1e();
            if (b == 1) {
                z = true;
            } else {
                z = false;
            }
            r1eVar.masks = z;
            if (b == 5) {
                z2 = true;
            } else {
                z2 = false;
            }
            r1eVar.emojis = z2;
            int i = 0;
            while (i < this.d.size()) {
                i = fhg.f(i, 1, ((TLRPC.TL_messages_stickerSet) this.d.get(i)).set.id, r1eVar.order);
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(r1eVar, new kpa(this, (byte) 4));
            yv7.f(this.currentAccount).k(yv7.z0, Integer.valueOf(b), Boolean.TRUE);
            if (fna.V) {
                fna.P();
                u41.b0(this).I(2131624018, ki6.M0(2131751260, null), ki6.M0(2131751259, null)).j();
                this.a.j3.O(true);
            }
        }
    }

    public final void y0(View view) {
        if (view instanceof rhe) {
            rhe rheVar = (rhe) view;
            String T = sy6.e0(this.currentAccount).T();
            if (T != null) {
                if (T.startsWith("animated_")) {
                    try {
                        cn m = cn.m(this.currentAccount, Long.parseLong(T.substring(9)), null, 2);
                        m.b(rheVar.getValueBackupImageView());
                        rheVar.getValueBackupImageView().setImageDrawable(m);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                dqb dqbVar = (dqb) sy6.e0(this.currentAccount).r.get(T);
                if (dqbVar != null) {
                    rheVar.getValueBackupImageView().getImageReceiver().b0(yt5.b(dqbVar.center_icon), "100_100_lastreactframe", at3.d(dqbVar.static_icon.thumbs, aje.U6, 1.0f, false), "webp", dqbVar, 1);
                }
            }
        }
    }

    public final void z0(rbb rbbVar) {
        TLRPC.TL_messages_stickerSet stickersSet = rbbVar.getStickersSet();
        if (stickersSet == null) {
            return;
        }
        Long valueOf = Long.valueOf(stickersSet.set.id);
        HashSet hashSet = this.x;
        if (hashSet.contains(valueOf)) {
            hashSet.remove(Long.valueOf(stickersSet.set.id));
            rbbVar.b(false, true);
        } else {
            hashSet.add(Long.valueOf(stickersSet.set.id));
            rbbVar.b(true, true);
        }
        this.a.j3.O(true);
        l0();
    }
}
