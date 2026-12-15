package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wf2 extends cg9 {
    public final Context c;
    public boolean d;
    public final xf2 e;

    public wf2(xf2 xf2Var, Context context) {
        this.e = xf2Var;
        if (xf2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        TLRPC.Chat chat;
        int i = eh9Var.f;
        xf2 xf2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = xf2Var.Q;
        int i2 = xf2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = xf2Var.O;
        if (!xf2Var.x.creator || ((i2 != 0 && (i2 != 2 || !xf2Var.L)) || i != 4 || eh9Var.b() != xf2Var.f0)) {
            if (xf2Var.J) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = eh9Var.b();
                    if (b == xf2Var.X) {
                        if (!tL_chatAdminRights.add_admins && ((chat = xf2Var.x) == null || !chat.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || xf2Var.L) {
                        if (b == xf2Var.Y) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !xf2Var.F) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == xf2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == xf2Var.a0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == xf2Var.b0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == xf2Var.c0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == xf2Var.d0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == xf2Var.L0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == xf2Var.e0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == xf2Var.f0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == xf2Var.g0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == xf2Var.h0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == xf2Var.i0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == xf2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == xf2Var.n0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == xf2Var.V0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == xf2Var.W0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == xf2Var.X0) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == xf2Var.o0) {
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
        xf2 xf2Var = this.e;
        if (xf2Var.E == 2) {
            if (i == xf2Var.X) {
                return 1L;
            }
            if (i == xf2Var.Y) {
                return 2L;
            }
            if (i == xf2Var.Z) {
                return 3L;
            }
            if (i == xf2Var.c0) {
                return 4L;
            }
            if (i == xf2Var.d0) {
                return 5L;
            }
            if (i == xf2Var.e0) {
                return 6L;
            }
            if (i == xf2Var.f0) {
                return 7L;
            }
            if (i == xf2Var.g0) {
                return 8L;
            }
            if (i == xf2Var.h0) {
                return 9L;
            }
            if (i == xf2Var.i0) {
                return 10L;
            }
            if (i == xf2Var.p0) {
                return 11L;
            }
            if (i == xf2Var.q0) {
                return 12L;
            }
            if (i == xf2Var.r0) {
                return 13L;
            }
            if (i == xf2Var.s0) {
                return 14L;
            }
            if (i == xf2Var.t0) {
                return 15L;
            }
            if (i == xf2Var.u0) {
                return 16L;
            }
            if (i == xf2Var.v0) {
                return 17L;
            }
            if (i == xf2Var.w0) {
                return 18L;
            }
            if (i == xf2Var.x0) {
                return 19L;
            }
            if (i == xf2Var.z0) {
                return 20L;
            }
            if (i == xf2Var.C0) {
                return 21L;
            }
            if (i == xf2Var.I0) {
                return 22L;
            }
            if (i == xf2Var.J0) {
                return 23L;
            }
            if (i == xf2Var.K0) {
                return 24L;
            }
            if (i == xf2Var.L0) {
                return 25L;
            }
            if (i == xf2Var.M0) {
                return 26L;
            }
            if (i == xf2Var.N0) {
                return 27L;
            }
            if (i == xf2Var.y0) {
                return 28L;
            }
            if (i == xf2Var.n0) {
                return 29L;
            }
            if (i == xf2Var.D0) {
                return 30L;
            }
            if (i == xf2Var.F0) {
                return 31L;
            }
            if (i == xf2Var.E0) {
                return 32L;
            }
            if (i == xf2Var.G0) {
                return 33L;
            }
            if (i == xf2Var.H0) {
                return 34L;
            }
            if (i == xf2Var.A0) {
                return 35L;
            }
            if (i == xf2Var.O0) {
                return 36L;
            }
            if (i == xf2Var.Q0) {
                return 37L;
            }
            if (i == xf2Var.R0) {
                return 38L;
            }
            if (i == xf2Var.S0) {
                return 39L;
            }
            if (i == xf2Var.T0) {
                return 40L;
            }
            if (i == xf2Var.V0) {
                return 41L;
            }
            if (i == xf2Var.W0) {
                return 42L;
            }
            if (i == xf2Var.X0) {
                return 43L;
            }
            if (i == xf2Var.a0) {
                return 44L;
            }
            if (i == xf2Var.j0) {
                return 45L;
            }
            if (i == xf2Var.k0) {
                return 46L;
            }
            if (i == xf2Var.l0) {
                return 47L;
            }
            if (i == xf2Var.m0) {
                return 48L;
            }
            if (i == xf2Var.o0) {
                return 49L;
            }
            if (i == xf2Var.b0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        xf2 xf2Var = this.e;
        if (i != xf2Var.I0 && i != xf2Var.K0 && i != xf2Var.J0 && i != xf2Var.C0 && i != xf2Var.D0 && i != xf2Var.F0 && i != xf2Var.E0 && i != xf2Var.H0 && i != xf2Var.G0 && i != xf2Var.k0 && i != xf2Var.Q0 && i != xf2Var.R0 && i != xf2Var.S0 && i != xf2Var.V0 && i != xf2Var.W0 && i != xf2Var.X0) {
            if (i != xf2Var.A0 && i != xf2Var.O0 && i != xf2Var.T0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != xf2Var.p0 && i != xf2Var.r0 && i != xf2Var.M0 && i != xf2Var.t0) {
                    if (i != 2 && i != xf2Var.v0) {
                        if (i != xf2Var.Y && i != xf2Var.Z && i != xf2Var.a0 && i != xf2Var.c0 && i != xf2Var.d0 && i != xf2Var.e0 && i != xf2Var.g0 && i != xf2Var.h0 && i != xf2Var.i0 && i != xf2Var.j0 && i != xf2Var.z0 && i != xf2Var.f0 && i != xf2Var.L0 && i != xf2Var.X && i != xf2Var.n0 && i != xf2Var.l0 && i != xf2Var.o0 && i != xf2Var.b0) {
                            if (i == xf2Var.s0 || i == xf2Var.x0 || i == xf2Var.m0) {
                                return 1;
                            }
                            if (i == xf2Var.N0) {
                                return 6;
                            }
                            if (i == xf2Var.w0) {
                                return 11;
                            }
                            if (i != xf2Var.y0) {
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
    public final void t(defpackage.eh9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View zkcVar;
        View vl5Var;
        int i2;
        int i3;
        yxb yxbVar;
        Context context = this.c;
        xf2 xf2Var = this.e;
        switch (i) {
            case 0:
                zkcVar = new zkc(context, null);
                ezb.h(cyb.X5, null, zkcVar);
                break;
            case 1:
                zkcVar = new mvb(context);
                break;
            case 2:
            default:
                zkcVar = new uwb(context);
                ezb.h(cyb.X5, null, zkcVar);
                break;
            case 3:
                vl5Var = new vl5(this.c, cyb.F6, 21, 15, true, null);
                ezb.h(cyb.X5, null, vl5Var);
                zkcVar = vl5Var;
                break;
            case 4:
            case 9:
                zkcVar = new zub(context);
                ezb.h(cyb.X5, null, zkcVar);
                break;
            case 5:
                zkcVar = new zla(context, (ps9) null);
                break;
            case 6:
                zkcVar = new gvb(null, context, false);
                ezb.h(cyb.X5, null, zkcVar);
                break;
            case 7:
                tq8 tq8Var = new tq8(context, 0, null, null);
                ezb.h(cyb.X5, null, tq8Var);
                tq8Var.c(new d7(this, (byte) 11));
                zkcVar = tq8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                xf2Var.d = frameLayout;
                int i4 = cyb.U6;
                ezb.h(i4, null, frameLayout);
                xf2Var.e = new FrameLayout(context);
                jo joVar = new jo(context, true, false, false);
                xf2Var.f = joVar;
                joVar.setTypeface(bm.o());
                xf2Var.f.setTextColor(-1);
                xf2Var.f.setTextSize(bm.M(14.0f));
                xf2Var.f.setGravity(17);
                jo joVar2 = xf2Var.f;
                StringBuilder sb = new StringBuilder(hi6.M0(2131754452, null));
                sb.append(" ");
                if (xf2Var.L) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(hi6.M0(i2, null));
                joVar2.setText(sb.toString());
                xf2Var.e.addView(xf2Var.f, h3f.e(-2, -2, 17));
                xf2Var.e.setBackground(uxb.f(cyb.xi, 4.0f));
                xf2Var.e.setOnClickListener(new x81(this, (byte) 15));
                xf2Var.d.addView(xf2Var.e, h3f.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                xf2Var.d.setLayoutParams(new qg9(-1, -2));
                View view = new View(context);
                ezb.h(i4, null, view);
                xf2Var.d.setClipChildren(false);
                xf2Var.d.setClipToPadding(false);
                xf2Var.d.addView(view, h3f.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                zkcVar = xf2Var.d;
                break;
            case 10:
                dj2 dj2Var = new dj2(this.c, 4, 21, false, xf2Var.getResourceProvider());
                dj2Var.setPad(1);
                dj2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                dj2Var.getCheckBoxRound().b(cyb.P6, cyb.a7, cyb.e7);
                dj2Var.setEnabled(true);
                ezb.h(cyb.X5, null, dj2Var);
                zkcVar = dj2Var;
                break;
            case 11:
                i3 = ((e) xf2Var).currentAccount;
                yxbVar = ((e) xf2Var).resourceProvider;
                vl5Var = new ttb(i3, -xf2Var.s, yxbVar, this.c);
                zkcVar = vl5Var;
                break;
        }
        return new eh9(zkcVar);
    }

    @Override
    public final void y(eh9 eh9Var) {
        int b = eh9Var.b();
        xf2 xf2Var = this.e;
        if (b == xf2Var.v0) {
            xf2Var.s0(eh9Var.a);
        }
    }

    @Override
    public final void z(eh9 eh9Var) {
        int b = eh9Var.b();
        xf2 xf2Var = this.e;
        if (b == xf2Var.w0 && xf2Var.getParentActivity() != null) {
            bm.w1(xf2Var.getParentActivity().getCurrentFocus());
        }
    }
}
