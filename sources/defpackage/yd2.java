package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yd2 extends qa9 {
    public final Context c;
    public boolean d;
    public final zd2 e;

    public yd2(zd2 zd2Var, Context context) {
        this.e = zd2Var;
        if (zd2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        TLRPC.Chat chat;
        int i = ub9Var.f;
        zd2 zd2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = zd2Var.Q;
        int i2 = zd2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = zd2Var.O;
        if (!zd2Var.x.creator || ((i2 != 0 && (i2 != 2 || !zd2Var.L)) || i != 4 || ub9Var.b() != zd2Var.f0)) {
            if (zd2Var.J) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = ub9Var.b();
                    if (b == zd2Var.X) {
                        if (!tL_chatAdminRights.add_admins && ((chat = zd2Var.x) == null || !chat.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || zd2Var.L) {
                        if (b == zd2Var.Y) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !zd2Var.F) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == zd2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == zd2Var.a0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == zd2Var.b0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == zd2Var.c0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == zd2Var.d0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == zd2Var.L0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == zd2Var.e0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == zd2Var.f0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == zd2Var.g0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == zd2Var.h0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == zd2Var.i0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == zd2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == zd2Var.n0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == zd2Var.V0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == zd2Var.W0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == zd2Var.X0) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == zd2Var.o0) {
                                    return tL_chatAdminRights.manage_linked_peers;
                                }
                            }
                        }
                    } else {
                        return false;
                    }
                }
                if (i == 3 || i == 1 || i == 5 || i == 8 || i == 11) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override
    public final int b() {
        return this.e.W;
    }

    @Override
    public final long c(int i) {
        zd2 zd2Var = this.e;
        if (zd2Var.E == 2) {
            if (i == zd2Var.X) {
                return 1L;
            }
            if (i == zd2Var.Y) {
                return 2L;
            }
            if (i == zd2Var.Z) {
                return 3L;
            }
            if (i == zd2Var.c0) {
                return 4L;
            }
            if (i == zd2Var.d0) {
                return 5L;
            }
            if (i == zd2Var.e0) {
                return 6L;
            }
            if (i == zd2Var.f0) {
                return 7L;
            }
            if (i == zd2Var.g0) {
                return 8L;
            }
            if (i == zd2Var.h0) {
                return 9L;
            }
            if (i == zd2Var.i0) {
                return 10L;
            }
            if (i == zd2Var.p0) {
                return 11L;
            }
            if (i == zd2Var.q0) {
                return 12L;
            }
            if (i == zd2Var.r0) {
                return 13L;
            }
            if (i == zd2Var.s0) {
                return 14L;
            }
            if (i == zd2Var.t0) {
                return 15L;
            }
            if (i == zd2Var.u0) {
                return 16L;
            }
            if (i == zd2Var.v0) {
                return 17L;
            }
            if (i == zd2Var.w0) {
                return 18L;
            }
            if (i == zd2Var.x0) {
                return 19L;
            }
            if (i == zd2Var.z0) {
                return 20L;
            }
            if (i == zd2Var.C0) {
                return 21L;
            }
            if (i == zd2Var.I0) {
                return 22L;
            }
            if (i == zd2Var.J0) {
                return 23L;
            }
            if (i == zd2Var.K0) {
                return 24L;
            }
            if (i == zd2Var.L0) {
                return 25L;
            }
            if (i == zd2Var.M0) {
                return 26L;
            }
            if (i == zd2Var.N0) {
                return 27L;
            }
            if (i == zd2Var.y0) {
                return 28L;
            }
            if (i == zd2Var.n0) {
                return 29L;
            }
            if (i == zd2Var.D0) {
                return 30L;
            }
            if (i == zd2Var.F0) {
                return 31L;
            }
            if (i == zd2Var.E0) {
                return 32L;
            }
            if (i == zd2Var.G0) {
                return 33L;
            }
            if (i == zd2Var.H0) {
                return 34L;
            }
            if (i == zd2Var.A0) {
                return 35L;
            }
            if (i == zd2Var.O0) {
                return 36L;
            }
            if (i == zd2Var.Q0) {
                return 37L;
            }
            if (i == zd2Var.R0) {
                return 38L;
            }
            if (i == zd2Var.S0) {
                return 39L;
            }
            if (i == zd2Var.T0) {
                return 40L;
            }
            if (i == zd2Var.V0) {
                return 41L;
            }
            if (i == zd2Var.W0) {
                return 42L;
            }
            if (i == zd2Var.X0) {
                return 43L;
            }
            if (i == zd2Var.a0) {
                return 44L;
            }
            if (i == zd2Var.j0) {
                return 45L;
            }
            if (i == zd2Var.k0) {
                return 46L;
            }
            if (i == zd2Var.l0) {
                return 47L;
            }
            if (i == zd2Var.m0) {
                return 48L;
            }
            if (i == zd2Var.o0) {
                return 49L;
            }
            if (i == zd2Var.b0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        zd2 zd2Var = this.e;
        if (i != zd2Var.I0 && i != zd2Var.K0 && i != zd2Var.J0 && i != zd2Var.C0 && i != zd2Var.D0 && i != zd2Var.F0 && i != zd2Var.E0 && i != zd2Var.H0 && i != zd2Var.G0 && i != zd2Var.k0 && i != zd2Var.Q0 && i != zd2Var.R0 && i != zd2Var.S0 && i != zd2Var.V0 && i != zd2Var.W0 && i != zd2Var.X0) {
            if (i != zd2Var.A0 && i != zd2Var.O0 && i != zd2Var.T0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != zd2Var.p0 && i != zd2Var.r0 && i != zd2Var.M0 && i != zd2Var.t0) {
                    if (i != 2 && i != zd2Var.v0) {
                        if (i != zd2Var.Y && i != zd2Var.Z && i != zd2Var.a0 && i != zd2Var.c0 && i != zd2Var.d0 && i != zd2Var.e0 && i != zd2Var.g0 && i != zd2Var.h0 && i != zd2Var.i0 && i != zd2Var.j0 && i != zd2Var.z0 && i != zd2Var.f0 && i != zd2Var.L0 && i != zd2Var.X && i != zd2Var.n0 && i != zd2Var.l0 && i != zd2Var.o0 && i != zd2Var.b0) {
                            if (i == zd2Var.s0 || i == zd2Var.x0 || i == zd2Var.m0) {
                                return 1;
                            }
                            if (i == zd2Var.N0) {
                                return 6;
                            }
                            if (i == zd2Var.w0) {
                                return 11;
                            }
                            if (i != zd2Var.y0) {
                                return 2;
                            }
                            return 8;
                        }
                        return 4;
                    }
                    return 3;
                }
                return 5;
            }
            return 9;
        }
        return 10;
    }

    @Override
    public final void t(defpackage.ub9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View secVar;
        View oh5Var;
        int i2;
        int i3;
        trb trbVar;
        Context context = this.c;
        zd2 zd2Var = this.e;
        switch (i) {
            case 0:
                secVar = new sec(context, null);
                vsb.h(xrb.d6, null, secVar);
                break;
            case 1:
                secVar = new fpb(context);
                break;
            case 2:
            default:
                secVar = new oqb(context);
                vsb.h(xrb.d6, null, secVar);
                break;
            case 3:
                oh5Var = new oh5(this.c, xrb.L6, 21, 15, true, null);
                vsb.h(xrb.d6, null, oh5Var);
                secVar = oh5Var;
                break;
            case 4:
            case 9:
                secVar = new sob(context);
                vsb.h(xrb.d6, null, secVar);
                break;
            case 5:
                secVar = new kga(context, (jl9) null);
                break;
            case 6:
                secVar = new zob(null, context, false);
                vsb.h(xrb.d6, null, secVar);
                break;
            case 7:
                kl8 kl8Var = new kl8(context, 0, null, null);
                vsb.h(xrb.d6, null, kl8Var);
                kl8Var.c(new b7(this, (byte) 12));
                secVar = kl8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                zd2Var.d = frameLayout;
                int i4 = xrb.a7;
                vsb.h(i4, null, frameLayout);
                zd2Var.e = new FrameLayout(context);
                in inVar = new in(context, true, false, false);
                zd2Var.f = inVar;
                inVar.setTypeface(hl.o());
                zd2Var.f.setTextColor(-1);
                zd2Var.f.setTextSize(hl.M(14.0f));
                zd2Var.f.setGravity(17);
                in inVar2 = zd2Var.f;
                StringBuilder sb = new StringBuilder(xd6.M0(2131754452, null));
                sb.append(" ");
                if (zd2Var.L) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(xd6.M0(i2, null));
                inVar2.setText(sb.toString());
                zd2Var.e.addView(zd2Var.f, rwe.e(-2, -2, 17));
                zd2Var.e.setBackground(prb.f(xrb.Fi, 4.0f));
                zd2Var.e.setOnClickListener(new t81(this, (byte) 14));
                zd2Var.d.addView(zd2Var.e, rwe.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                zd2Var.d.setLayoutParams(new gb9(-1, -2));
                View view = new View(context);
                vsb.h(i4, null, view);
                zd2Var.d.setClipChildren(false);
                zd2Var.d.setClipToPadding(false);
                zd2Var.d.addView(view, rwe.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                secVar = zd2Var.d;
                break;
            case 10:
                ch2 ch2Var = new ch2(this.c, 4, 21, false, zd2Var.getResourceProvider());
                ch2Var.setPad(1);
                ch2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ch2Var.getCheckBoxRound().b(xrb.V6, xrb.g7, xrb.k7);
                ch2Var.setEnabled(true);
                vsb.h(xrb.d6, null, ch2Var);
                secVar = ch2Var;
                break;
            case 11:
                i3 = ((e) zd2Var).currentAccount;
                trbVar = ((e) zd2Var).resourceProvider;
                oh5Var = new pnb(i3, -zd2Var.s, trbVar, this.c);
                secVar = oh5Var;
                break;
        }
        return new ub9(secVar);
    }

    @Override
    public final void y(ub9 ub9Var) {
        int b = ub9Var.b();
        zd2 zd2Var = this.e;
        if (b == zd2Var.v0) {
            zd2Var.q0(ub9Var.a);
        }
    }

    @Override
    public final void z(ub9 ub9Var) {
        int b = ub9Var.b();
        zd2 zd2Var = this.e;
        if (b == zd2Var.w0 && zd2Var.getParentActivity() != null) {
            hl.u1(zd2Var.getParentActivity().getCurrentFocus());
        }
    }
}
