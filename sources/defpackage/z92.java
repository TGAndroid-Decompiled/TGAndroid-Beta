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
public final class z92 implements in9 {
    public final byte a = 1;
    public final z6c b;
    public final Object c;
    public final Object d;
    public final Object e;

    public z92(ta2 ta2Var, z6c z6cVar, y42 y42Var, Context context) {
        this.c = ta2Var;
        this.b = z6cVar;
        this.d = y42Var;
        this.e = context;
    }

    @Override
    public final void d(int i, View view) {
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
                ta2 ta2Var = (ta2) obj3;
                y42 y42Var = (y42) obj2;
                Context context = (Context) obj;
                ts5 ts5Var = ta2Var.S;
                boolean[] zArr = ta2Var.d0;
                pxc pxcVar = ta2Var.c1;
                ia2 ia2Var = ta2Var.P;
                ra2 ra2Var = ta2Var.N;
                t7c t7cVar = ta2Var.O;
                int i4 = ta2Var.a1;
                z6c z6cVar = this.b;
                if (i == i4) {
                    n33 n33Var = new n33(ta2Var.getContext(), z6cVar);
                    n33Var.e2 = new ob5(ta2Var);
                    ArrayList arrayList = ta2Var.e1;
                    n33Var.W1 = null;
                    n33Var.i2 = new HashSet(arrayList);
                    n33Var.show();
                    return;
                } else if (i == ta2Var.X0) {
                    d76 I = d76.I(y42Var.b, z6cVar, view);
                    int i5 = 0;
                    while (true) {
                        int[] iArr = ta2Var.i1;
                        if (i5 < iArr.length) {
                            int i6 = iArr[i5];
                            hcc a = hcc.a(i6);
                            int i7 = d7c.z8;
                            f8c.x(ta2Var, a, i7, z6cVar, PorterDuff.Mode.SRC_IN);
                            I.a(0, a, uo6.G(i6 / 3600, "Hours", new Object[0]), null, i7, d7c.y8, new gs7(ta2Var, i6, view, (byte) 16));
                            i5++;
                        } else {
                            I.b(2131232121, uo6.M0(2131746695, null), new br1(ta2Var, context, view, z6cVar, (byte) 6), false);
                            I.t = false;
                            I.s = (short) 0;
                            I.c0();
                            return;
                        }
                    }
                } else if (i == ta2Var.J0) {
                    ta2Var.c0();
                    return;
                } else {
                    boolean z4 = view instanceof a4c;
                    if (z4 || (view instanceof yx8)) {
                        boolean z5 = ta2Var.r0;
                        ka2 ka2Var = ta2Var.R;
                        if (ka2Var != null) {
                            ka2Var.f();
                        }
                        pxc[] pxcVarArr = ta2Var.d1;
                        int length = pxcVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                pxc pxcVar2 = pxcVarArr[i8];
                                int i9 = i2;
                                if (i == pxcVar2.b) {
                                    boolean z6 = pxcVar2.a;
                                    z2 = !z6;
                                    pxcVar2.a = z2;
                                    int i10 = pxcVar.b;
                                    ta2 ta2Var2 = (ta2) pxcVar.c;
                                    ra2 ra2Var2 = ta2Var2.N;
                                    if (i == i10) {
                                        t7cVar.setItemAnimator(ia2Var);
                                        int i11 = pxcVar.b;
                                        if (i11 >= 0) {
                                            vo9 N = ta2Var2.O.N(i11);
                                            if (N != null) {
                                                View view2 = N.a;
                                                if (view2 instanceof yx8) {
                                                    ((yx8) view2).setDivider(z2);
                                                }
                                            }
                                            ra2Var2.g(pxcVar.b);
                                        }
                                        if (!z6) {
                                            ra2Var2.p(pxcVar.b + 1, i9);
                                        } else {
                                            ra2Var2.q(pxcVar.b + i9, i9);
                                        }
                                        ta2Var.C0();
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
                            if (i == ta2Var.Q0) {
                                z2 = ta2Var.p0;
                                ta2Var.p0 = !z2;
                                ta2Var.e0();
                            } else {
                                int i12 = ta2Var.N0;
                                if (i == i12) {
                                    z2 = !ta2Var.u0;
                                    ta2Var.u0 = z2;
                                } else if (i == ta2Var.R0) {
                                    if (!ta2Var.r0 && !ta2Var.p0) {
                                        ta2Var.l0 = !ta2Var.l0;
                                    }
                                    z2 = ta2Var.l0;
                                } else if (i == ta2Var.T0) {
                                    z2 = !ta2Var.k0;
                                    ta2Var.k0 = z2;
                                } else if (i == ta2Var.W0) {
                                    if (ta2Var.m0 == 0 && ta2Var.n0 == 0) {
                                        ta2Var.m0 = 86400;
                                        ta2Var.n0 = 0;
                                        int i13 = ta2Var.X0;
                                        ta2Var.C0();
                                        if (i13 < 0) {
                                            vo9 N2 = t7cVar.N(ta2Var.W0);
                                            if (N2 != null) {
                                                View view3 = N2.a;
                                                if (view3 instanceof yx8) {
                                                    ((yx8) view3).setDivider(true);
                                                }
                                            }
                                            t7cVar.setItemAnimator(ia2Var);
                                            ra2Var.p(ta2Var.X0, 3);
                                        }
                                    } else {
                                        ta2Var.m0 = 0;
                                        ta2Var.n0 = 0;
                                        int i14 = ta2Var.X0;
                                        ta2Var.C0();
                                        t7cVar.setItemAnimator(ia2Var);
                                        ra2Var.q(i14, 3);
                                        vo9 N3 = t7cVar.N(ta2Var.W0);
                                        if (N3 != null) {
                                            View view4 = N3.a;
                                            if (view4 instanceof yx8) {
                                                ((yx8) view4).setDivider(false);
                                            }
                                        }
                                    }
                                    if (ta2Var.m0 == 0 && ta2Var.n0 == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    z2 = z3;
                                } else if (i == ta2Var.S0) {
                                    z2 = !ta2Var.j0;
                                    ta2Var.j0 = z2;
                                } else if (i == ta2Var.O0) {
                                    z2 = !ta2Var.v0;
                                    ta2Var.v0 = z2;
                                    ta2Var.C0();
                                    int i15 = ta2Var.N0;
                                    if (i15 >= 0 && i12 < 0) {
                                        t7cVar.setItemAnimator(ia2Var);
                                        ra2Var.i(ta2Var.N0);
                                    } else if (i12 >= 0 && i15 < 0) {
                                        t7cVar.setItemAnimator(ia2Var);
                                        ra2Var.s(i12);
                                    }
                                } else if (i == ta2Var.U0) {
                                    boolean z7 = ta2Var.q0;
                                    z2 = !z7;
                                    ta2Var.q0 = z2;
                                    if (z7 && ta2Var.r0) {
                                        boolean z8 = false;
                                        for (int i16 = 0; i16 < zArr.length; i16++) {
                                            if (z8) {
                                                zArr[i16] = false;
                                            } else if (zArr[i16]) {
                                                z8 = true;
                                            }
                                        }
                                    }
                                    int childCount = t7cVar.getChildCount();
                                    for (int i17 = 0; i17 < childCount; i17++) {
                                        vo9 W = t7cVar.W(t7cVar.getChildAt(i17));
                                        if (W.f == 5) {
                                            ((ay8) W.a).a.a(ta2Var.q0, true);
                                        }
                                    }
                                } else if (i == ta2Var.Y0) {
                                    z2 = !ta2Var.o0;
                                    ta2Var.o0 = z2;
                                } else if (i == ta2Var.V0) {
                                    if (!ta2Var.t0) {
                                        t7cVar.setItemAnimator(ia2Var);
                                        z2 = !ta2Var.r0;
                                        ta2Var.r0 = z2;
                                        int i18 = ta2Var.D0;
                                        ta2Var.C0();
                                        if (ta2Var.r0) {
                                            ra2Var.p(ta2Var.D0, 3);
                                        } else {
                                            ra2Var.q(i18, 3);
                                        }
                                        ra2Var.g(ta2Var.P0);
                                        if (ta2Var.r0) {
                                            ta2Var.j0 = false;
                                            int i19 = ta2Var.S0;
                                            if (i19 >= 0) {
                                                vo9 N4 = t7cVar.N(i19);
                                                if (N4 != null) {
                                                    ((yx8) N4.a).setChecked(false);
                                                } else {
                                                    ra2Var.g(ta2Var.S0);
                                                }
                                            }
                                        } else {
                                            int i20 = ta2Var.S0;
                                            if (i20 >= 0 && t7cVar.N(i20) == null) {
                                                ra2Var.g(ta2Var.S0);
                                            }
                                        }
                                        ta2Var.e0();
                                        if (ta2Var.r0 && !ta2Var.q0) {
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
                        if (ta2Var.s0 && !ta2Var.r0) {
                            t7cVar.getChildCount();
                            ts5Var.a();
                        }
                        for (int i22 = ta2Var.I0; i22 < ta2Var.I0 + ta2Var.e0; i22++) {
                            vo9 N5 = t7cVar.N(i22);
                            if (N5 != null) {
                                View view5 = N5.a;
                                if (view5 instanceof ay8) {
                                    ay8 ay8Var = (ay8) view5;
                                    ay8Var.n(ta2Var.r0, true);
                                    ay8Var.r.a(zArr[i22 - ta2Var.I0], z5);
                                    if (ay8Var.getTop() > cn.M(40.0f) && i == ta2Var.V0 && !ta2Var.s0) {
                                        ts5Var.setText(uo6.M0(2131746719, null));
                                        ts5Var.c(ay8Var.getCheckBox());
                                        ta2Var.s0 = true;
                                    }
                                }
                            }
                        }
                        if (z4) {
                            ((a4c) view).setChecked(z2);
                        } else if (view instanceof yx8) {
                            ((yx8) view).setChecked(z2);
                        }
                        ta2Var.h0();
                        return;
                    }
                    return;
                }
                break;
            default:
                m54 m54Var = (m54) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                e eVar = (e) obj;
                z44 z44Var = m54Var.n1;
                if (arrayList2 != null && arrayList2.size() > 1) {
                    if (SystemClock.elapsedRealtime() - m54Var.J1 >= 250) {
                        int i23 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = z44Var.c;
                            if (i3 < arrayListArr.length) {
                                int size = arrayListArr[i3].size();
                                if (z44Var.c.length > 1) {
                                    size = Math.min(m54Var.w1.J << 1, size);
                                }
                                i23 += size + 2;
                                if (i >= i23) {
                                    i3++;
                                }
                            }
                        }
                        ArrayList arrayList3 = z44Var.b;
                        if (arrayList3 != null && i3 < arrayList3.size()) {
                            tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) z44Var.b.get(i3);
                        }
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            ArrayList arrayList4 = new ArrayList();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            arrayList4.add(tL_inputStickerSetID);
                            new a54(m54Var, eVar, m54Var.getContext(), this.b, arrayList4).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                o8 o8Var = m54Var.z1;
                if (o8Var != null) {
                    o8Var.d(true);
                    m54Var.z1 = null;
                    return;
                } else if ((eVar instanceof wx1) && ((wx1) eVar).e0.getVisibility() == 0 && (view instanceof f54)) {
                    co coVar = ((f54) view).a;
                    try {
                        TLRPC.Document document = coVar.document;
                        if (document == null) {
                            document = rn.e(m54Var.a, coVar.getDocumentId());
                        }
                        SpannableString spannableString = new SpannableString(qh7.V(document));
                        spannableString.setSpan(coVar, 0, spannableString.length(), 33);
                        ((wx1) eVar).e0.I0.getText().append((CharSequence) spannableString);
                        m54Var.C0();
                        m54Var.dismiss();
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

    public z92(m54 m54Var, ArrayList arrayList, e eVar, z6c z6cVar) {
        this.c = m54Var;
        this.d = arrayList;
        this.e = eVar;
        this.b = z6cVar;
    }
}
