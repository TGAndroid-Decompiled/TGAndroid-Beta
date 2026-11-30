package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class yo2 implements ggc {
    public final byte a;
    public final boolean b;
    public final hq7 c;

    public yo2(hq7 hq7Var, boolean z, byte b) {
        this.a = b;
        this.c = hq7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        jqa jqaVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                hp2 hp2Var = (hp2) hq7Var;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = hp2Var.b;
                    if (equals) {
                        qp2.f(new e31((FrameLayout) viewGroup, hp2Var.J0), 2, z2);
                        hp2Var.n1.F(0);
                        return;
                    }
                    tn8.u((FrameLayout) viewGroup, hp2Var.J0, tL_error, false);
                    return;
                }
                qp2.f(new e31((FrameLayout) hp2Var.b, hp2Var.J0), 1, z2);
                hp2Var.n1.F(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) hq7Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.Z6;
                if (!profileActivity.U1()) {
                    if (e31.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            e31.l(null, profileActivity, z2).j();
                        } else if (num.intValue() == 2) {
                            e31.l(ig3.s(profileActivity.e1), profileActivity, z2).j();
                        } else if (tL_error2 != null) {
                            e31.e0(tL_error2);
                        }
                    }
                    o34 o34Var = profileActivity.Y1;
                    if (o34Var != null) {
                        o34Var.i();
                        return;
                    }
                    return;
                }
                return;
            default:
                qfb qfbVar = (qfb) hq7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = qfbVar.c;
                if (obj != null && qfbVar.q2 == null && !qfbVar.X && qfbVar.I()) {
                    if (z2) {
                        if (qfbVar.L1 != null) {
                            qfbVar.t();
                            qfbVar.L1.j = true;
                            if (obj instanceof uq6) {
                                ueb uebVar = qfbVar.w1;
                                uebVar.a0(uebVar.h0(((uq6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                ueb uebVar2 = qfbVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                uebVar2.f2 = true;
                                c08 c08Var = uebVar2.H0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = zc4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(uebVar2.H1, c08Var.getMeasuredWidth()) * 0.5d);
                                    jqaVar = new jqa(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(uebVar2.I1, c08Var.getMeasuredHeight()) * 0.5d);
                                    jqaVar = new jqa(f * floor2, floor2);
                                }
                                cd8 cd8Var = new cd8(uebVar2.getContext(), uebVar2.b0(), jqaVar, tLObject);
                                cd8Var.setDelegate(uebVar2);
                                c08Var.addView(cd8Var);
                                uebVar2.c0();
                                uebVar2.a0(cd8Var);
                            }
                            qfbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        qfbVar.i0(false, true);
                        qfbVar.R0.a(qfbVar.P1);
                        i99 i99Var = qfbVar.P0;
                        if (qfbVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        i99Var.o0 = -1.0f;
                        i99Var.p0 = z;
                        i99Var.invalidate();
                        qfbVar.d(false);
                        boolean z3 = obj instanceof uq6;
                        if (z3) {
                            uq6 uq6Var = (uq6) obj;
                            if (uq6Var.b && !uq6Var.d()) {
                                i = 1;
                            }
                            qfbVar.P1 = i;
                            zbb l = zbb.l(uq6Var);
                            l.M0 = bitmap;
                            l.J0 = qfbVar.w0;
                            l.K0 = qfbVar.x0;
                            l.z();
                            qfbVar.M1 = true;
                            if (qfbVar.B0.i()) {
                                qfbVar.H1 = null;
                                l.P = 1.0f;
                                if (qfbVar.B0.l(l)) {
                                    qfbVar.L1 = zbb.a(qfbVar.B0.getLayout(), qfbVar.B0.getContent());
                                }
                                qfbVar.m0(true);
                            } else {
                                l.A();
                                qfbVar.L1 = l;
                                if (z3) {
                                    wdb.a(i2, l);
                                }
                                qfbVar.J(1, true);
                            }
                        } else if (obj instanceof zbb) {
                            zbb zbbVar = (zbb) obj;
                            if (zbbVar.L == null && !zbbVar.v()) {
                                qfbVar.f1.c("Failed to load draft");
                                ef7.s1(i2).O1().w.b(zbbVar);
                                return;
                            }
                            zbbVar.J0 = qfbVar.w0;
                            zbbVar.K0 = qfbVar.x0;
                            qfbVar.P1 = zbbVar.K ? 1 : 0;
                            zbbVar.M0 = bitmap;
                            qfbVar.M1 = false;
                            qfbVar.B0.n(zbbVar);
                            qfbVar.L1 = zbbVar;
                            if (z3) {
                                wdb.a(i2, zbbVar);
                            }
                            qfbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    jv4 jv4Var = qfbVar.N0;
                    if (jv4Var != null) {
                        qfbVar.m2 = jv4Var.e.d0();
                        qfbVar.n2 = qfbVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
