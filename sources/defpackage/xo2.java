package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class xo2 implements zec {
    public final byte a;
    public final boolean b;
    public final ap7 c;

    public xo2(ap7 ap7Var, boolean z, byte b) {
        this.a = b;
        this.c = ap7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        cpa cpaVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                gp2 gp2Var = (gp2) ap7Var;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = gp2Var.b;
                    if (equals) {
                        pp2.f(new e31((FrameLayout) viewGroup, gp2Var.J0), 2, z2);
                        gp2Var.n1.F(0);
                        return;
                    }
                    km8.u((FrameLayout) viewGroup, gp2Var.J0, tL_error, false);
                    return;
                }
                pp2.f(new e31((FrameLayout) gp2Var.b, gp2Var.J0), 1, z2);
                gp2Var.n1.F(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) ap7Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.Z6;
                if (!profileActivity.U1()) {
                    if (e31.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            e31.l(null, profileActivity, z2).j();
                        } else if (num.intValue() == 2) {
                            e31.l(fg3.s(profileActivity.e1), profileActivity, z2).j();
                        } else if (tL_error2 != null) {
                            e31.e0(tL_error2);
                        }
                    }
                    l34 l34Var = profileActivity.Y1;
                    if (l34Var != null) {
                        l34Var.i();
                        return;
                    }
                    return;
                }
                return;
            default:
                jeb jebVar = (jeb) ap7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = jebVar.c;
                if (obj != null && jebVar.q2 == null && !jebVar.X && jebVar.I()) {
                    if (z2) {
                        if (jebVar.L1 != null) {
                            jebVar.t();
                            jebVar.L1.j = true;
                            if (obj instanceof rp6) {
                                ndb ndbVar = jebVar.w1;
                                ndbVar.a0(ndbVar.h0(((rp6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                ndb ndbVar2 = jebVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                ndbVar2.Z1 = true;
                                vy7 vy7Var = ndbVar2.B0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = tc4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(ndbVar2.B1, vy7Var.getMeasuredWidth()) * 0.5d);
                                    cpaVar = new cpa(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(ndbVar2.C1, vy7Var.getMeasuredHeight()) * 0.5d);
                                    cpaVar = new cpa(f * floor2, floor2);
                                }
                                vb8 vb8Var = new vb8(ndbVar2.getContext(), ndbVar2.b0(), cpaVar, tLObject);
                                vb8Var.setDelegate(ndbVar2);
                                vy7Var.addView(vb8Var);
                                ndbVar2.c0();
                                ndbVar2.a0(vb8Var);
                            }
                            jebVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        jebVar.i0(false, true);
                        jebVar.R0.a(jebVar.P1);
                        c89 c89Var = jebVar.P0;
                        if (jebVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c89Var.o0 = -1.0f;
                        c89Var.p0 = z;
                        c89Var.invalidate();
                        jebVar.d(false);
                        boolean z3 = obj instanceof rp6;
                        if (z3) {
                            rp6 rp6Var = (rp6) obj;
                            if (rp6Var.b && !rp6Var.d()) {
                                i = 1;
                            }
                            jebVar.P1 = i;
                            rab l = rab.l(rp6Var);
                            l.M0 = bitmap;
                            l.J0 = jebVar.w0;
                            l.K0 = jebVar.x0;
                            l.z();
                            jebVar.M1 = true;
                            if (jebVar.B0.i()) {
                                jebVar.H1 = null;
                                l.P = 1.0f;
                                if (jebVar.B0.l(l)) {
                                    jebVar.L1 = rab.a(jebVar.B0.getLayout(), jebVar.B0.getContent());
                                }
                                jebVar.m0(true);
                            } else {
                                l.A();
                                jebVar.L1 = l;
                                if (z3) {
                                    qcb.a(i2, l);
                                }
                                jebVar.J(1, true);
                            }
                        } else if (obj instanceof rab) {
                            rab rabVar = (rab) obj;
                            if (rabVar.L == null && !rabVar.v()) {
                                jebVar.f1.c("Failed to load draft");
                                ce7.s1(i2).O1().w.b(rabVar);
                                return;
                            }
                            rabVar.J0 = jebVar.w0;
                            rabVar.K0 = jebVar.x0;
                            jebVar.P1 = rabVar.K ? 1 : 0;
                            rabVar.M0 = bitmap;
                            jebVar.M1 = false;
                            jebVar.B0.n(rabVar);
                            jebVar.L1 = rabVar;
                            if (z3) {
                                qcb.a(i2, rabVar);
                            }
                            jebVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    wu4 wu4Var = jebVar.N0;
                    if (wu4Var != null) {
                        jebVar.m2 = wu4Var.e.d0();
                        jebVar.n2 = jebVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
