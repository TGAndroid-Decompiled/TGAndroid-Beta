package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class zq2 implements vmc {
    public final byte a;
    public final boolean b;
    public final qv7 c;

    public zq2(qv7 qv7Var, boolean z, byte b) {
        this.a = b;
        this.c = qv7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        kwa kwaVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        qv7 qv7Var = this.c;
        switch (b) {
            case 0:
                ir2 ir2Var = (ir2) qv7Var;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = ir2Var.b;
                    if (equals) {
                        rr2.f(new m41((FrameLayout) viewGroup, ir2Var.H0), 2, z2);
                        ir2Var.j1.E(0);
                        return;
                    }
                    ft8.v((FrameLayout) viewGroup, ir2Var.H0, tL_error, false);
                    return;
                }
                rr2.f(new m41((FrameLayout) ir2Var.b, ir2Var.H0), 1, z2);
                ir2Var.j1.E(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) qv7Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.s7;
                if (!profileActivity.c2()) {
                    if (m41.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            m41.l(null, profileActivity, z2).j();
                        } else if (num.intValue() == 2) {
                            m41.l(si3.s(profileActivity.e1), profileActivity, z2).j();
                        } else if (tL_error2 != null) {
                            m41.e0(tL_error2);
                        }
                    }
                    d64 d64Var = profileActivity.Y1;
                    if (d64Var != null) {
                        d64Var.i();
                        return;
                    }
                    return;
                }
                return;
            default:
                zlb zlbVar = (zlb) qv7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = zlbVar.c;
                if (obj != null && zlbVar.q2 == null && !zlbVar.X && zlbVar.I()) {
                    if (z2) {
                        if (zlbVar.L1 != null) {
                            zlbVar.t();
                            zlbVar.L1.j = true;
                            if (obj instanceof wu6) {
                                dlb dlbVar = zlbVar.w1;
                                dlbVar.U(dlbVar.b0(((wu6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                dlb dlbVar2 = zlbVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                dlbVar2.Q1 = true;
                                p58 p58Var = dlbVar2.s0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = xf4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(dlbVar2.s1, p58Var.getMeasuredWidth()) * 0.5d);
                                    kwaVar = new kwa(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(dlbVar2.t1, p58Var.getMeasuredHeight()) * 0.5d);
                                    kwaVar = new kwa(f * floor2, floor2);
                                }
                                oi8 oi8Var = new oi8(dlbVar2.getContext(), dlbVar2.V(), kwaVar, tLObject);
                                oi8Var.setDelegate(dlbVar2);
                                p58Var.addView(oi8Var);
                                dlbVar2.W();
                                dlbVar2.U(oi8Var);
                            }
                            zlbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        zlbVar.i0(false, true);
                        zlbVar.R0.a(zlbVar.P1);
                        ye9 ye9Var = zlbVar.P0;
                        if (zlbVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ye9Var.o0 = -1.0f;
                        ye9Var.p0 = z;
                        ye9Var.invalidate();
                        zlbVar.d(false);
                        boolean z3 = obj instanceof wu6;
                        if (z3) {
                            wu6 wu6Var = (wu6) obj;
                            if (wu6Var.b && !wu6Var.d()) {
                                i = 1;
                            }
                            zlbVar.P1 = i;
                            iib l = iib.l(wu6Var);
                            l.M0 = bitmap;
                            l.J0 = zlbVar.w0;
                            l.K0 = zlbVar.x0;
                            l.z();
                            zlbVar.M1 = true;
                            if (zlbVar.B0.i()) {
                                zlbVar.H1 = null;
                                l.P = 1.0f;
                                if (zlbVar.B0.l(l)) {
                                    zlbVar.L1 = iib.a(zlbVar.B0.getLayout(), zlbVar.B0.getContent());
                                }
                                zlbVar.m0(true);
                            } else {
                                l.A();
                                zlbVar.L1 = l;
                                if (z3) {
                                    fkb.a(i2, l);
                                }
                                zlbVar.J(1, true);
                            }
                        } else if (obj instanceof iib) {
                            iib iibVar = (iib) obj;
                            if (iibVar.L == null && !iibVar.v()) {
                                zlbVar.f1.c("Failed to load draft");
                                oj7.s1(i2).O1().w.b(iibVar);
                                return;
                            }
                            iibVar.J0 = zlbVar.w0;
                            iibVar.K0 = zlbVar.x0;
                            zlbVar.P1 = iibVar.K ? 1 : 0;
                            iibVar.M0 = bitmap;
                            zlbVar.M1 = false;
                            zlbVar.B0.n(iibVar);
                            zlbVar.L1 = iibVar;
                            if (z3) {
                                fkb.a(i2, iibVar);
                            }
                            zlbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    ky4 ky4Var = zlbVar.N0;
                    if (ky4Var != null) {
                        zlbVar.m2 = ky4Var.e.d0();
                        zlbVar.n2 = zlbVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
