package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xd2 extends k99 {
    public final Context c;
    public boolean d;
    public final yd2 e;

    public xd2(yd2 yd2Var, Context context) {
        this.e = yd2Var;
        if (yd2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        TLRPC.Chat chat;
        int i = na9Var.f;
        yd2 yd2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = yd2Var.Q;
        int i2 = yd2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = yd2Var.O;
        if (!yd2Var.x.creator || ((i2 != 0 && (i2 != 2 || !yd2Var.L)) || i != 4 || na9Var.b() != yd2Var.f0)) {
            if (yd2Var.J) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = na9Var.b();
                    if (b == yd2Var.X) {
                        if (!tL_chatAdminRights.add_admins && ((chat = yd2Var.x) == null || !chat.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || yd2Var.L) {
                        if (b == yd2Var.Y) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !yd2Var.F) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == yd2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == yd2Var.a0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == yd2Var.b0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == yd2Var.c0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == yd2Var.d0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == yd2Var.L0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == yd2Var.e0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == yd2Var.f0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == yd2Var.g0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == yd2Var.h0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == yd2Var.i0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == yd2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == yd2Var.n0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == yd2Var.V0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == yd2Var.W0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == yd2Var.X0) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == yd2Var.o0) {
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
        yd2 yd2Var = this.e;
        if (yd2Var.E == 2) {
            if (i == yd2Var.X) {
                return 1L;
            }
            if (i == yd2Var.Y) {
                return 2L;
            }
            if (i == yd2Var.Z) {
                return 3L;
            }
            if (i == yd2Var.c0) {
                return 4L;
            }
            if (i == yd2Var.d0) {
                return 5L;
            }
            if (i == yd2Var.e0) {
                return 6L;
            }
            if (i == yd2Var.f0) {
                return 7L;
            }
            if (i == yd2Var.g0) {
                return 8L;
            }
            if (i == yd2Var.h0) {
                return 9L;
            }
            if (i == yd2Var.i0) {
                return 10L;
            }
            if (i == yd2Var.p0) {
                return 11L;
            }
            if (i == yd2Var.q0) {
                return 12L;
            }
            if (i == yd2Var.r0) {
                return 13L;
            }
            if (i == yd2Var.s0) {
                return 14L;
            }
            if (i == yd2Var.t0) {
                return 15L;
            }
            if (i == yd2Var.u0) {
                return 16L;
            }
            if (i == yd2Var.v0) {
                return 17L;
            }
            if (i == yd2Var.w0) {
                return 18L;
            }
            if (i == yd2Var.x0) {
                return 19L;
            }
            if (i == yd2Var.z0) {
                return 20L;
            }
            if (i == yd2Var.C0) {
                return 21L;
            }
            if (i == yd2Var.I0) {
                return 22L;
            }
            if (i == yd2Var.J0) {
                return 23L;
            }
            if (i == yd2Var.K0) {
                return 24L;
            }
            if (i == yd2Var.L0) {
                return 25L;
            }
            if (i == yd2Var.M0) {
                return 26L;
            }
            if (i == yd2Var.N0) {
                return 27L;
            }
            if (i == yd2Var.y0) {
                return 28L;
            }
            if (i == yd2Var.n0) {
                return 29L;
            }
            if (i == yd2Var.D0) {
                return 30L;
            }
            if (i == yd2Var.F0) {
                return 31L;
            }
            if (i == yd2Var.E0) {
                return 32L;
            }
            if (i == yd2Var.G0) {
                return 33L;
            }
            if (i == yd2Var.H0) {
                return 34L;
            }
            if (i == yd2Var.A0) {
                return 35L;
            }
            if (i == yd2Var.O0) {
                return 36L;
            }
            if (i == yd2Var.Q0) {
                return 37L;
            }
            if (i == yd2Var.R0) {
                return 38L;
            }
            if (i == yd2Var.S0) {
                return 39L;
            }
            if (i == yd2Var.T0) {
                return 40L;
            }
            if (i == yd2Var.V0) {
                return 41L;
            }
            if (i == yd2Var.W0) {
                return 42L;
            }
            if (i == yd2Var.X0) {
                return 43L;
            }
            if (i == yd2Var.a0) {
                return 44L;
            }
            if (i == yd2Var.j0) {
                return 45L;
            }
            if (i == yd2Var.k0) {
                return 46L;
            }
            if (i == yd2Var.l0) {
                return 47L;
            }
            if (i == yd2Var.m0) {
                return 48L;
            }
            if (i == yd2Var.o0) {
                return 49L;
            }
            if (i == yd2Var.b0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        yd2 yd2Var = this.e;
        if (i != yd2Var.I0 && i != yd2Var.K0 && i != yd2Var.J0 && i != yd2Var.C0 && i != yd2Var.D0 && i != yd2Var.F0 && i != yd2Var.E0 && i != yd2Var.H0 && i != yd2Var.G0 && i != yd2Var.k0 && i != yd2Var.Q0 && i != yd2Var.R0 && i != yd2Var.S0 && i != yd2Var.V0 && i != yd2Var.W0 && i != yd2Var.X0) {
            if (i != yd2Var.A0 && i != yd2Var.O0 && i != yd2Var.T0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != yd2Var.p0 && i != yd2Var.r0 && i != yd2Var.M0 && i != yd2Var.t0) {
                    if (i != 2 && i != yd2Var.v0) {
                        if (i != yd2Var.Y && i != yd2Var.Z && i != yd2Var.a0 && i != yd2Var.c0 && i != yd2Var.d0 && i != yd2Var.e0 && i != yd2Var.g0 && i != yd2Var.h0 && i != yd2Var.i0 && i != yd2Var.j0 && i != yd2Var.z0 && i != yd2Var.f0 && i != yd2Var.L0 && i != yd2Var.X && i != yd2Var.n0 && i != yd2Var.l0 && i != yd2Var.o0 && i != yd2Var.b0) {
                            if (i == yd2Var.s0 || i == yd2Var.x0 || i == yd2Var.m0) {
                                return 1;
                            }
                            if (i == yd2Var.N0) {
                                return 6;
                            }
                            if (i == yd2Var.w0) {
                                return 11;
                            }
                            if (i != yd2Var.y0) {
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
    public final void t(defpackage.na9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd2.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View ldcVar;
        View kg5Var;
        int i2;
        int i3;
        kqb kqbVar;
        Context context = this.c;
        yd2 yd2Var = this.e;
        switch (i) {
            case 0:
                ldcVar = new ldc(context, null);
                nrb.h(pqb.d6, null, ldcVar);
                break;
            case 1:
                ldcVar = new xnb(context);
                break;
            case 2:
            default:
                ldcVar = new gpb(context);
                nrb.h(pqb.d6, null, ldcVar);
                break;
            case 3:
                kg5Var = new kg5(this.c, pqb.L6, 21, 15, true, null);
                nrb.h(pqb.d6, null, kg5Var);
                ldcVar = kg5Var;
                break;
            case 4:
            case 9:
                ldcVar = new knb(context);
                nrb.h(pqb.d6, null, ldcVar);
                break;
            case 5:
                ldcVar = new efa(context, (ck9) null);
                break;
            case 6:
                ldcVar = new rnb(null, context, false);
                nrb.h(pqb.d6, null, ldcVar);
                break;
            case 7:
                bk8 bk8Var = new bk8(context, 0, null, null);
                nrb.h(pqb.d6, null, bk8Var);
                bk8Var.c(new b7(this, (byte) 12));
                ldcVar = bk8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                yd2Var.d = frameLayout;
                int i4 = pqb.a7;
                nrb.h(i4, null, frameLayout);
                yd2Var.e = new FrameLayout(context);
                hn hnVar = new hn(context, true, false, false);
                yd2Var.f = hnVar;
                hnVar.setTypeface(gl.o());
                yd2Var.f.setTextColor(-1);
                yd2Var.f.setTextSize(gl.M(14.0f));
                yd2Var.f.setGravity(17);
                hn hnVar2 = yd2Var.f;
                StringBuilder sb = new StringBuilder(sc6.M0(2131754452, null));
                sb.append(" ");
                if (yd2Var.L) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(sc6.M0(i2, null));
                hnVar2.setText(sb.toString());
                yd2Var.e.addView(yd2Var.f, que.e(-2, -2, 17));
                yd2Var.e.setBackground(gqb.f(pqb.Fi, 4.0f));
                yd2Var.e.setOnClickListener(new t81(this, (byte) 14));
                yd2Var.d.addView(yd2Var.e, que.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                yd2Var.d.setLayoutParams(new z99(-1, -2));
                View view = new View(context);
                nrb.h(i4, null, view);
                yd2Var.d.setClipChildren(false);
                yd2Var.d.setClipToPadding(false);
                yd2Var.d.addView(view, que.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                ldcVar = yd2Var.d;
                break;
            case 10:
                bh2 bh2Var = new bh2(this.c, 4, 21, false, yd2Var.getResourceProvider());
                bh2Var.setPad(1);
                bh2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                bh2Var.getCheckBoxRound().b(pqb.V6, pqb.g7, pqb.k7);
                bh2Var.setEnabled(true);
                nrb.h(pqb.d6, null, bh2Var);
                ldcVar = bh2Var;
                break;
            case 11:
                i3 = ((e) yd2Var).currentAccount;
                kqbVar = ((e) yd2Var).resourceProvider;
                kg5Var = new hmb(i3, -yd2Var.s, kqbVar, this.c);
                ldcVar = kg5Var;
                break;
        }
        return new na9(ldcVar);
    }

    @Override
    public final void y(na9 na9Var) {
        int b = na9Var.b();
        yd2 yd2Var = this.e;
        if (b == yd2Var.v0) {
            yd2Var.p0(na9Var.a);
        }
    }

    @Override
    public final void z(na9 na9Var) {
        int b = na9Var.b();
        yd2 yd2Var = this.e;
        if (b == yd2Var.w0 && yd2Var.getParentActivity() != null) {
            gl.u1(yd2Var.getParentActivity().getCurrentFocus());
        }
    }
}
