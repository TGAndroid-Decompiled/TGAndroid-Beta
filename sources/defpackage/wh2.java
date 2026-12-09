package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class wh2 extends gf9 {
    public final Context c;
    public final ai2 d;

    public wh2(ai2 ai2Var, Context context) {
        this.d = ai2Var;
        this.c = context;
    }

    @Override
    public final void A(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof jp6) {
            ((jp6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.ig9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh2.D(ig9):boolean");
    }

    public final TLObject E(int i) {
        ai2 ai2Var = this.d;
        int i2 = ai2Var.E0;
        if (i >= i2 && i < ai2Var.F0) {
            return (TLObject) ai2Var.F.get(i - i2);
        }
        int i3 = ai2Var.U0;
        if (i >= i3 && i < ai2Var.V0) {
            return (TLObject) ai2Var.H.get(i - i3);
        }
        int i4 = ai2Var.X0;
        if (i >= i4 && i < ai2Var.Y0) {
            return (TLObject) ai2Var.G.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.d1;
    }

    @Override
    public final int d(int i) {
        ai2 ai2Var = this.d;
        if (i != ai2Var.z0 && i != ai2Var.A0 && i != ai2Var.v0 && i != ai2Var.t0) {
            if (i < ai2Var.E0 || i >= ai2Var.F0) {
                if (i < ai2Var.X0 || i >= ai2Var.Y0) {
                    if (i < ai2Var.U0 || i >= ai2Var.V0) {
                        if (i != ai2Var.C0 && i != ai2Var.G0 && i != ai2Var.H0) {
                            if (i != ai2Var.D0 && i != ai2Var.S && i != ai2Var.N0 && i != ai2Var.s0 && i != ai2Var.p0) {
                                if (i != ai2Var.b1 && i != ai2Var.P0 && i != ai2Var.R0 && i != ai2Var.u0 && i != ai2Var.y0 && i != ai2Var.K0 && i != ai2Var.M0 && i != ai2Var.j1 && i != ai2Var.o0 && i != ai2Var.r0) {
                                    if (i == ai2Var.c1) {
                                        return 4;
                                    }
                                    if (i == ai2Var.B0) {
                                        return 6;
                                    }
                                    if (i != ai2Var.g0 && i != ai2Var.h0 && i != ai2Var.m0 && i != ai2Var.i0 && i != ai2Var.j0 && i != ai2Var.T && i != ai2Var.e0 && i != ai2Var.f0 && i != ai2Var.l0 && i != ai2Var.Q0) {
                                        if (i != ai2Var.Z0 && i != ai2Var.T0 && i != ai2Var.W0 && i != ai2Var.g1) {
                                            if (i == ai2Var.O0) {
                                                return 9;
                                            }
                                            if (i == ai2Var.a1) {
                                                return 10;
                                            }
                                            if (i == ai2Var.f1) {
                                                return 11;
                                            }
                                            if (i != ai2Var.x0 && i != ai2Var.J0 && i != ai2Var.L0) {
                                                if (ai2Var.q0(i)) {
                                                    return 13;
                                                }
                                                if (i == ai2Var.U) {
                                                    return 14;
                                                }
                                                if (i == ai2Var.S0) {
                                                    return 15;
                                                }
                                                if (i != ai2Var.h1 && i != ai2Var.i1 && i != ai2Var.n0) {
                                                    if (i == ai2Var.q0) {
                                                        return 17;
                                                    }
                                                    return 0;
                                                }
                                                return 16;
                                            }
                                            return 12;
                                        }
                                        return 8;
                                    }
                                    return 7;
                                }
                                return 1;
                            }
                            return 5;
                        }
                        return 3;
                    }
                    return 0;
                }
                return 0;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.ig9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh2.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        iwb iwbVar;
        kva kvaVar;
        kva kvaVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        ai2 ai2Var = this.d;
        switch (i) {
            case 0:
                int i5 = ai2Var.O;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (ai2Var.e1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                jp6 jp6Var = new jp6(this.c, i2, i3, z, null);
                jp6Var.setDelegate(new vh2(this, (byte) 0));
                kvaVar2 = jp6Var;
                kvaVar = kvaVar2;
                break;
            case 1:
                kvaVar = new wtb(context);
                break;
            case 2:
                kvaVar = new gp6(context, null);
                break;
            case 3:
                kvaVar = new ska(context, (op9) null);
                break;
            case 4:
                wtb wtbVar = new wtb(context);
                if (ai2Var.s) {
                    wtbVar.setText(kh6.M0(2131747908, null));
                    kvaVar = wtbVar;
                    break;
                } else if (ai2Var.w) {
                    wtbVar.setText(kh6.M0(2131747907, null));
                    kvaVar = wtbVar;
                    break;
                } else {
                    wtbVar.setText(kh6.M0(2131747906, null));
                    kvaVar = wtbVar;
                    break;
                }
            case 5:
                zk5 zk5Var = new zk5(this.c, nwb.L6, 21, 11, false, null);
                zk5Var.setHeight(43);
                kvaVar2 = zk5Var;
                kvaVar = kvaVar2;
                break;
            case 6:
                kvaVar = new evb(context);
                break;
            case 7:
            case 14:
                kvaVar = new jtb(context);
                break;
            case 8:
                iwbVar = ((e) ai2Var).resourceProvider;
                View bb5Var = new bb5(26, iwbVar, context);
                bb5Var.setBackground(null);
                kvaVar = bb5Var;
                break;
            case 9:
            default:
                kva kvaVar3 = new kva(context, null);
                kvaVar3.b(ai2Var.p1, null, kh6.M0(2131744969, "SlowmodeOff"), kh6.a0(null, null, 2131744968, 5), kh6.a0(null, null, 2131744968, 10), kh6.a0(null, null, 2131744968, 30), kh6.a0(null, null, 2131744970, 1), kh6.a0(null, null, 2131744970, 5), kh6.a0(null, null, 2131744970, 15), kh6.a0(null, null, 2131744973, 1));
                kvaVar3.setCallback(new vh2(this, (byte) 1));
                kvaVar = kvaVar3;
                break;
            case 10:
                kvaVar = new pg6(context, bm.M(40.0f), bm.M(120.0f));
                break;
            case 11:
                bo4 bo4Var = new bo4(context, null);
                bo4Var.setIsSingleCell(true);
                bo4Var.setViewType(6);
                bo4Var.x = false;
                bo4Var.setUseHeaderOffset(false);
                bo4Var.setPaddingLeft(bm.M(5.0f));
                uf9 uf9Var = new uf9(-1, -1);
                int M = bm.M(12.0f);
                ((ViewGroup.MarginLayoutParams) uf9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) uf9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) uf9Var).topMargin = bm.M(30.0f);
                bo4Var.setLayoutParams(uf9Var);
                kvaVar = bo4Var;
                break;
            case 12:
                gtb gtbVar = new gtb(23, ai2Var.getResourceProvider(), this.c, false, true);
                gtbVar.w = (byte) 50;
                kvaVar = gtbVar;
                break;
            case 13:
                ri2 ri2Var = new ri2(this.c, 4, 21, false, ai2Var.getResourceProvider());
                ri2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ri2Var.getCheckBoxRound().b(nwb.V6, nwb.g7, nwb.k7);
                ri2Var.setEnabled(true);
                kvaVar = ri2Var;
                break;
            case 15:
                kva kvaVar4 = new kva(context, null);
                Drawable[] drawableArr = {ai2Var.getParentActivity().getDrawable(2131231938), ai2Var.getParentActivity().getDrawable(2131231939), ai2Var.getParentActivity().getDrawable(2131231939), ai2Var.getParentActivity().getDrawable(2131231939), ai2Var.getParentActivity().getDrawable(2131231939)};
                int i6 = ai2Var.s1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                kvaVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                kvaVar4.setCallback(new vh2(this, (byte) 2));
                kvaVar2 = kvaVar4;
                kvaVar = kvaVar2;
                break;
            case 16:
                kvaVar = new ktb(context, ai2Var.getResourceProvider());
                break;
            case 17:
                kvaVar = new mva(context, ai2Var.getResourceProvider());
                break;
        }
        return new ig9(kvaVar);
    }
}
