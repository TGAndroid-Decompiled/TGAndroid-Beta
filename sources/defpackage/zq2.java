package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class zq2 implements smc {
    public final byte a;
    public final boolean b;
    public final ov7 c;

    public zq2(ov7 ov7Var, boolean z, byte b) {
        this.a = b;
        this.c = ov7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        iwa iwaVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        ov7 ov7Var = this.c;
        switch (b) {
            case 0:
                ir2 ir2Var = (ir2) ov7Var;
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
                    dt8.v((FrameLayout) viewGroup, ir2Var.H0, tL_error, false);
                    return;
                }
                rr2.f(new m41((FrameLayout) ir2Var.b, ir2Var.H0), 1, z2);
                ir2Var.j1.E(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) ov7Var;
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
                xlb xlbVar = (xlb) ov7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = xlbVar.c;
                if (obj != null && xlbVar.q2 == null && !xlbVar.X && xlbVar.I()) {
                    if (z2) {
                        if (xlbVar.L1 != null) {
                            xlbVar.t();
                            xlbVar.L1.j = true;
                            if (obj instanceof uu6) {
                                blb blbVar = xlbVar.w1;
                                blbVar.U(blbVar.b0(((uu6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                blb blbVar2 = xlbVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                blbVar2.Q1 = true;
                                n58 n58Var = blbVar2.s0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = xf4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(blbVar2.s1, n58Var.getMeasuredWidth()) * 0.5d);
                                    iwaVar = new iwa(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(blbVar2.t1, n58Var.getMeasuredHeight()) * 0.5d);
                                    iwaVar = new iwa(f * floor2, floor2);
                                }
                                mi8 mi8Var = new mi8(blbVar2.getContext(), blbVar2.V(), iwaVar, tLObject);
                                mi8Var.setDelegate(blbVar2);
                                n58Var.addView(mi8Var);
                                blbVar2.W();
                                blbVar2.U(mi8Var);
                            }
                            xlbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        xlbVar.i0(false, true);
                        xlbVar.R0.a(xlbVar.P1);
                        we9 we9Var = xlbVar.P0;
                        if (xlbVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        we9Var.o0 = -1.0f;
                        we9Var.p0 = z;
                        we9Var.invalidate();
                        xlbVar.d(false);
                        boolean z3 = obj instanceof uu6;
                        if (z3) {
                            uu6 uu6Var = (uu6) obj;
                            if (uu6Var.b && !uu6Var.d()) {
                                i = 1;
                            }
                            xlbVar.P1 = i;
                            gib l = gib.l(uu6Var);
                            l.M0 = bitmap;
                            l.J0 = xlbVar.w0;
                            l.K0 = xlbVar.x0;
                            l.z();
                            xlbVar.M1 = true;
                            if (xlbVar.B0.i()) {
                                xlbVar.H1 = null;
                                l.P = 1.0f;
                                if (xlbVar.B0.l(l)) {
                                    xlbVar.L1 = gib.a(xlbVar.B0.getLayout(), xlbVar.B0.getContent());
                                }
                                xlbVar.m0(true);
                            } else {
                                l.A();
                                xlbVar.L1 = l;
                                if (z3) {
                                    dkb.a(i2, l);
                                }
                                xlbVar.J(1, true);
                            }
                        } else if (obj instanceof gib) {
                            gib gibVar = (gib) obj;
                            if (gibVar.L == null && !gibVar.v()) {
                                xlbVar.f1.c("Failed to load draft");
                                mj7.s1(i2).O1().w.b(gibVar);
                                return;
                            }
                            gibVar.J0 = xlbVar.w0;
                            gibVar.K0 = xlbVar.x0;
                            xlbVar.P1 = gibVar.K ? 1 : 0;
                            gibVar.M0 = bitmap;
                            xlbVar.M1 = false;
                            xlbVar.B0.n(gibVar);
                            xlbVar.L1 = gibVar;
                            if (z3) {
                                dkb.a(i2, gibVar);
                            }
                            xlbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    iy4 iy4Var = xlbVar.N0;
                    if (iy4Var != null) {
                        xlbVar.m2 = iy4Var.e.d0();
                        xlbVar.n2 = xlbVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
