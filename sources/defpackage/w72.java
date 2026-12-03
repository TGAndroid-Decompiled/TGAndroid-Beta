package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class w72 implements ac9 {
    public final byte a = 1;
    public final stb b;
    public final Object c;
    public final Object d;
    public final Object e;

    public w72(p82 p82Var, stb stbVar, x22 x22Var, Context context) {
        this.c = p82Var;
        this.b = stbVar;
        this.d = x22Var;
        this.e = context;
    }

    @Override
    public final void c(int i, View view) {
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.a;
        int i2 = 1;
        int i3 = 0;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                p82 p82Var = (p82) obj3;
                x22 x22Var = (x22) obj2;
                Context context = (Context) obj;
                hk5 hk5Var = p82Var.P;
                boolean[] zArr = p82Var.a0;
                djc djcVar = p82Var.Z0;
                f82 f82Var = p82Var.M;
                q30 q30Var = p82Var.K;
                mub mubVar = p82Var.L;
                int i4 = p82Var.X0;
                stb stbVar = this.b;
                if (i == i4) {
                    p03 p03Var = new p03(p82Var.getContext(), stbVar);
                    p03Var.b2 = new rfd(p82Var);
                    ArrayList arrayList = p82Var.b1;
                    p03Var.T1 = null;
                    p03Var.f2 = new HashSet(arrayList);
                    p03Var.show();
                    return;
                } else if (i == p82Var.U0) {
                    dy5 I = dy5.I(x22Var.b, stbVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = p82Var.f1;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            oyb a = oyb.a(i6);
                            int i7 = wtb.F8;
                            uub.x(p82Var, a, i7, stbVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, qf6.G(i6 / 3600, "Hours", new Object[0]), null, i7, wtb.E8, new fj7(p82Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232114, qf6.M0(2131746845, null), new ep1(p82Var, context, view, stbVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == p82Var.G0) {
                    p82Var.c0();
                    return;
                } else {
                    boolean z4 = view instanceof uqb;
                    if (z4 || (view instanceof dn8)) {
                        boolean z5 = p82Var.o0;
                        h82 h82Var = p82Var.O;
                        if (h82Var != null) {
                            h82Var.f();
                        }
                        djc[] djcVarArr = p82Var.a1;
                        int length = djcVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                djc djcVar2 = djcVarArr[i8];
                                int i9 = i2;
                                if (i == djcVar2.b) {
                                    boolean z6 = djcVar2.a;
                                    z2 = !z6;
                                    djcVar2.a = z2;
                                    int i10 = djcVar.b;
                                    p82 p82Var2 = (p82) djcVar.c;
                                    q30 q30Var2 = p82Var2.K;
                                    if (i == i10) {
                                        mubVar.setItemAnimator(f82Var);
                                        int i11 = djcVar.b;
                                        if (i11 >= 0) {
                                            pd9 L = p82Var2.L.L(i11);
                                            if (L != null) {
                                                View view2 = L.a;
                                                if (view2 instanceof dn8) {
                                                    ((dn8) view2).setDivider(z2);
                                                }
                                            }
                                            q30Var2.g(djcVar.b);
                                        }
                                        if (!z6) {
                                            q30Var2.p(djcVar.b + 1, i9);
                                        } else {
                                            q30Var2.q(djcVar.b + i9, i9);
                                        }
                                        p82Var.B0();
                                    }
                                    z = true;
                                } else {
                                    i8++;
                                    i2 = 1;
                                }
                            } else {
                                z = false;
                                z2 = false;
                            }
                        }
                        if (!z) {
                            if (i == p82Var.N0) {
                                z2 = p82Var.m0;
                                p82Var.m0 = !z2;
                                p82Var.e0();
                            } else {
                                int i12 = p82Var.K0;
                                if (i == i12) {
                                    z2 = !p82Var.r0;
                                    p82Var.r0 = z2;
                                } else if (i == p82Var.O0) {
                                    if (!p82Var.o0 && !p82Var.m0) {
                                        p82Var.i0 = !p82Var.i0;
                                    }
                                    z2 = p82Var.i0;
                                } else if (i == p82Var.Q0) {
                                    z2 = !p82Var.h0;
                                    p82Var.h0 = z2;
                                } else if (i == p82Var.T0) {
                                    if (p82Var.j0 == 0 && p82Var.k0 == 0) {
                                        p82Var.j0 = 86400;
                                        p82Var.k0 = 0;
                                        int i13 = p82Var.U0;
                                        p82Var.B0();
                                        if (i13 < 0) {
                                            pd9 L2 = mubVar.L(p82Var.T0);
                                            if (L2 != null) {
                                                View view3 = L2.a;
                                                if (view3 instanceof dn8) {
                                                    ((dn8) view3).setDivider(true);
                                                }
                                            }
                                            mubVar.setItemAnimator(f82Var);
                                            q30Var.p(p82Var.U0, 3);
                                        }
                                    } else {
                                        p82Var.j0 = 0;
                                        p82Var.k0 = 0;
                                        int i14 = p82Var.U0;
                                        p82Var.B0();
                                        mubVar.setItemAnimator(f82Var);
                                        q30Var.q(i14, 3);
                                        pd9 L3 = mubVar.L(p82Var.T0);
                                        if (L3 != null) {
                                            View view4 = L3.a;
                                            if (view4 instanceof dn8) {
                                                ((dn8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (p82Var.j0 == 0 && p82Var.k0 == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == p82Var.P0) {
                                    z2 = !p82Var.g0;
                                    p82Var.g0 = z2;
                                } else if (i == p82Var.L0) {
                                    z2 = !p82Var.s0;
                                    p82Var.s0 = z2;
                                    p82Var.B0();
                                    int i15 = p82Var.K0;
                                    if (i15 >= 0 && i12 < 0) {
                                        mubVar.setItemAnimator(f82Var);
                                        q30Var.i(p82Var.K0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        mubVar.setItemAnimator(f82Var);
                                        q30Var.s(i12);
                                    }
                                } else if (i == p82Var.R0) {
                                    boolean z7 = p82Var.n0;
                                    z2 = !z7;
                                    p82Var.n0 = z2;
                                    if (z7 && p82Var.o0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = mubVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        pd9 U = mubVar.U(mubVar.getChildAt(i17));
                                        if (U.f == 5) {
                                            ((fn8) U.a).a.a(p82Var.n0, true);
                                        }
                                    }
                                } else if (i == p82Var.V0) {
                                    z2 = !p82Var.l0;
                                    p82Var.l0 = z2;
                                } else if (i == p82Var.S0) {
                                    if (!p82Var.q0) {
                                        mubVar.setItemAnimator(f82Var);
                                        z2 = !p82Var.o0;
                                        p82Var.o0 = z2;
                                        int i18 = p82Var.A0;
                                        p82Var.B0();
                                        if (p82Var.o0) {
                                            q30Var.p(p82Var.A0, 3);
                                        } else {
                                            q30Var.q(i18, 3);
                                        }
                                        q30Var.g(p82Var.M0);
                                        if (p82Var.o0) {
                                            p82Var.g0 = false;
                                            int i19 = p82Var.P0;
                                            if (i19 >= 0) {
                                                pd9 L4 = mubVar.L(i19);
                                                if (L4 != null) {
                                                    ((dn8) L4.a).setChecked(false);
                                                } else {
                                                    q30Var.g(p82Var.P0);
                                                }
                                            }
                                        } else {
                                            int i20 = p82Var.P0;
                                            if (i20 >= 0 && mubVar.L(i20) == null) {
                                                q30Var.g(p82Var.P0);
                                            }
                                        }
                                        p82Var.e0();
                                        if (p82Var.o0 && !p82Var.n0) {
                                            boolean z9 = false;
                                            for (int i21 = 0; i21 < zArr.length; i21++) {
                                                if (z9) {
                                                    zArr[i21] = false;
                                                } else if (zArr[i21]) {
                                                    z9 = true;
                                                }
                                            }
                                        }
                                    } else {
                                        return;
                                    }
                                }
                            }
                        }
                        if (p82Var.p0 && !p82Var.o0) {
                            mubVar.getChildCount();
                            hk5Var.a();
                        }
                        for (int i22 = p82Var.F0; i22 < p82Var.F0 + p82Var.b0; i22++) {
                            pd9 L5 = mubVar.L(i22);
                            if (L5 != null) {
                                View view5 = L5.a;
                                if (view5 instanceof fn8) {
                                    fn8 fn8Var = (fn8) view5;
                                    fn8Var.n(p82Var.o0, true);
                                    fn8Var.r.a(zArr[i22 - p82Var.F0], z5);
                                    if (fn8Var.getTop() > pl.M(40.0f) && i == p82Var.S0 && !p82Var.p0) {
                                        hk5Var.setText(qf6.M0(2131746869, null));
                                        hk5Var.c(fn8Var.getCheckBox());
                                        p82Var.p0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((uqb) view).setChecked(z2);
                        } else if (view instanceof dn8) {
                            ((dn8) view).setChecked(z2);
                        }
                        p82Var.h0();
                        return;
                    }
                    return;
                }
                break;
            default:
                p04 p04Var = (p04) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                b04 b04Var = p04Var.k1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - p04Var.G1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = b04Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (b04Var.c.length > 1) {
                                    size = Math.min(p04Var.t1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = b04Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) b04Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            arrayList4.add(tL_inputStickerSetID);
                            new c04(p04Var, eVar, p04Var.getContext(), this.b, arrayList4).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                m8 m8Var = p04Var.w1;
                if (m8Var != null) {
                    m8Var.d(true);
                    p04Var.w1 = null;
                    return;
                } else if ((eVar instanceof cw1) && ((cw1) eVar).a0.getVisibility() == 0 && (view instanceof i04)) {
                    pm pmVar = ((i04) view).c;
                    try {
                        TLRPC.Document document = pmVar.document;
                        if (document == null) {
                            document = em.e(p04Var.a, pmVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(u87.U(document));
                        spannableString.setSpan(pmVar, 0, spannableString.length(), 33);
                        ((cw1) eVar).a0.F0.getText().append((CharSequence) spannableString);
                        p04Var.B0();
                        p04Var.dismiss();
                    } catch (Exception unused) {
                    }
                    try {
                        view.performHapticFeedback(3, 1);
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    public w72(p04 p04Var, ArrayList arrayList, e eVar, stb stbVar) {
        this.c = p04Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = stbVar;
    }
}
