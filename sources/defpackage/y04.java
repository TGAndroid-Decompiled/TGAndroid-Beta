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
public class y04 extends vy0 implements zu7 {
    public static Pattern L1;
    public int A1;
    public int B1;
    public final gn C1;
    public final j04 D1;
    public int E1;
    public boolean F1;
    public long G1;
    public ValueAnimator H1;
    public boolean I1;
    public PorterDuffColorFilter J1;
    public int K1;
    public LongSparseArray h1;
    public final e i1;
    public final q82 j1;
    public final k04 k1;
    public final q04 l1;
    public final ex m1;
    public o04 n1;
    public final View o1;
    public final FrameLayout p1;
    public final TextView q1;
    public final TextView r1;
    public final ps8 s1;
    public final gb5 t1;
    public final z17 u1;
    public final bk2 v1;
    public o8 w1;
    public final boolean x1;
    public boolean y1;
    public float z1;

    public y04(org.telegram.ui.ActionBar.e r21, android.content.Context r22, defpackage.iwb r23, java.util.ArrayList r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y04.<init>(org.telegram.ui.ActionBar.e, android.content.Context, iwb, java.util.ArrayList):void");
    }

    public static void z0(final e eVar, TLObject tLObject, final boolean z, final zq2 zq2Var, final ux3 ux3Var) {
        int currentAccount;
        final View fragmentView;
        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = njc.t0;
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
                Runnable runnable = (Runnable) dy6.d0(i).U.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (zq2Var != null) {
                        zq2Var.a(Boolean.TRUE);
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
                        final zq2 zq2Var2 = zq2Var;
                        final ux3 ux3Var2 = ux3Var;
                        bm.f3(new Runnable() {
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
                                zq2 zq2Var3 = zq2Var2;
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
                                            e41.g(eVar3, new xbb(context, tLObject3, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject4 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            dy6.d0(i4).D1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject4);
                                        }
                                        if (zq2Var3 != null) {
                                            zq2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), kh6.M0(2131751063, null), 0).show();
                                        if (zq2Var3 != null) {
                                            zq2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (zq2Var3 != null) {
                                        zq2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    mf4.g(e, true);
                                }
                                dy6.d0(i4).d1(i3, false, true, false, new gm3(ux3Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void C0() {
        e eVar = this.i1;
        if (eVar != null) {
            new ys8(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).t0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void D0() {
        ArrayList arrayList;
        boolean z;
        int i;
        TLRPC.StickerSet stickerSet;
        if (this.p1 == null) {
            return;
        }
        k04 k04Var = this.k1;
        if (k04Var.b == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(k04Var.b);
        }
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == null) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        dy6 d0 = dy6.d0(this.a);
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
        if (k04Var.a != null && arrayList.size() == k04Var.a.size()) {
            z = true;
        } else {
            z = false;
        }
        int i4 = 2;
        if (!this.I1 && z && this.H1 == null) {
            this.H1 = ValueAnimator.ofFloat(this.z1, 1.0f);
            this.b.getY();
            this.H1.addUpdateListener(new eq1(this, (byte) 23));
            this.H1.setDuration(250L);
            this.H1.setInterpolator(t63.h);
            this.H1.start();
        }
        this.I1 = z;
        ex exVar = this.m1;
        if (!z) {
            exVar.setAlpha(0.0f);
        } else if (this.E1 >= 0) {
            int K0 = this.t1.K0();
            int E = this.n1.E(this.E1);
            if (Math.abs(K0 - E) > 54) {
                if (K0 < E) {
                    i = 0;
                } else {
                    i = 1;
                }
                z17 z17Var = this.u1;
                z17Var.b = i;
                z17Var.n(E, (bm.q.y / 2) - bm.M(170.0f), false, false);
            } else {
                exVar.C0(E);
            }
            this.A1 = this.n1.E(this.E1);
            o04 o04Var = this.n1;
            int i5 = this.E1;
            y04 y04Var = o04Var.c;
            boolean z2 = y04Var.y1;
            k04 k04Var2 = y04Var.k1;
            if (!z2) {
                i4 = 1;
            }
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = k04Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (k04Var2.c.length > 1) {
                    size = Math.min(y04Var.t1.J << 1, size);
                }
                if (i6 == i5) {
                    i4 = i4 + size + 1;
                    break;
                } else {
                    i4 += size + 2;
                    i6++;
                }
            }
            this.B1 = i4;
            this.C1.e(true, 1.0f);
            exVar.invalidate();
            this.E1 = -1;
        }
        boolean z3 = this.I1;
        ps8 ps8Var = this.s1;
        TextView textView = this.q1;
        TextView textView2 = this.r1;
        if (z3 && !this.x1) {
            ps8Var.setVisibility(4);
            if (arrayList4.size() > 0) {
                textView.setVisibility(0);
                textView2.setVisibility(8);
                if (arrayList4.size() == 1) {
                    textView.setText(kh6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
                } else {
                    textView.setText(kh6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
                }
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final y04 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        zq2 zq2Var;
                        boolean z5;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                        int i7;
                        int i8;
                        boolean z6;
                        byte b = r3;
                        y04 y04Var2 = this.b;
                        int i9 = 0;
                        boolean z7 = true;
                        switch (b) {
                            case 0:
                                ArrayList arrayList5 = arrayList4;
                                int size2 = arrayList5.size();
                                int[] iArr = new int[2];
                                while (i9 < arrayList5.size()) {
                                    e eVar = y04Var2.i1;
                                    TLObject tLObject = (TLObject) arrayList5.get(i9);
                                    if (size2 == 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (size2 > 1) {
                                        zq2Var = new zq2(y04Var2, iArr, size2, arrayList5);
                                    } else {
                                        zq2Var = null;
                                    }
                                    y04.z0(eVar, tLObject, z4, zq2Var, null);
                                    i9++;
                                }
                                y04Var2.A0(true);
                                if (size2 <= 1) {
                                    y04Var2.dismiss();
                                    return;
                                }
                                return;
                            default:
                                y04Var2.dismiss();
                                e eVar2 = y04Var2.i1;
                                ArrayList arrayList6 = arrayList4;
                                if (eVar2 != null) {
                                    dy6 d02 = dy6.d0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = d02.H;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) k10.g(1, arrayList6)) != null) {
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
                                        long s = dy6.s(arrayList7);
                                        jArr[i15] = s;
                                        d02.N1(i15, i14, s, arrayList7);
                                        dv7 notificationCenter = d02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i15);
                                        objArr[i13] = Boolean.TRUE;
                                        notificationCenter.k(63, objArr);
                                        for (int i16 = z8 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                            d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                        }
                                        xbb xbbVar = new xbb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r15 = new boolean[i13];
                                        c41 c41Var = new c41(null, context, z8);
                                        c41Var.b = new bj6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                        c41Var.c = new cw2(d02, (boolean[]) r15, arrayList6, context, eVar2, i15);
                                        xbbVar.setButton(c41Var);
                                        for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                            d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new l66(c41Var, (byte) 24));
                                        }
                                        e41.g(eVar2, xbbVar, 2750).j();
                                    }
                                } else {
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                        Context context2 = y04Var2.getContext();
                                        if (i18 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            dy6.d0(njc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                y04Var2.A0(false);
                                return;
                        }
                    }
                });
                F0(true);
                return;
            } else if (arrayList2.size() > 0) {
                textView.setVisibility(8);
                textView2.setVisibility(0);
                if (arrayList2.size() == 1) {
                    textView2.setText(kh6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
                } else {
                    textView2.setText(kh6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
                }
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final y04 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        zq2 zq2Var;
                        boolean z5;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                        int i7;
                        int i8;
                        boolean z6;
                        byte b = r3;
                        y04 y04Var2 = this.b;
                        int i9 = 0;
                        boolean z7 = true;
                        switch (b) {
                            case 0:
                                ArrayList arrayList5 = arrayList2;
                                int size2 = arrayList5.size();
                                int[] iArr = new int[2];
                                while (i9 < arrayList5.size()) {
                                    e eVar = y04Var2.i1;
                                    TLObject tLObject = (TLObject) arrayList5.get(i9);
                                    if (size2 == 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (size2 > 1) {
                                        zq2Var = new zq2(y04Var2, iArr, size2, arrayList5);
                                    } else {
                                        zq2Var = null;
                                    }
                                    y04.z0(eVar, tLObject, z4, zq2Var, null);
                                    i9++;
                                }
                                y04Var2.A0(true);
                                if (size2 <= 1) {
                                    y04Var2.dismiss();
                                    return;
                                }
                                return;
                            default:
                                y04Var2.dismiss();
                                e eVar2 = y04Var2.i1;
                                ArrayList arrayList6 = arrayList2;
                                if (eVar2 != null) {
                                    dy6 d02 = dy6.d0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = d02.H;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) k10.g(1, arrayList6)) != null) {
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
                                        long s = dy6.s(arrayList7);
                                        jArr[i15] = s;
                                        d02.N1(i15, i14, s, arrayList7);
                                        dv7 notificationCenter = d02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i15);
                                        objArr[i13] = Boolean.TRUE;
                                        notificationCenter.k(63, objArr);
                                        for (int i16 = z8 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                            d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                        }
                                        xbb xbbVar = new xbb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r15 = new boolean[i13];
                                        c41 c41Var = new c41(null, context, z8);
                                        c41Var.b = new bj6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                        c41Var.c = new cw2(d02, (boolean[]) r15, arrayList6, context, eVar2, i15);
                                        xbbVar.setButton(c41Var);
                                        for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                            d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new l66(c41Var, (byte) 24));
                                        }
                                        e41.g(eVar2, xbbVar, 2750).j();
                                    }
                                } else {
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                        Context context2 = y04Var2.getContext();
                                        if (i18 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            dy6.d0(njc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                y04Var2.A0(false);
                                return;
                        }
                    }
                });
                F0(true);
                return;
            } else {
                textView.setVisibility(8);
                textView2.setVisibility(8);
                F0(false);
                return;
            }
        }
        ps8Var.setVisibility(8);
        textView.setVisibility(8);
        textView2.setVisibility(8);
        F0(false);
    }

