package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class zq2 implements qmc {
    public final byte a;
    public final boolean b;
    public final nv7 c;

    public zq2(nv7 nv7Var, boolean z, byte b) {
        this.a = b;
        this.c = nv7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        hwa hwaVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                ir2 ir2Var = (ir2) nv7Var;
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
                    ct8.v((FrameLayout) viewGroup, ir2Var.H0, tL_error, false);
                    return;
                }
                rr2.f(new m41((FrameLayout) ir2Var.b, ir2Var.H0), 1, z2);
                ir2Var.j1.E(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) nv7Var;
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
                    c64 c64Var = profileActivity.Y1;
                    if (c64Var != null) {
                        c64Var.i();
                        return;
                    }
                    return;
                }
                return;
            default:
                ulb ulbVar = (ulb) nv7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = ulbVar.c;
                if (obj != null && ulbVar.q2 == null && !ulbVar.X && ulbVar.I()) {
                    if (z2) {
                        if (ulbVar.L1 != null) {
                            ulbVar.t();
                            ulbVar.L1.j = true;
                            if (obj instanceof tu6) {
                                ykb ykbVar = ulbVar.w1;
                                ykbVar.U(ykbVar.b0(((tu6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                ykb ykbVar2 = ulbVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                ykbVar2.Q1 = true;
                                m58 m58Var = ykbVar2.s0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = wf4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(ykbVar2.s1, m58Var.getMeasuredWidth()) * 0.5d);
                                    hwaVar = new hwa(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(ykbVar2.t1, m58Var.getMeasuredHeight()) * 0.5d);
                                    hwaVar = new hwa(f * floor2, floor2);
                                }
                                li8 li8Var = new li8(ykbVar2.getContext(), ykbVar2.V(), hwaVar, tLObject);
                                li8Var.setDelegate(ykbVar2);
                                m58Var.addView(li8Var);
                                ykbVar2.W();
                                ykbVar2.U(li8Var);
                            }
                            ulbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        ulbVar.i0(false, true);
                        ulbVar.R0.a(ulbVar.P1);
                        ve9 ve9Var = ulbVar.P0;
                        if (ulbVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ve9Var.o0 = -1.0f;
                        ve9Var.p0 = z;
                        ve9Var.invalidate();
                        ulbVar.d(false);
                        boolean z3 = obj instanceof tu6;
                        if (z3) {
                            tu6 tu6Var = (tu6) obj;
                            if (tu6Var.b && !tu6Var.d()) {
                                i = 1;
                            }
                            ulbVar.P1 = i;
                            dib l = dib.l(tu6Var);
                            l.M0 = bitmap;
                            l.J0 = ulbVar.w0;
                            l.K0 = ulbVar.x0;
                            l.z();
                            ulbVar.M1 = true;
                            if (ulbVar.B0.i()) {
                                ulbVar.H1 = null;
                                l.P = 1.0f;
                                if (ulbVar.B0.l(l)) {
                                    ulbVar.L1 = dib.a(ulbVar.B0.getLayout(), ulbVar.B0.getContent());
                                }
                                ulbVar.m0(true);
                            } else {
                                l.A();
                                ulbVar.L1 = l;
                                if (z3) {
                                    akb.a(i2, l);
                                }
                                ulbVar.J(1, true);
                            }
                        } else if (obj instanceof dib) {
                            dib dibVar = (dib) obj;
                            if (dibVar.L == null && !dibVar.v()) {
                                ulbVar.f1.c("Failed to load draft");
                                lj7.s1(i2).O1().w.b(dibVar);
                                return;
                            }
                            dibVar.J0 = ulbVar.w0;
                            dibVar.K0 = ulbVar.x0;
                            ulbVar.P1 = dibVar.K ? 1 : 0;
                            dibVar.M0 = bitmap;
                            ulbVar.M1 = false;
                            ulbVar.B0.n(dibVar);
                            ulbVar.L1 = dibVar;
                            if (z3) {
                                akb.a(i2, dibVar);
                            }
                            ulbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    hy4 hy4Var = ulbVar.N0;
                    if (hy4Var != null) {
                        ulbVar.m2 = hy4Var.e.d0();
                        ulbVar.n2 = ulbVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
