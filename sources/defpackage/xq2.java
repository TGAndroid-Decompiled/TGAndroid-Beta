package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class xq2 implements vpc {
    public final byte a;
    public final boolean b;
    public final tw7 c;

    public xq2(tw7 tw7Var, boolean z, byte b) {
        this.a = b;
        this.c = tw7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        jya jyaVar;
        TLRPC.PhotoSize y;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        tw7 tw7Var = this.c;
        switch (b) {
            case 0:
                gr2 gr2Var = (gr2) tw7Var;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = gr2Var.b;
                    if (equals) {
                        pr2.f(new j41((FrameLayout) viewGroup, gr2Var.H0), 2, z2);
                        gr2Var.j1.E(0);
                        return;
                    }
                    vu8.v((FrameLayout) viewGroup, gr2Var.H0, tL_error, false);
                    return;
                }
                pr2.f(new j41((FrameLayout) gr2Var.b, gr2Var.H0), 1, z2);
                gr2Var.j1.E(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) tw7Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.g7;
                if (!profileActivity.a2()) {
                    if (j41.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            j41.l(null, profileActivity, z2).j();
                        } else if (num.intValue() == 2) {
                            j41.l(qi3.s(profileActivity.e1), profileActivity, z2).j();
                        } else if (tL_error2 != null) {
                            j41.e0(tL_error2);
                        }
                    }
                    b64 b64Var = profileActivity.Y1;
                    if (b64Var != null) {
                        b64Var.i();
                        return;
                    }
                    return;
                }
                return;
            default:
                xnb xnbVar = (xnb) tw7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = xnbVar.c;
                if (obj != null && xnbVar.q2 == null && !xnbVar.X && xnbVar.I()) {
                    if (z2) {
                        if (xnbVar.L1 != null) {
                            xnbVar.t();
                            xnbVar.L1.j = true;
                            if (obj instanceof xv6) {
                                bnb bnbVar = xnbVar.w1;
                                bnbVar.U(bnbVar.b0(((xv6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                bnb bnbVar2 = xnbVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                bnbVar2.S1 = true;
                                h78 h78Var = bnbVar2.s0;
                                if ((tLObject instanceof TLRPC.Photo) && (y = uf4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = y.w / y.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(bnbVar2.u1, h78Var.getMeasuredWidth()) * 0.5d);
                                    jyaVar = new jya(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(bnbVar2.v1, h78Var.getMeasuredHeight()) * 0.5d);
                                    jyaVar = new jya(f * floor2, floor2);
                                }
                                dk8 dk8Var = new dk8(bnbVar2.getContext(), bnbVar2.V(), jyaVar, tLObject);
                                dk8Var.setDelegate(bnbVar2);
                                h78Var.addView(dk8Var);
                                bnbVar2.W();
                                bnbVar2.U(dk8Var);
                            }
                            xnbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        xnbVar.i0(false, true);
                        xnbVar.R0.a(xnbVar.P1);
                        tg9 tg9Var = xnbVar.P0;
                        if (xnbVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        tg9Var.o0 = -1.0f;
                        tg9Var.p0 = z;
                        tg9Var.invalidate();
                        xnbVar.d(false);
                        boolean z3 = obj instanceof xv6;
                        if (z3) {
                            xv6 xv6Var = (xv6) obj;
                            if (xv6Var.b && !xv6Var.d()) {
                                i = 1;
                            }
                            xnbVar.P1 = i;
                            hkb l = hkb.l(xv6Var);
                            l.M0 = bitmap;
                            l.J0 = xnbVar.w0;
                            l.K0 = xnbVar.x0;
                            l.z();
                            xnbVar.M1 = true;
                            if (xnbVar.B0.i()) {
                                xnbVar.H1 = null;
                                l.P = 1.0f;
                                if (xnbVar.B0.l(l)) {
                                    xnbVar.L1 = hkb.a(xnbVar.B0.getLayout(), xnbVar.B0.getContent());
                                }
                                xnbVar.m0(true);
                            } else {
                                l.A();
                                xnbVar.L1 = l;
                                if (z3) {
                                    dmb.a(i2, l);
                                }
                                xnbVar.J(1, true);
                            }
                        } else if (obj instanceof hkb) {
                            hkb hkbVar = (hkb) obj;
                            if (hkbVar.L == null && !hkbVar.v()) {
                                xnbVar.f1.c("Failed to load draft");
                                pk7.u1(i2).Q1().w.b(hkbVar);
                                return;
                            }
                            hkbVar.J0 = xnbVar.w0;
                            hkbVar.K0 = xnbVar.x0;
                            xnbVar.P1 = hkbVar.K ? 1 : 0;
                            hkbVar.M0 = bitmap;
                            xnbVar.M1 = false;
                            xnbVar.B0.n(hkbVar);
                            xnbVar.L1 = hkbVar;
                            if (z3) {
                                dmb.a(i2, hkbVar);
                            }
                            xnbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    oy4 oy4Var = xnbVar.N0;
                    if (oy4Var != null) {
                        xnbVar.m2 = oy4Var.e.d0();
                        xnbVar.n2 = xnbVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