    public final void E0(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (bm.B(nwb.w0(nwb.h5, this.H0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (bm.B(nwb.v(nwb.w0(nwb.s8, this.H0), 855638016)) > 0.721f) {
            z3 = true;
        }
        if (!z) {
            z2 = z3;
        }
        bm.o3(this, z2);
    }

    public final void F0(boolean z) {
        boolean z2;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        float f4;
        int i = 0;
        if (!this.F1 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.r1.getVisibility() == 0) {
            i = bm.M(19.0f);
        }
        float f5 = i;
        boolean z3 = this.x1;
        ex exVar = this.m1;
        FrameLayout frameLayout = this.p1;
        View view = this.o1;
        float f6 = 1.0f;
        float f7 = 0.0f;
        if (z2) {
            ViewPropertyAnimator animate = frameLayout.animate();
            if (z) {
                M2 = f5;
            } else {
                M2 = bm.M(16.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M2);
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator duration = translationY.alpha(f3).setDuration(250L);
            t63 t63Var = t63.h;
            duration.setInterpolator(t63Var).start();
            ViewPropertyAnimator animate2 = view.animate();
            if (z) {
                f4 = -(bm.M(68.0f) - f5);
            } else {
                f4 = 0.0f;
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(f4);
            if (!z) {
                f6 = 0.0f;
            }
            translationY2.alpha(f6).setDuration(250L).setInterpolator(t63Var).start();
            ViewPropertyAnimator animate3 = exVar.animate();
            if (!z3 && !z) {
                f7 = bm.M(68.0f) - f5;
            }
            animate3.translationY(f7).setDuration(250L).setInterpolator(t63Var).start();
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
                M = bm.M(16.0f);
            }
            frameLayout.setTranslationY(M);
            if (!z) {
                f6 = 0.0f;
            }
            view.setAlpha(f6);
            if (z) {
                f2 = -(bm.M(68.0f) - f5);
            } else {
                f2 = 0.0f;
            }
            view.setTranslationY(f2);
            if (!z3 && !z) {
                f7 = bm.M(68.0f) - f5;
            }
            exVar.setTranslationY(f7);
        }
        this.F1 = z;
    }

    @Override
    public final int L() {
        int measuredHeight;
        int i = 0;
        ex exVar = this.m1;
        if (exVar == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = exVar.getMeasuredHeight();
        }
        int y0 = measuredHeight - y0();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            i = viewGroup.getPaddingTop();
        }
        return bm.M(8.0f) + y0 + i + bm.n;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        u04 u04Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i == dv7.z0) {
            int i3 = 0;
            while (true) {
                ex exVar = this.m1;
                if (i3 < exVar.getChildCount()) {
                    View childAt = exVar.getChildAt(i3);
                    if ((childAt instanceof u04) && (tL_messages_stickerSet = (u04Var = (u04) childAt).r) != null && tL_messages_stickerSet.set != null) {
                        u04Var.a(dy6.d0(this.a).D0(u04Var.r.set.id, true), true);
                    }
                    i3++;
                } else {
                    D0();
                    return;
                }
            }
        }
    }

    @Override
    public void dismiss() {
        q04 q04Var = this.l1;
        if (q04Var != null && q04Var.x) {
            q04Var.x = false;
            q04Var.invalidate();
        }
        super.dismiss();
        k04 k04Var = this.k1;
        if (k04Var != null) {
            dv7.f(k04Var.d).n(k04Var, dv7.D0);
        }
        dv7.e().k(dv7.m1, 4);
    }

    @Override
    public final void l0() {
        Boolean bool;
        try {
            super.l0();
            bk2 bk2Var = this.v1;
            if (bk2Var != null) {
                bk2Var.b(nwb.w0(nwb.Di, this.H0));
            }
            q04 q04Var = this.l1;
            if (q04Var != null && (bool = q04Var.c) != null) {
                E0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.a).b(this, dv7.z0);
    }

    @Override
    public final void onBackPressed() {
        if (yy2.e().E) {
            yy2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.a).n(this, dv7.z0);
    }

    @Override
    public final void show() {
        int currentAccount;
        TLRPC.StickerSet stickerSet;
        ys1 ys1Var;
        super.show();
        o04 o04Var = new o04(this);
        this.n1 = o04Var;
        this.m1.setAdapter(o04Var);
        dv7.e().k(dv7.l1, 4);
        k04 k04Var = this.k1;
        if (!k04Var.e) {
            k04Var.e = true;
            y04 y04Var = k04Var.f;
            int i = k04Var.d;
            k04Var.b = new ArrayList(k04Var.a.size());
            k04Var.c = new ArrayList[k04Var.a.size()];
            dv7.f(i).b(k04Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < k04Var.c.length) {
                    TLRPC.TL_messages_stickerSet m0 = dy6.d0(i).m0((TLRPC.InputStickerSet) k04Var.a.get(i2), null, false, false, new xx1(k04Var, zArr, (byte) 17));
                    if (k04Var.c.length == 1 && m0 != null && (stickerSet = m0.set) != null && !stickerSet.emojis) {
                        bm.f3(new v04(k04Var, (byte) 0));
                        Context context = y04Var.getContext();
                        e eVar = y04Var.i1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) k04Var.a.get(i2);
                        e eVar2 = y04Var.i1;
                        if (eVar2 instanceof kw1) {
                            ys1Var = ((kw1) eVar2).a0;
                        } else {
                            ys1Var = null;
                        }
                        new fdb(context, eVar, inputStickerSet, null, ys1Var, y04Var.H0).show();
                    } else {
                        k04Var.b.add(m0);
                        k04Var.a(i2, m0);
                        i2++;
                    }
                } else {
                    y04 y04Var2 = k04Var.h;
                    y04Var2.D0();
                    ex exVar = y04Var2.m1;
                    if (exVar != null && exVar.getAdapter() != null) {
                        exVar.getAdapter().f();
                    }
                }
            }
        }
        D0();
        e eVar3 = this.i1;
        if (eVar3 == null) {
            currentAccount = njc.t0;
        } else {
            currentAccount = eVar3.getCurrentAccount();
        }
        dy6.d0(currentAccount).D(5);
    }

    public final int y0() {
        if (this.b == null) {
            return 0;
        }
        ex exVar = this.m1;
        if (exVar != null && exVar.getChildCount() >= 1) {
            View childAt = exVar.getChildAt(0);
            q82 q82Var = this.j1;
            if (childAt != q82Var) {
                return this.b.getPaddingTop();
            }
            return q82Var.getBottom() + ((int) exVar.getY());
        }
        return this.b.getPaddingTop();
    }

    public void A0(boolean z) {
    }

    public void B0() {
    }
}
