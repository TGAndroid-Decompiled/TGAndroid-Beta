package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class zq2 implements jmc {
    public final byte a;
    public final boolean b;
    public final kv7 c;

    public zq2(kv7 kv7Var, boolean z, byte b) {
        this.a = b;
        this.c = kv7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        ewa ewaVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        kv7 kv7Var = this.c;
        switch (b) {
            case 0:
                ir2 ir2Var = (ir2) kv7Var;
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
                    zs8.v((FrameLayout) viewGroup, ir2Var.H0, tL_error, false);
                    return;
                }
                rr2.f(new m41((FrameLayout) ir2Var.b, ir2Var.H0), 1, z2);
                ir2Var.j1.E(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) kv7Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.s7;
                if (!profileActivity.c2()) {
                    if (m41.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            m41.l(null, profileActivity, z2).j();
                        } else if (num.intValue() == 2) {
                            m41.l(ri3.s(profileActivity.e1), profileActivity, z2).j();
                        } else if (tL_error2 != null) {
                            m41.e0(tL_error2);
                        }
                    }
                    a64 a64Var = profileActivity.Y1;
                    if (a64Var != null) {
                        a64Var.i();
                        return;
                    }
                    return;
                }
                return;
            default:
                nlb nlbVar = (nlb) kv7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = nlbVar.c;
                if (obj != null && nlbVar.q2 == null && !nlbVar.X && nlbVar.I()) {
                    if (z2) {
                        if (nlbVar.L1 != null) {
                            nlbVar.t();
                            nlbVar.L1.j = true;
                            if (obj instanceof qu6) {
                                rkb rkbVar = nlbVar.w1;
                                rkbVar.U(rkbVar.b0(((qu6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                rkb rkbVar2 = nlbVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                rkbVar2.Q1 = true;
                                j58 j58Var = rkbVar2.s0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = uf4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(rkbVar2.s1, j58Var.getMeasuredWidth()) * 0.5d);
                                    ewaVar = new ewa(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(rkbVar2.t1, j58Var.getMeasuredHeight()) * 0.5d);
                                    ewaVar = new ewa(f * floor2, floor2);
                                }
                                ii8 ii8Var = new ii8(rkbVar2.getContext(), rkbVar2.V(), ewaVar, tLObject);
                                ii8Var.setDelegate(rkbVar2);
                                j58Var.addView(ii8Var);
                                rkbVar2.W();
                                rkbVar2.U(ii8Var);
                            }
                            nlbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        nlbVar.i0(false, true);
                        nlbVar.R0.a(nlbVar.P1);
                        se9 se9Var = nlbVar.P0;
                        if (nlbVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        se9Var.o0 = -1.0f;
                        se9Var.p0 = z;
                        se9Var.invalidate();
                        nlbVar.d(false);
                        boolean z3 = obj instanceof qu6;
                        if (z3) {
                            qu6 qu6Var = (qu6) obj;
                            if (qu6Var.b && !qu6Var.d()) {
                                i = 1;
                            }
                            nlbVar.P1 = i;
                            whb l = whb.l(qu6Var);
                            l.M0 = bitmap;
                            l.J0 = nlbVar.w0;
                            l.K0 = nlbVar.x0;
                            l.z();
                            nlbVar.M1 = true;
                            if (nlbVar.B0.i()) {
                                nlbVar.H1 = null;
                                l.P = 1.0f;
                                if (nlbVar.B0.l(l)) {
                                    nlbVar.L1 = whb.a(nlbVar.B0.getLayout(), nlbVar.B0.getContent());
                                }
                                nlbVar.m0(true);
                            } else {
                                l.A();
                                nlbVar.L1 = l;
                                if (z3) {
                                    tjb.a(i2, l);
                                }
                                nlbVar.J(1, true);
                            }
                        } else if (obj instanceof whb) {
                            whb whbVar = (whb) obj;
                            if (whbVar.L == null && !whbVar.v()) {
                                nlbVar.f1.c("Failed to load draft");
                                ij7.s1(i2).O1().w.b(whbVar);
                                return;
                            }
                            whbVar.J0 = nlbVar.w0;
                            whbVar.K0 = nlbVar.x0;
                            nlbVar.P1 = whbVar.K ? 1 : 0;
                            whbVar.M0 = bitmap;
                            nlbVar.M1 = false;
                            nlbVar.B0.n(whbVar);
                            nlbVar.L1 = whbVar;
                            if (z3) {
                                tjb.a(i2, whbVar);
                            }
                            nlbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    fy4 fy4Var = nlbVar.N0;
                    if (fy4Var != null) {
                        nlbVar.m2 = fy4Var.e.d0();
                        nlbVar.n2 = nlbVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
