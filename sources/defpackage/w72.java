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
public final class w72 implements ph9 {
    public final byte a = 1;
    public final k0c b;
    public final Object c;
    public final Object d;
    public final Object e;

    public w72(q82 q82Var, k0c k0cVar, u22 u22Var, Context context) {
        this.c = q82Var;
        this.b = k0cVar;
        this.d = u22Var;
        this.e = context;
    }

    @Override
    public final void e(int i, View view) {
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
                q82 q82Var = (q82) obj3;
                u22 u22Var = (u22) obj2;
                Context context = (Context) obj;
                jn5 jn5Var = q82Var.P;
                boolean[] zArr = q82Var.a0;
                pqc pqcVar = q82Var.Z0;
                f82 f82Var = q82Var.M;
                o82 o82Var = q82Var.K;
                f1c f1cVar = q82Var.L;
                int i4 = q82Var.X0;
                k0c k0cVar = this.b;
                if (i == i4) {
                    f13 f13Var = new f13(q82Var.getContext(), k0cVar);
                    f13Var.b2 = new d65(q82Var);
                    ArrayList arrayList = q82Var.b1;
                    f13Var.T1 = null;
                    f13Var.f2 = new HashSet(arrayList);
                    f13Var.show();
                    return;
                } else if (i == q82Var.U0) {
                    g16 I = g16.I(u22Var.b, k0cVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = q82Var.f1;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            t5c a = t5c.a(i6);
                            int i7 = p0c.z8;
                            r1c.x(q82Var, a, i7, k0cVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, wi6.G(i6 / 3600, "Hours", new Object[0]), null, i7, p0c.y8, new um7(q82Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232120, wi6.M0(2131746723, null), new hp1(q82Var, context, view, k0cVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == q82Var.G0) {
                    q82Var.c0();
                    return;
                } else {
                    boolean z4 = view instanceof kxb;
                    if (z4 || (view instanceof ks8)) {
                        boolean z5 = q82Var.o0;
                        h82 h82Var = q82Var.O;
                        if (h82Var != null) {
                            h82Var.f();
                        }
                        pqc[] pqcVarArr = q82Var.a1;
                        int length = pqcVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                pqc pqcVar2 = pqcVarArr[i8];
                                int i9 = i2;
                                if (i == pqcVar2.b) {
                                    boolean z6 = pqcVar2.a;
                                    z2 = !z6;
                                    pqcVar2.a = z2;
                                    int i10 = pqcVar.b;
                                    q82 q82Var2 = (q82) pqcVar.c;
                                    o82 o82Var2 = q82Var2.K;
                                    if (i == i10) {
                                        f1cVar.setItemAnimator(f82Var);
                                        int i11 = pqcVar.b;
                                        if (i11 >= 0) {
                                            cj9 N = q82Var2.L.N(i11);
                                            if (N != null) {
                                                View view2 = N.a;
                                                if (view2 instanceof ks8) {
                                                    ((ks8) view2).setDivider(z2);
                                                }
                                            }
                                            o82Var2.g(pqcVar.b);
                                        }
                                        if (!z6) {
                                            o82Var2.p(pqcVar.b + 1, i9);
                                        } else {
                                            o82Var2.q(pqcVar.b + i9, i9);
                                        }
                                        q82Var.C0();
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
                            if (i == q82Var.N0) {
                                z2 = q82Var.m0;
                                q82Var.m0 = !z2;
                                q82Var.e0();
                            } else {
                                int i12 = q82Var.K0;
                                if (i == i12) {
                                    z2 = !q82Var.r0;
                                    q82Var.r0 = z2;
                                } else if (i == q82Var.O0) {
                                    if (!q82Var.o0 && !q82Var.m0) {
                                        q82Var.i0 = !q82Var.i0;
                                    }
                                    z2 = q82Var.i0;
                                } else if (i == q82Var.Q0) {
                                    z2 = !q82Var.h0;
                                    q82Var.h0 = z2;
                                } else if (i == q82Var.T0) {
                                    if (q82Var.j0 == 0 && q82Var.k0 == 0) {
                                        q82Var.j0 = 86400;
                                        q82Var.k0 = 0;
                                        int i13 = q82Var.U0;
                                        q82Var.C0();
                                        if (i13 < 0) {
                                            cj9 N2 = f1cVar.N(q82Var.T0);
                                            if (N2 != null) {
                                                View view3 = N2.a;
                                                if (view3 instanceof ks8) {
                                                    ((ks8) view3).setDivider(true);
                                                }
                                            }
                                            f1cVar.setItemAnimator(f82Var);
                                            o82Var.p(q82Var.U0, 3);
                                        }
                                    } else {
                                        q82Var.j0 = 0;
                                        q82Var.k0 = 0;
                                        int i14 = q82Var.U0;
                                        q82Var.C0();
                                        f1cVar.setItemAnimator(f82Var);
                                        o82Var.q(i14, 3);
                                        cj9 N3 = f1cVar.N(q82Var.T0);
                                        if (N3 != null) {
                                            View view4 = N3.a;
                                            if (view4 instanceof ks8) {
                                                ((ks8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (q82Var.j0 == 0 && q82Var.k0 == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == q82Var.P0) {
                                    z2 = !q82Var.g0;
                                    q82Var.g0 = z2;
                                } else if (i == q82Var.L0) {
                                    z2 = !q82Var.s0;
                                    q82Var.s0 = z2;
                                    q82Var.C0();
                                    int i15 = q82Var.K0;
                                    if (i15 >= 0 && i12 < 0) {
                                        f1cVar.setItemAnimator(f82Var);
                                        o82Var.i(q82Var.K0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        f1cVar.setItemAnimator(f82Var);
                                        o82Var.s(i12);
                                    }
                                } else if (i == q82Var.R0) {
                                    boolean z7 = q82Var.n0;
                                    z2 = !z7;
                                    q82Var.n0 = z2;
                                    if (z7 && q82Var.o0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = f1cVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        cj9 W = f1cVar.W(f1cVar.getChildAt(i17));
                                        if (W.f == 5) {
                                            ((ms8) W.a).a.a(q82Var.n0, true);
                                        }
                                    }
                                } else if (i == q82Var.V0) {
                                    z2 = !q82Var.l0;
                                    q82Var.l0 = z2;
                                } else if (i == q82Var.S0) {
                                    if (!q82Var.q0) {
                                        f1cVar.setItemAnimator(f82Var);
                                        z2 = !q82Var.o0;
                                        q82Var.o0 = z2;
                                        int i18 = q82Var.A0;
                                        q82Var.C0();
                                        if (q82Var.o0) {
                                            o82Var.p(q82Var.A0, 3);
                                        } else {
                                            o82Var.q(i18, 3);
                                        }
                                        o82Var.g(q82Var.M0);
                                        if (q82Var.o0) {
                                            q82Var.g0 = false;
                                            int i19 = q82Var.P0;
                                            if (i19 >= 0) {
                                                cj9 N4 = f1cVar.N(i19);
                                                if (N4 != null) {
                                                    ((ks8) N4.a).setChecked(false);
                                                } else {
                                                    o82Var.g(q82Var.P0);
                                                }
                                            }
                                        } else {
                                            int i20 = q82Var.P0;
                                            if (i20 >= 0 && f1cVar.N(i20) == null) {
                                                o82Var.g(q82Var.P0);
                                            }
                                        }
                                        q82Var.e0();
                                        if (q82Var.o0 && !q82Var.n0) {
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
                        if (q82Var.p0 && !q82Var.o0) {
                            f1cVar.getChildCount();
                            jn5Var.a();
                        }
                        for (int i22 = q82Var.F0; i22 < q82Var.F0 + q82Var.b0; i22++) {
                            cj9 N5 = f1cVar.N(i22);
                            if (N5 != null) {
                                View view5 = N5.a;
                                if (view5 instanceof ms8) {
                                    ms8 ms8Var = (ms8) view5;
                                    ms8Var.n(q82Var.o0, true);
                                    ms8Var.r.a(zArr[i22 - q82Var.F0], z5);
                                    if (ms8Var.getTop() > bm.M(40.0f) && i == q82Var.S0 && !q82Var.p0) {
                                        jn5Var.setText(wi6.M0(2131746747, null));
                                        jn5Var.c(ms8Var.getCheckBox());
                                        q82Var.p0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((kxb) view).setChecked(z2);
                        } else if (view instanceof ks8) {
                            ((ks8) view).setChecked(z2);
                        }
                        q82Var.h0();
                        return;
                    }
                    return;
                }
                break;
            default:
                l14 l14Var = (l14) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                y04 y04Var = l14Var.k1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - l14Var.G1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = y04Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (y04Var.c.length > 1) {
                                    size = Math.min(l14Var.t1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = y04Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) y04Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            arrayList4.add(tL_inputStickerSetID);
                            new z04(l14Var, eVar, l14Var.getContext(), this.b, arrayList4).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                o8 o8Var = l14Var.w1;
                if (o8Var != null) {
                    o8Var.d(true);
                    l14Var.w1 = null;
                    return;
                } else if ((eVar instanceof zv1) && ((zv1) eVar).b0.getVisibility() == 0 && (view instanceof e14)) {
                    bn bnVar = ((e14) view).a;
                    try {
                        TLRPC.Document document = bnVar.document;
                        if (document == null) {
                            document = qm.e(l14Var.a, bnVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(fc7.V(document));
                        spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                        ((zv1) eVar).b0.F0.getText().append((CharSequence) spannableString);
                        l14Var.C0();
                        l14Var.dismiss();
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

    public w72(l14 l14Var, ArrayList arrayList, e eVar, k0c k0cVar) {
        this.c = l14Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = k0cVar;
    }
}
