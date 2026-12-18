package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zg2 extends an9 {
    public final Context c;
    public boolean d;
    public final ah2 e;

    public zg2(ah2 ah2Var, Context context) {
        this.e = ah2Var;
        if (ah2Var.H == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        TLRPC.Chat chat;
        int i = co9Var.f;
        ah2 ah2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = ah2Var.T;
        int i2 = ah2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = ah2Var.R;
        if (!ah2Var.x.creator || ((i2 != 0 && (i2 != 2 || !ah2Var.O)) || i != 4 || co9Var.b() != ah2Var.i0)) {
            if (ah2Var.M) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = co9Var.b();
                    if (b == ah2Var.a0) {
                        if (!tL_chatAdminRights.add_admins && ((chat = ah2Var.x) == null || !chat.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || ah2Var.O) {
                        if (b == ah2Var.b0) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !ah2Var.I) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == ah2Var.c0) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == ah2Var.d0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == ah2Var.e0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == ah2Var.f0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == ah2Var.g0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == ah2Var.O0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == ah2Var.h0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == ah2Var.i0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == ah2Var.j0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == ah2Var.k0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == ah2Var.l0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == ah2Var.m0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == ah2Var.q0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == ah2Var.Y0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == ah2Var.Z0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == ah2Var.a1) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == ah2Var.r0) {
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
        return this.e.Z;
    }

    @Override
    public final long c(int i) {
        ah2 ah2Var = this.e;
        if (ah2Var.H == 2) {
            if (i == ah2Var.a0) {
                return 1L;
            }
            if (i == ah2Var.b0) {
                return 2L;
            }
            if (i == ah2Var.c0) {
                return 3L;
            }
            if (i == ah2Var.f0) {
                return 4L;
            }
            if (i == ah2Var.g0) {
                return 5L;
            }
            if (i == ah2Var.h0) {
                return 6L;
            }
            if (i == ah2Var.i0) {
                return 7L;
            }
            if (i == ah2Var.j0) {
                return 8L;
            }
            if (i == ah2Var.k0) {
                return 9L;
            }
            if (i == ah2Var.l0) {
                return 10L;
            }
            if (i == ah2Var.s0) {
                return 11L;
            }
            if (i == ah2Var.t0) {
                return 12L;
            }
            if (i == ah2Var.u0) {
                return 13L;
            }
            if (i == ah2Var.v0) {
                return 14L;
            }
            if (i == ah2Var.w0) {
                return 15L;
            }
            if (i == ah2Var.x0) {
                return 16L;
            }
            if (i == ah2Var.y0) {
                return 17L;
            }
            if (i == ah2Var.z0) {
                return 18L;
            }
            if (i == ah2Var.A0) {
                return 19L;
            }
            if (i == ah2Var.C0) {
                return 20L;
            }
            if (i == ah2Var.F0) {
                return 21L;
            }
            if (i == ah2Var.L0) {
                return 22L;
            }
            if (i == ah2Var.M0) {
                return 23L;
            }
            if (i == ah2Var.N0) {
                return 24L;
            }
            if (i == ah2Var.O0) {
                return 25L;
            }
            if (i == ah2Var.P0) {
                return 26L;
            }
            if (i == ah2Var.Q0) {
                return 27L;
            }
            if (i == ah2Var.B0) {
                return 28L;
            }
            if (i == ah2Var.q0) {
                return 29L;
            }
            if (i == ah2Var.G0) {
                return 30L;
            }
            if (i == ah2Var.I0) {
                return 31L;
            }
            if (i == ah2Var.H0) {
                return 32L;
            }
            if (i == ah2Var.J0) {
                return 33L;
            }
            if (i == ah2Var.K0) {
                return 34L;
            }
            if (i == ah2Var.D0) {
                return 35L;
            }
            if (i == ah2Var.R0) {
                return 36L;
            }
            if (i == ah2Var.T0) {
                return 37L;
            }
            if (i == ah2Var.U0) {
                return 38L;
            }
            if (i == ah2Var.V0) {
                return 39L;
            }
            if (i == ah2Var.W0) {
                return 40L;
            }
            if (i == ah2Var.Y0) {
                return 41L;
            }
            if (i == ah2Var.Z0) {
                return 42L;
            }
            if (i == ah2Var.a1) {
                return 43L;
            }
            if (i == ah2Var.d0) {
                return 44L;
            }
            if (i == ah2Var.m0) {
                return 45L;
            }
            if (i == ah2Var.n0) {
                return 46L;
            }
            if (i == ah2Var.o0) {
                return 47L;
            }
            if (i == ah2Var.p0) {
                return 48L;
            }
            if (i == ah2Var.r0) {
                return 49L;
            }
            if (i == ah2Var.e0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        ah2 ah2Var = this.e;
        if (i != ah2Var.L0 && i != ah2Var.N0 && i != ah2Var.M0 && i != ah2Var.F0 && i != ah2Var.G0 && i != ah2Var.I0 && i != ah2Var.H0 && i != ah2Var.K0 && i != ah2Var.J0 && i != ah2Var.n0 && i != ah2Var.T0 && i != ah2Var.U0 && i != ah2Var.V0 && i != ah2Var.Y0 && i != ah2Var.Z0 && i != ah2Var.a1) {
            if (i != ah2Var.D0 && i != ah2Var.R0 && i != ah2Var.W0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != ah2Var.s0 && i != ah2Var.u0 && i != ah2Var.P0 && i != ah2Var.w0) {
                    if (i != 2 && i != ah2Var.y0) {
                        if (i != ah2Var.b0 && i != ah2Var.c0 && i != ah2Var.d0 && i != ah2Var.f0 && i != ah2Var.g0 && i != ah2Var.h0 && i != ah2Var.j0 && i != ah2Var.k0 && i != ah2Var.l0 && i != ah2Var.m0 && i != ah2Var.C0 && i != ah2Var.i0 && i != ah2Var.O0 && i != ah2Var.a0 && i != ah2Var.q0 && i != ah2Var.o0 && i != ah2Var.r0 && i != ah2Var.e0) {
                            if (i == ah2Var.v0 || i == ah2Var.A0 || i == ah2Var.p0) {
                                return 1;
                            }
                            if (i == ah2Var.Q0) {
                                return 6;
                            }
                            if (i == ah2Var.z0) {
                                return 11;
                            }
                            if (i != ah2Var.B0) {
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
    public final void t(defpackage.co9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zg2.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View vtcVar;
        View qq5Var;
        int i2;
        int i3;
        f6c f6cVar;
        Context context = this.c;
        ah2 ah2Var = this.e;
        switch (i) {
            case 0:
                vtcVar = new vtc(context, null);
                m7c.h(j6c.X5, null, vtcVar);
                break;
            case 1:
                vtcVar = new r3c(context);
                break;
            case 2:
            default:
                vtcVar = new z4c(context);
                m7c.h(j6c.X5, null, vtcVar);
                break;
            case 3:
                qq5Var = new qq5(this.c, j6c.F6, 21, 15, true, null);
                m7c.h(j6c.X5, null, qq5Var);
                vtcVar = qq5Var;
                break;
            case 4:
            case 9:
                vtcVar = new e3c(context);
                m7c.h(j6c.X5, null, vtcVar);
                break;
            case 5:
                vtcVar = new aua(context, (le9) null);
                break;
            case 6:
                vtcVar = new l3c(null, context, false);
                m7c.h(j6c.X5, null, vtcVar);
                break;
            case 7:
                nx8 nx8Var = new nx8(context, 0, null, null);
                m7c.h(j6c.X5, null, nx8Var);
                nx8Var.d(new d7(this, (byte) 11));
                vtcVar = nx8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                ah2Var.d = frameLayout;
                int i4 = j6c.U6;
                m7c.h(i4, null, frameLayout);
                ah2Var.e = new FrameLayout(context);
                ko koVar = new ko(context, true, false, false);
                ah2Var.f = koVar;
                koVar.setTypeface(cm.o());
                ah2Var.f.setTextColor(-1);
                ah2Var.f.setTextSize(cm.M(14.0f));
                ah2Var.f.setGravity(17);
                ko koVar2 = ah2Var.f;
                StringBuilder sb = new StringBuilder(on6.M0(2131754452, null));
                sb.append(" ");
                if (ah2Var.O) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(on6.M0(i2, null));
                koVar2.setText(sb.toString());
                ah2Var.e.addView(ah2Var.f, zdf.e(-2, -2, 17));
                ah2Var.e.setBackground(b6c.f(j6c.xi, 4.0f));
                ah2Var.e.setOnClickListener(new o91(this, (byte) 15));
                ah2Var.d.addView(ah2Var.e, zdf.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                ah2Var.d.setLayoutParams(new on9(-1, -2));
                View view = new View(context);
                m7c.h(i4, null, view);
                ah2Var.d.setClipChildren(false);
                ah2Var.d.setClipToPadding(false);
                ah2Var.d.addView(view, zdf.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                vtcVar = ah2Var.d;
                break;
            case 10:
                gk2 gk2Var = new gk2(this.c, 4, 21, false, ah2Var.getResourceProvider());
                gk2Var.setPad(1);
                gk2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                gk2Var.getCheckBoxRound().b(j6c.P6, j6c.a7, j6c.e7);
                gk2Var.setEnabled(true);
                m7c.h(j6c.X5, null, gk2Var);
                vtcVar = gk2Var;
                break;
            case 11:
                i3 = ((e) ah2Var).currentAccount;
                f6cVar = ((e) ah2Var).resourceProvider;
                qq5Var = new a2c(i3, -ah2Var.s, f6cVar, this.c);
                vtcVar = qq5Var;
                break;
        }
        return new co9(vtcVar);
    }

    @Override
    public final void y(co9 co9Var) {
        int b = co9Var.b();
        ah2 ah2Var = this.e;
        if (b == ah2Var.y0) {
            ah2Var.y0(co9Var.a);
        }
    }

    @Override
    public final void z(co9 co9Var) {
        int b = co9Var.b();
        ah2 ah2Var = this.e;
        if (b == ah2Var.z0 && ah2Var.getParentActivity() != null) {
            cm.w1(ah2Var.getParentActivity().getCurrentFocus());
        }
    }
}
