package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuffColorFilter;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public class xy3 extends nx0 implements hq7 {
    public static Pattern P1;
    public m8 A1;
    public final boolean B1;
    public boolean C1;
    public float D1;
    public int E1;
    public int F1;
    public final mm G1;
    public final iy3 H1;
    public int I1;
    public boolean J1;
    public long K1;
    public ValueAnimator L1;
    public boolean M1;
    public PorterDuffColorFilter N1;
    public int O1;
    public LongSparseArray l1;
    public final e m1;
    public final a72 n1;
    public final jy3 o1;
    public final py3 p1;
    public final hw q1;
    public ny3 r1;
    public final View s1;
    public final FrameLayout t1;
    public final TextView u1;
    public final TextView v1;
    public final zn8 w1;
    public final u75 x1;
    public final my6 y1;
    public final mi2 z1;

    public xy3(org.telegram.ui.ActionBar.e r21, android.content.Context r22, defpackage.trb r23, java.util.ArrayList r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy3.<init>(org.telegram.ui.ActionBar.e, android.content.Context, trb, java.util.ArrayList):void");
    }

    public static void F0(final e eVar, TLObject tLObject, final boolean z, final jp2 jp2Var, final xw3 xw3Var) {
        int currentAccount;
        final View fragmentView;
        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = wec.t0;
            fragmentView = null;
        } else {
            currentAccount = eVar.getCurrentAccount();
            fragmentView = eVar.getFragmentView();
        }
        final int i = currentAccount;
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null) {
                stickerSet = tL_messages_stickerSet.set;
            } else if (tLObject instanceof TLRPC.StickerSet) {
                stickerSet = (TLRPC.StickerSet) tLObject;
            }
            final TLRPC.StickerSet stickerSet2 = stickerSet;
            if (stickerSet2 != null) {
                Runnable runnable = (Runnable) qu6.d0(i).U.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (jp2Var != null) {
                        jp2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_messages_installStickerSet.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_installStickerSet, new RequestDelegate() {
                    @Override
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final jp2 jp2Var2 = jp2Var;
                        final xw3 xw3Var2 = xw3Var;
                        hl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                int i3;
                                TLObject tLObject3;
                                TLObject tLObject4 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                if (stickerSet4.masks) {
                                    i3 = 1;
                                } else if (stickerSet4.emojis) {
                                    i3 = 5;
                                } else {
                                    i3 = 0;
                                }
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                jp2 jp2Var3 = jp2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject5 = tL_messages_stickerSet2;
                                            if (tLObject5 == null) {
                                                tLObject3 = stickerSet4;
                                            } else {
                                                tLObject3 = tLObject5;
                                            }
                                            w21.g(eVar3, new h7b(context, tLObject3, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject4 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            qu6.d0(i4).D1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject4);
                                        }
                                        if (jp2Var3 != null) {
                                            jp2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), xd6.M0(2131751062, null), 0).show();
                                        if (jp2Var3 != null) {
                                            jp2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (jp2Var3 != null) {
                                        jp2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                }
                                qu6.d0(i4).d1(i3, false, true, false, new lk3(xw3Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final int E0() {
        if (this.b == null) {
            return 0;
        }
        hw hwVar = this.q1;
        if (hwVar != null && hwVar.getChildCount() >= 1) {
            View childAt = hwVar.getChildAt(0);
            a72 a72Var = this.n1;
            if (childAt != a72Var) {
                return this.b.getPaddingTop();
            }
            return a72Var.getBottom() + ((int) hwVar.getY());
        }
        return this.b.getPaddingTop();
    }

    public final void I0() {
        e eVar = this.m1;
        if (eVar != null) {
            new io8(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).t0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void J0() {
        ArrayList arrayList;
        boolean z;
        int i;
        TLRPC.StickerSet stickerSet;
        if (this.t1 == null) {
            return;
        }
        jy3 jy3Var = this.o1;
        if (jy3Var.b == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(jy3Var.b);
        }
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == null) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        qu6 d0 = qu6.d0(this.a);
        final ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null) {
                if (!d0.D0(stickerSet.id, true)) {
                    arrayList3.add(tL_messages_stickerSet);
                } else {
                    arrayList2.add(tL_messages_stickerSet);
                }
            }
        }
        final ArrayList arrayList4 = new ArrayList(arrayList3);
        if (jy3Var.a != null && arrayList.size() == jy3Var.a.size()) {
            z = true;
        } else {
            z = false;
        }
        int i4 = 2;
        if (!this.M1 && z && this.L1 == null) {
            this.L1 = ValueAnimator.ofFloat(this.D1, 1.0f);
            this.b.getY();
            this.L1.addUpdateListener(new dz1(this, (byte) 19));
            this.L1.setDuration(250L);
            this.L1.setInterpolator(v43.h);
            this.L1.start();
        }
        this.M1 = z;
        hw hwVar = this.q1;
        if (!z) {
            hwVar.setAlpha(0.0f);
        } else if (this.I1 >= 0) {
            int K0 = this.x1.K0();
            int E = this.r1.E(this.I1);
            if (Math.abs(K0 - E) > 54) {
                if (K0 < E) {
                    i = 0;
                } else {
                    i = 1;
                }
                my6 my6Var = this.y1;
                my6Var.b = i;
                my6Var.k(E, (hl.q.y / 2) - hl.M(170.0f), false, false);
            } else {
                hwVar.B0(E);
            }
            this.E1 = this.r1.E(this.I1);
            ny3 ny3Var = this.r1;
            int i5 = this.I1;
            xy3 xy3Var = ny3Var.c;
            boolean z2 = xy3Var.C1;
            jy3 jy3Var2 = xy3Var.o1;
            if (!z2) {
                i4 = 1;
            }
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = jy3Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (jy3Var2.c.length > 1) {
                    size = Math.min(xy3Var.x1.J << 1, size);
                }
                if (i6 == i5) {
                    i4 = i4 + size + 1;
                    break;
                } else {
                    i4 += size + 2;
                    i6++;
                }
            }
            this.F1 = i4;
            this.G1.e(true, 1.0f);
            hwVar.invalidate();
            this.I1 = -1;
        }
        boolean z3 = this.M1;
        zn8 zn8Var = this.w1;
        TextView textView = this.u1;
        TextView textView2 = this.v1;
        if (z3 && !this.B1) {
            zn8Var.setVisibility(4);
            if (arrayList4.size() > 0) {
                textView.setVisibility(0);
                textView2.setVisibility(8);
                if (arrayList4.size() == 1) {
                    textView.setText(xd6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
                } else {
                    textView.setText(xd6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
                }
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final xy3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        jp2 jp2Var;
                        boolean z5;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                        int i7;
                        int i8;
                        boolean z6;
                        byte b = r3;
                        xy3 xy3Var2 = this.b;
                        int i9 = 0;
                        boolean z7 = true;
                        switch (b) {
                            case 0:
                                ArrayList arrayList5 = arrayList4;
                                int size2 = arrayList5.size();
                                int[] iArr = new int[2];
                                while (i9 < arrayList5.size()) {
                                    e eVar = xy3Var2.m1;
                                    TLObject tLObject = (TLObject) arrayList5.get(i9);
                                    if (size2 == 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (size2 > 1) {
                                        jp2Var = new jp2(xy3Var2, iArr, size2, arrayList5);
                                    } else {
                                        jp2Var = null;
                                    }
                                    xy3.F0(eVar, tLObject, z4, jp2Var, null);
                                    i9++;
                                }
                                xy3Var2.G0(true);
                                if (size2 <= 1) {
                                    xy3Var2.dismiss();
                                    return;
                                }
                                return;
                            default:
                                xy3Var2.dismiss();
                                e eVar2 = xy3Var2.m1;
                                ArrayList arrayList6 = arrayList4;
                                if (eVar2 != null) {
                                    qu6 d02 = qu6.d0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = d02.H;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) b00.g(1, arrayList6)) != null) {
                                        TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                                        if (stickerSet2.masks) {
                                            i7 = 1;
                                        } else if (stickerSet2.emojis) {
                                            i7 = 5;
                                        } else {
                                            i7 = 0;
                                        }
                                        for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                                            ((TLRPC.TL_messages_stickerSet) arrayList6.get(i10)).set.archived = false;
                                        }
                                        ?? r7 = new int[arrayList6.size()];
                                        int i11 = 0;
                                        while (i11 < arrayListArr2[i7].size()) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayListArr2[i7].get(i11);
                                            int i12 = i9;
                                            while (true) {
                                                if (i12 < arrayList6.size()) {
                                                    i8 = i9;
                                                    z6 = z7;
                                                    if (tL_messages_stickerSet3.set.id == ((TLRPC.TL_messages_stickerSet) arrayList6.get(i12)).set.id) {
                                                        r7[i12] = i11;
                                                        arrayListArr2[i7].remove(i11);
                                                        d02.J.l(tL_messages_stickerSet3.set.id);
                                                        d02.K.l(tL_messages_stickerSet3.set.id);
                                                        d02.O.remove(tL_messages_stickerSet3.set.short_name);
                                                    } else {
                                                        i12++;
                                                        i9 = i8;
                                                        z7 = z6;
                                                    }
                                                } else {
                                                    i8 = i9;
                                                    z6 = z7;
                                                }
                                            }
                                            i11++;
                                            i9 = i8;
                                            z7 = z6;
                                        }
                                        boolean z8 = i9;
                                        int i13 = z7;
                                        ArrayList arrayList7 = arrayListArr2[i7];
                                        int i14 = d02.Z[i7];
                                        long[] jArr = d02.Y;
                                        int i15 = i7;
                                        long s = qu6.s(arrayList7);
                                        jArr[i15] = s;
                                        d02.N1(i15, i14, s, arrayList7);
                                        lq7 notificationCenter = d02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i15);
                                        objArr[i13] = Boolean.TRUE;
                                        notificationCenter.k(61, objArr);
                                        for (int i16 = z8 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                            d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                        }
                                        h7b h7bVar = new h7b(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r15 = new boolean[i13];
                                        u21 u21Var = new u21(null, context, z8);
                                        u21Var.b = new of6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                        u21Var.c = new fu2(d02, (boolean[]) r15, arrayList6, context, eVar2, i15);
                                        h7bVar.setButton(u21Var);
                                        for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                            d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new hb6(u21Var, (byte) 17));
                                        }
                                        w21.g(eVar2, h7bVar, 2750).j();
                                    }
                                } else {
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                        Context context2 = xy3Var2.getContext();
                                        if (i18 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            qu6.d0(wec.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                xy3Var2.G0(false);
                                return;
                        }
                    }
                });
                L0(true);
                return;
            } else if (arrayList2.size() > 0) {
                textView.setVisibility(8);
                textView2.setVisibility(0);
                if (arrayList2.size() == 1) {
                    textView2.setText(xd6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
                } else {
                    textView2.setText(xd6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
                }
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final xy3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        jp2 jp2Var;
                        boolean z5;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                        int i7;
                        int i8;
                        boolean z6;
                        byte b = r3;
                        xy3 xy3Var2 = this.b;
                        int i9 = 0;
                        boolean z7 = true;
                        switch (b) {
                            case 0:
                                ArrayList arrayList5 = arrayList2;
                                int size2 = arrayList5.size();
                                int[] iArr = new int[2];
                                while (i9 < arrayList5.size()) {
                                    e eVar = xy3Var2.m1;
                                    TLObject tLObject = (TLObject) arrayList5.get(i9);
                                    if (size2 == 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (size2 > 1) {
                                        jp2Var = new jp2(xy3Var2, iArr, size2, arrayList5);
                                    } else {
                                        jp2Var = null;
                                    }
                                    xy3.F0(eVar, tLObject, z4, jp2Var, null);
                                    i9++;
                                }
                                xy3Var2.G0(true);
                                if (size2 <= 1) {
                                    xy3Var2.dismiss();
                                    return;
                                }
                                return;
                            default:
                                xy3Var2.dismiss();
                                e eVar2 = xy3Var2.m1;
                                ArrayList arrayList6 = arrayList2;
                                if (eVar2 != null) {
                                    qu6 d02 = qu6.d0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = d02.H;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) b00.g(1, arrayList6)) != null) {
                                        TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                                        if (stickerSet2.masks) {
                                            i7 = 1;
                                        } else if (stickerSet2.emojis) {
                                            i7 = 5;
                                        } else {
                                            i7 = 0;
                                        }
                                        for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                                            ((TLRPC.TL_messages_stickerSet) arrayList6.get(i10)).set.archived = false;
                                        }
                                        ?? r7 = new int[arrayList6.size()];
                                        int i11 = 0;
                                        while (i11 < arrayListArr2[i7].size()) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayListArr2[i7].get(i11);
                                            int i12 = i9;
                                            while (true) {
                                                if (i12 < arrayList6.size()) {
                                                    i8 = i9;
                                                    z6 = z7;
                                                    if (tL_messages_stickerSet3.set.id == ((TLRPC.TL_messages_stickerSet) arrayList6.get(i12)).set.id) {
                                                        r7[i12] = i11;
                                                        arrayListArr2[i7].remove(i11);
                                                        d02.J.l(tL_messages_stickerSet3.set.id);
                                                        d02.K.l(tL_messages_stickerSet3.set.id);
                                                        d02.O.remove(tL_messages_stickerSet3.set.short_name);
                                                    } else {
                                                        i12++;
                                                        i9 = i8;
                                                        z7 = z6;
                                                    }
                                                } else {
                                                    i8 = i9;
                                                    z6 = z7;
                                                }
                                            }
                                            i11++;
                                            i9 = i8;
                                            z7 = z6;
                                        }
                                        boolean z8 = i9;
                                        int i13 = z7;
                                        ArrayList arrayList7 = arrayListArr2[i7];
                                        int i14 = d02.Z[i7];
                                        long[] jArr = d02.Y;
                                        int i15 = i7;
                                        long s = qu6.s(arrayList7);
                                        jArr[i15] = s;
                                        d02.N1(i15, i14, s, arrayList7);
                                        lq7 notificationCenter = d02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i15);
                                        objArr[i13] = Boolean.TRUE;
                                        notificationCenter.k(61, objArr);
                                        for (int i16 = z8 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                            d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                        }
                                        h7b h7bVar = new h7b(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r15 = new boolean[i13];
                                        u21 u21Var = new u21(null, context, z8);
                                        u21Var.b = new of6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                        u21Var.c = new fu2(d02, (boolean[]) r15, arrayList6, context, eVar2, i15);
                                        h7bVar.setButton(u21Var);
                                        for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                            d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new hb6(u21Var, (byte) 17));
                                        }
                                        w21.g(eVar2, h7bVar, 2750).j();
                                    }
                                } else {
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                        Context context2 = xy3Var2.getContext();
                                        if (i18 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            qu6.d0(wec.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                xy3Var2.G0(false);
                                return;
                        }
                    }
                });
                L0(true);
                return;
            } else {
                textView.setVisibility(8);
                textView2.setVisibility(8);
                L0(false);
                return;
            }
        }
        zn8Var.setVisibility(8);
        textView.setVisibility(8);
        textView2.setVisibility(8);
        L0(false);
    }

    public final void K0(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (hl.B(xrb.v0(xrb.h5, this.J0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (hl.B(xrb.v(xrb.v0(xrb.s8, this.J0), 855638016)) > 0.721f) {
            z3 = true;
        }
        if (!z) {
            z2 = z3;
        }
        hl.m3(this, z2);
    }

    public final void L0(boolean z) {
        boolean z2;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        float f4;
        int i = 0;
        if (!this.J1 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.v1.getVisibility() == 0) {
            i = hl.M(19.0f);
        }
        float f5 = i;
        boolean z3 = this.B1;
        hw hwVar = this.q1;
        FrameLayout frameLayout = this.t1;
        View view = this.s1;
        float f6 = 1.0f;
        float f7 = 0.0f;
        if (z2) {
            ViewPropertyAnimator animate = frameLayout.animate();
            if (z) {
                M2 = f5;
            } else {
                M2 = hl.M(16.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M2);
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator duration = translationY.alpha(f3).setDuration(250L);
            v43 v43Var = v43.h;
            duration.setInterpolator(v43Var).start();
            ViewPropertyAnimator animate2 = view.animate();
            if (z) {
                f4 = -(hl.M(68.0f) - f5);
            } else {
                f4 = 0.0f;
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(f4);
            if (!z) {
                f6 = 0.0f;
            }
            translationY2.alpha(f6).setDuration(250L).setInterpolator(v43Var).start();
            ViewPropertyAnimator animate3 = hwVar.animate();
            if (!z3 && !z) {
                f7 = hl.M(68.0f) - f5;
            }
            animate3.translationY(f7).setDuration(250L).setInterpolator(v43Var).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            frameLayout.setAlpha(f);
            if (z) {
                M = f5;
            } else {
                M = hl.M(16.0f);
            }
            frameLayout.setTranslationY(M);
            if (!z) {
                f6 = 0.0f;
            }
            view.setAlpha(f6);
            if (z) {
                f2 = -(hl.M(68.0f) - f5);
            } else {
                f2 = 0.0f;
            }
            view.setTranslationY(f2);
            if (!z3 && !z) {
                f7 = hl.M(68.0f) - f5;
            }
            hwVar.setTranslationY(f7);
        }
        this.J1 = z;
    }

    @Override
    public final int P() {
        int measuredHeight;
        int i = 0;
        hw hwVar = this.q1;
        if (hwVar == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = hwVar.getMeasuredHeight();
        }
        int E0 = measuredHeight - E0();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            i = viewGroup.getPaddingTop();
        }
        return hl.M(8.0f) + E0 + i + hl.n;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ty3 ty3Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i == lq7.x0) {
            int i3 = 0;
            while (true) {
                hw hwVar = this.q1;
                if (i3 < hwVar.getChildCount()) {
                    View childAt = hwVar.getChildAt(i3);
                    if ((childAt instanceof ty3) && (tL_messages_stickerSet = (ty3Var = (ty3) childAt).r) != null && tL_messages_stickerSet.set != null) {
                        ty3Var.a(qu6.d0(this.a).D0(ty3Var.r.set.id, true), true);
                    }
                    i3++;
                } else {
                    J0();
                    return;
                }
            }
        }
    }

    @Override
    public void dismiss() {
        py3 py3Var = this.p1;
        if (py3Var != null && py3Var.x) {
            py3Var.x = false;
            py3Var.invalidate();
        }
        super.dismiss();
        jy3 jy3Var = this.o1;
        if (jy3Var != null) {
            lq7.f(jy3Var.d).n(jy3Var, lq7.B0);
        }
        lq7.e().k(lq7.k1, 4);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.a).b(this, lq7.x0);
    }

    @Override
    public final void onBackPressed() {
        if (cx2.e().E) {
            cx2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.a).n(this, lq7.x0);
    }

    @Override
    public final void q0() {
        Boolean bool;
        try {
            super.q0();
            mi2 mi2Var = this.z1;
            if (mi2Var != null) {
                mi2Var.b(xrb.v0(xrb.Fi, this.J0));
            }
            py3 py3Var = this.p1;
            if (py3Var != null && (bool = py3Var.c) != null) {
                K0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void show() {
        int currentAccount;
        TLRPC.StickerSet stickerSet;
        pr1 pr1Var;
        super.show();
        ny3 ny3Var = new ny3(this);
        this.r1 = ny3Var;
        this.q1.setAdapter(ny3Var);
        lq7.e().k(lq7.j1, 4);
        jy3 jy3Var = this.o1;
        if (!jy3Var.e) {
            jy3Var.e = true;
            xy3 xy3Var = jy3Var.f;
            int i = jy3Var.d;
            jy3Var.b = new ArrayList(jy3Var.a.size());
            jy3Var.c = new ArrayList[jy3Var.a.size()];
            lq7.f(i).b(jy3Var, 65);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < jy3Var.c.length) {
                    TLRPC.TL_messages_stickerSet m0 = qu6.d0(i).m0((TLRPC.InputStickerSet) jy3Var.a.get(i2), null, false, false, new ux1(jy3Var, zArr, (byte) 16));
                    if (jy3Var.c.length == 1 && m0 != null && (stickerSet = m0.set) != null && !stickerSet.emojis) {
                        hl.d3(new uy3(jy3Var, (byte) 0));
                        Context context = xy3Var.getContext();
                        e eVar = xy3Var.m1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) jy3Var.a.get(i2);
                        e eVar2 = xy3Var.m1;
                        if (eVar2 instanceof cv1) {
                            pr1Var = ((cv1) eVar2).a0;
                        } else {
                            pr1Var = null;
                        }
                        new p8b(context, eVar, inputStickerSet, null, pr1Var, xy3Var.J0).show();
                    } else {
                        jy3Var.b.add(m0);
                        jy3Var.a(i2, m0);
                        i2++;
                    }
                } else {
                    xy3 xy3Var2 = jy3Var.h;
                    xy3Var2.J0();
                    hw hwVar = xy3Var2.q1;
                    if (hwVar != null && hwVar.getAdapter() != null) {
                        hwVar.getAdapter().f();
                    }
                }
            }
        }
        J0();
        e eVar3 = this.m1;
        if (eVar3 == null) {
            currentAccount = wec.t0;
        } else {
            currentAccount = eVar3.getCurrentAccount();
        }
        qu6.d0(currentAccount).D(5);
    }

    public void G0(boolean z) {
    }

    public void H0() {
    }
}
